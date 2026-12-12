package org.commonmods.chatslice.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import org.commonmods.chatslice.ChatHost;
import org.commonmods.chatslice.ChatSession;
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
    private void chatSlice$key(int key, int scan, int modifiers, CallbackInfoReturnable<Boolean> ci) {
        if (chatSlice$session.key(key, Screen.hasControlDown(), Screen.hasShiftDown(),
                box -> box.keyPressed(key, scan, modifiers))) ci.setReturnValue(true);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void chatSlice$searchClick(double x, double y, int button, CallbackInfoReturnable<Boolean> ci) {
        if (button == 0 && chatSlice$session.click(x, y, box -> box.mouseClicked(x, y, button))) {
            ci.setReturnValue(true);
        }
    }

    @Inject(method = "mouseClicked", at = @At("RETURN"))
    private void chatSlice$select(double x, double y, int button, CallbackInfoReturnable<Boolean> ci) {
        if (button == 0) chatSlice$session.select(x, y, ci.getReturnValueZ());
    }
}
