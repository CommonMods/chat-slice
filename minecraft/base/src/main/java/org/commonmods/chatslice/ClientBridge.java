package org.commonmods.chatslice;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import org.lwjgl.glfw.GLFW;

final class ClientBridge {
    static ChatComponent chat(Minecraft client) {
        return client.gui.getChat();
    }

    static boolean leftPressed(Minecraft client) {
        long window = client.getWindow().getWindow();
        return GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
    }
}
