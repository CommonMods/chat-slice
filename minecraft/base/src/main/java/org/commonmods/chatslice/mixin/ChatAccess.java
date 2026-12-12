package org.commonmods.chatslice.mixin;

import java.util.List;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatComponent.class)
public interface ChatAccess {
    @Accessor("trimmedMessages") List<?> chatSlice$rows();
    @Accessor("allMessages") List<?> chatSlice$messages();
    @Accessor("chatScrollbarPos") int chatSlice$scroll();
    @Invoker("getScale") double chatSlice$scale();
    @Invoker("getLineHeight") int chatSlice$lineHeight();
}
