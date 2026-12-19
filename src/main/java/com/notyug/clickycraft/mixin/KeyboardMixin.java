package com.notyug.clickycraft.mixin;

import com.notyug.clickycraft.ClickSounds;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void clicky$key(long window, int action, KeyEvent event, CallbackInfo ci) {
        if (action == 1) ClickSounds.key(event.key());
    }
}
