package org.commonmods.chatslice;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

public final class ClientBridge {
    static ChatComponent chat(Minecraft client) {
        return client.gui.hud.getChat();
    }

    static boolean leftPressed(Minecraft client) {
        long window = client.getWindow().handle();
        return GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
    }

    public static int shortcut(KeyEvent event) {
        return event.key();
    }
}
