package org.commonmods.chatslice;

import net.minecraft.client.GuiMessage;
import net.minecraft.util.FormattedCharSequence;

final class Messages {
    static FormattedCharSequence content(Object row) {
        return ((GuiMessage.Line) row).content();
    }

    static boolean last(Object row) {
        return ((GuiMessage.Line) row).endOfEntry();
    }

    static String original(Object row, int index, java.util.List<?> messages) {
        return index < messages.size() ? ((GuiMessage) messages.get(index)).content().getString() : "";
    }
}
