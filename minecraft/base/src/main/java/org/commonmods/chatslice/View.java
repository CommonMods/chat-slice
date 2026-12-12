package org.commonmods.chatslice;

import net.minecraft.client.gui.components.EditBox;

/** The selection and search logic is independent of the client's graphics backend. */
public interface View {
    void fill(int left, int top, int right, int bottom, int color);
    void text(String text, int x, int y, int color);
    void field(EditBox box);
}
