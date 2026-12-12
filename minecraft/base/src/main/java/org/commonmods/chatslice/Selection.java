package org.commonmods.chatslice;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import org.commonmods.chatslice.ChatDocument.Range;
import org.commonmods.chatslice.mixin.ChatAccess;

final class Selection {
    private static final int LEFT = 4;
    private static final int BOTTOM = 40;
    private int anchor;
    private boolean dragging;
    private Range range;
    private long lastClick;
    private int lastOffset = -1;

    Range range() { return range; }

    void clear() {
        dragging = false;
        range = null;
    }

    void begin(Minecraft client, ChatRows rows, int height, double mouseX, double mouseY) {
        clear();
        var chat = ClientBridge.chat(client);
        var access = (ChatAccess) chat;
        float scale = (float) access.chatSlice$scale();
        int lineHeight = access.chatSlice$lineHeight();
        int bottom = (int) ((height - BOTTOM) / scale);
        int pageIndex = (int) Math.floor((bottom - mouseY / scale) / lineHeight);
        int index = access.chatSlice$scroll() + pageIndex;
        if (pageIndex < 0 || pageIndex >= chat.getLinesPerPage() || index >= rows.document.size()) return;
        GlyphPositions glyphs = rows.glyphs(index, client.font);
        double x = mouseX / scale - LEFT;
        if (x < 0 || x > glyphs.width()) return;

        var line = rows.document.line(index);
        long now = System.nanoTime();
        int offset = line.offset(glyphs.columnAt(x, false));
        if (offset == lastOffset && now - lastClick < 350_000_000L) {
            range = rows.document.word(offset, Locale.getDefault());
            lastOffset = -1;
        } else {
            anchor = line.offset(glyphs.columnAt(x, true));
            dragging = true;
            lastOffset = offset;
        }
        lastClick = now;
    }

    void draw(Minecraft client, ChatRows rows, int height, double mouseX, double mouseY, View view,
              Range match) {
        var chat = ClientBridge.chat(client);
        var access = (ChatAccess) chat;
        float scale = (float) access.chatSlice$scale();
        int lineHeight = access.chatSlice$lineHeight();
        int bottom = (int) ((height - BOTTOM) / scale);
        int first = access.chatSlice$scroll();
        int stop = Math.min(first + chat.getLinesPerPage(), rows.document.size());
        if (stop <= first) return;
        if (dragging) {
            int raw = (int) Math.floor((bottom - mouseY / scale) / lineHeight) + first;
            int index = Math.min(stop - 1, Math.max(first, raw));
            var line = rows.document.line(index);
            int column = rows.glyphs(index, client.font).columnAt(mouseX / scale - LEFT, true);
            int focus = raw < first ? line.end() : raw >= stop ? line.start() : line.offset(column);
            range = new Range(Math.min(anchor, focus), Math.max(anchor, focus));
            if (!ClientBridge.leftPressed(client)) dragging = false;
        }
        Range highlight = match != null ? match : range;
        if (highlight == null || highlight.isEmpty()) return;
        for (int i = first; i < stop; i++) {
            var row = rows.document.line(i);
            if (row.end() <= highlight.start() || row.start() >= highlight.end()) continue;
            var glyphs = rows.glyphs(i, client.font);
            int y = bottom - (i - first) * lineHeight;
            int x1 = Math.round((LEFT + glyphs.pixel(row.column(highlight.start()))) * scale);
            int x2 = Math.round((LEFT + glyphs.pixel(row.column(highlight.end()))) * scale);
            view.fill(x1, Math.round((y - lineHeight) * scale), x2, Math.round(y * scale),
                    match == null ? 0x88478CFF : 0x88ECAB12);
        }
    }
}
