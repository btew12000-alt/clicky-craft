package com.notyug.clickycraft.mixin;

import com.notyug.clickycraft.ClickSounds;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseMixin {
    @Inject(method = "onButton", at = @At("HEAD"))
    private void clicky$button(long window, MouseButtonInfo info, int action, CallbackInfo ci) {
        if (action == 1) ClickSounds.mouse(info.button());
    }
}
