package org.commonmods.chatslice.mixin;

import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = ChatComponent.class, priority = 900)
abstract class ChatCapacityMixin {
    // Yield to history mods that have already replaced the vanilla limit.
    @ModifyConstant(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V",
            constant = @Constant(intValue = 100), require = 0)
    private int chatSlice$capacity(int previous) {
        return Math.max(1000, previous);
    }
}
