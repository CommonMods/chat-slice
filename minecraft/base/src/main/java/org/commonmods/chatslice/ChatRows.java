package org.commonmods.chatslice;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.util.FormattedCharSequence;
import org.commonmods.chatslice.mixin.ChatAccess;

/** Capture actual formatted lines once per interaction. Only measure rows the player touches. */
final class ChatRows {
    private final List<?> rows;
    private final GlyphPositions[] advances;
    final ChatDocument document;

    ChatRows(ChatAccess chat) {
        rows = List.copyOf(chat.chatSlice$rows());
        advances = new GlyphPositions[rows.size()];
        List<ChatDocument.Row> visible = new ArrayList<>(rows.size());
        List<String> originals = new ArrayList<>();
        for (Object row : rows) {
            StringBuilder text = new StringBuilder();
            Messages.content(row).accept((index, style, codePoint) -> {
                text.appendCodePoint(codePoint);
                return true;
            });
            boolean end = Messages.last(row);
            visible.add(new ChatDocument.Row(text.toString(), end));
            if (end) originals.add(Messages.original(row, originals.size(), chat.chatSlice$messages()));
        }
        document = new ChatDocument(visible, originals);
    }

    boolean isCurrent(ChatAccess chat) {
        List<?> current = chat.chatSlice$rows();
        if (current.size() != rows.size()) return false;
        for (int i = 0; i < rows.size(); i++) {
            if (current.get(i) != rows.get(i)) return false;
        }
        return true;
    }

    GlyphPositions glyphs(int index, Font font) {
        if (advances[index] != null) return advances[index];
        var line = document.line(index);
        StringBuilder text = new StringBuilder();
        float[] positions = new float[line.end() - line.start() + line.indent() + 1];
        Messages.content(rows.get(index)).accept((offset, style, codePoint) -> {
            float left = positions[text.length()];
            float width = font.getSplitter().stringWidth(FormattedCharSequence.codepoint(codePoint, style));
            text.appendCodePoint(codePoint);
            positions[text.length()] = left + width;
            return true;
        });
        advances[index] = new GlyphPositions(text.toString(), positions);
        return advances[index];
    }
}
