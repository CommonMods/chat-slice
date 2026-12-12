package org.commonmods.chatslice;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** A plain text snapshot with offsets into the rows actually displayed by chat. */
public final class ChatDocument {
    private static final Pattern GRAPHEME = Pattern.compile("\\X");

    public record Row(String text, boolean endsMessage) {}

    /** Half-open UTF-16 offsets in the snapshot. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("Invalid text range");
        }

        public boolean isEmpty() {
            return start == end;
        }
    }

    public record Line(int start, int end, int indent) {
        public int offset(int column) {
            return Math.min(end, start + Math.max(0, column - indent));
        }

        public int column(int offset) {
            return Math.min(end, Math.max(start, offset)) - start + indent;
        }
    }

    private final String text;
    private final Line[] lines;

    /** Both lists use Minecraft order, newest first. The original text recovers spaces lost to wrapping. */
    public ChatDocument(List<Row> rows, List<String> messages) {
        lines = new Line[rows.size()];
        int message = -1;
        int[] owner = new int[rows.size()];
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).endsMessage()) message++;
            owner[i] = message;
        }

        StringBuilder buffer = new StringBuilder();
        int cursor = 0;
        for (int i = rows.size() - 1; i >= 0; i--) {
            Row row = rows.get(i);
            boolean continuation = i + 1 < rows.size() && !rows.get(i + 1).endsMessage();
            if (!continuation) {
                if (i + 1 < rows.size()) buffer.append('\n');
                cursor = 0;
            }
            String original = owner[i] >= 0 && owner[i] < messages.size() ? messages.get(owner[i]) : "";
            int indent = continuation && row.text().startsWith(" ") ? 1 : 0;
            String visible = row.text().substring(indent);

            // A font or another mod may have changed the displayed text. Only restore whitespace,
            // never invisible characters from the source message.
            int pos = cursor;
            while (pos < original.length() && Character.isWhitespace(original.charAt(pos))
                    && (visible.isEmpty() || !original.startsWith(visible, pos))) pos++;
            if (cursor >= 0 && original.startsWith(visible, pos)) {
                if (continuation) buffer.append(original, cursor, pos);
                cursor = pos + visible.length();
            } else {
                cursor = original.length() + 1;
            }
            int start = buffer.length();
            buffer.append(visible);
            lines[i] = new Line(start, buffer.length(), indent);
        }
        text = buffer.toString();
    }

    public int size() { return lines.length; }
    public String text() { return text; }
    public Line line(int index) { return lines[index]; }
    public String slice(Range range) { return text.substring(range.start(), range.end()); }

    public int lineAt(int offset) {
        for (int i = 0; i < lines.length; i++) {
            if (lines[i].start() <= offset) return i;
        }
        return Math.max(0, lines.length - 1);
    }

    public Range word(int offset, Locale locale) {
        if (text.isEmpty()) return new Range(0, 0);
        int position = Math.max(0, Math.min(offset, text.length() - 1));
        BreakIterator words = BreakIterator.getWordInstance(locale);
        words.setText(text);
        int start = words.preceding(position + 1);
        int end = words.following(position);
        start = start == BreakIterator.DONE ? 0 : start;
        end = end == BreakIterator.DONE ? text.length() : end;
        Matcher clusters = GRAPHEME.matcher(text);
        while (clusters.find()) {
            if (clusters.start() < start && clusters.end() > start) start = clusters.start();
            if (clusters.start() >= end) break;
            if (clusters.end() > end) end = clusters.end();
        }
        return new Range(start, end);
    }

    public List<Range> find(String query) {
        if (query.isEmpty()) return List.of();
        List<Range> results = new ArrayList<>();
        for (int i = 0; i <= text.length() - query.length();) {
            if (text.regionMatches(true, i, query, 0, query.length())) {
                results.add(new Range(i, i + query.length()));
                i += query.length();
            } else {
                i += Character.charCount(text.codePointAt(i));
            }
        }
        return results;
    }
}
