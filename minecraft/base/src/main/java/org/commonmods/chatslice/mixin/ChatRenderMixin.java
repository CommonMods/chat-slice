package org.commonmods.chatslice.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import org.commonmods.chatslice.ChatHost;
import org.commonmods.chatslice.ChatView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
abstract class ChatRenderMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void chatSlice$draw(GuiGraphics graphics, int x, int y, float tick, CallbackInfo ci) {
        var session = ((ChatHost) this).chatSlice$session();
        if (session != null) session.draw(new ChatView(graphics, x, y, tick), x, y);
    }
}
