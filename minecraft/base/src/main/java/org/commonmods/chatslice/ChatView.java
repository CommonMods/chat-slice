package org.commonmods.chatslice;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;

public record ChatView(GuiGraphics graphics, int mouseX, int mouseY, float tick) implements View {
    @Override public void fill(int left, int top, int right, int bottom, int color) {
        graphics.fill(left, top, right, bottom, color);
    }

    @Override public void text(String text, int x, int y, int color) {
        graphics.drawString(Minecraft.getInstance().font, text, x, y, color);
    }

    @Override public void field(EditBox box) {
        box.render(graphics, mouseX, mouseY, tick);
    }
}
