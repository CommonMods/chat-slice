package org.commonmods.chatslice;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.sdl.SDLMouse;

public final class ClientBridge {
    static ChatComponent chat(Minecraft client) {
        return client.gui.hud.getChat();
    }

    static boolean leftPressed(Minecraft client) {
        return (SDLMouse.SDL_GetMouseState(null, null) & SDLMouse.SDL_BUTTON_LMASK) != 0;
    }

    public static int shortcut(KeyEvent event) {
        return event.shortcutKey();
    }
}
