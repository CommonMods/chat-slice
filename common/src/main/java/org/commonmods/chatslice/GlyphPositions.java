package org.commonmods.chatslice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Maps rendered pixels to caret positions without splitting emoji or combining marks. */
public final class GlyphPositions {
    private static final Pattern GRAPHEME = Pattern.compile("\\X");
    private final float[] positions;
    private final String text;

    public GlyphPositions(String text, float[] positions) {
        this.text = text;
        this.positions = positions;
        if (positions.length != text.length() + 1) throw new IllegalArgumentException("Missing character advances");
    }

    public float pixel(int column) { return positions[column]; }
    public float width() { return positions[text.length()]; }

    public int columnAt(double x, boolean nearestEdge) {
        Matcher clusters = GRAPHEME.matcher(text);
        while (clusters.find()) {
            float left = positions[clusters.start()];
            float right = positions[clusters.end()];
            if (x < (nearestEdge ? (left + right) / 2 : right)) return clusters.start();
        }
        return text.length();
    }
}
