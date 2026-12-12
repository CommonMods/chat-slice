package org.commonmods.chatslice.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.commonmods.chatslice.ChatHost;
import org.commonmods.chatslice.ChatSession;
import org.commonmods.chatslice.ClientBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
abstract class ChatScreenMixin implements ChatHost {
    @Shadow protected EditBox input;
    @Unique private ChatSession chatSlice$session;

    @Override
    public ChatSession chatSlice$session() {
        return chatSlice$session;
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void chatSlice$init(CallbackInfo ci) {
        chatSlice$session = new ChatSession((ChatScreen) (Object) this, input);
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void chatSlice$key(KeyEvent event, CallbackInfoReturnable<Boolean> ci) {
        if (chatSlice$session.key(ClientBridge.shortcut(event), event.hasControlDownWithQuirk(), event.hasShiftDown(),
                box -> box.keyPressed(event))) ci.setReturnValue(true);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void chatSlice$searchClick(MouseButtonEvent event, boolean twice, CallbackInfoReturnable<Boolean> ci) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT && chatSlice$session.click(event.x(), event.y(), box -> box.mouseClicked(event, twice))) {
            ci.setReturnValue(true);
        }
    }

    @Inject(method = "mouseClicked", at = @At("RETURN"))
    private void chatSlice$select(MouseButtonEvent event, boolean twice, CallbackInfoReturnable<Boolean> ci) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT) chatSlice$session.select(event.x(), event.y(), ci.getReturnValueZ());
    }
}
