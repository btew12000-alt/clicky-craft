package com.notyug.clickycraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import org.lwjgl.glfw.GLFW;

public final class ClickSounds {
    public static void key(int key) {
        if (!ClickyConfig.INSTANCE.keyboard) return;
        String name = switch (key) {
            case GLFW.GLFW_KEY_SPACE -> "space";
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> "enter";
            case GLFW.GLFW_KEY_BACKSPACE -> "backspace";
            case GLFW.GLFW_KEY_TAB, GLFW.GLFW_KEY_CAPS_LOCK,
                 GLFW.GLFW_KEY_LEFT_SHIFT, GLFW.GLFW_KEY_RIGHT_SHIFT,
                 GLFW.GLFW_KEY_LEFT_CONTROL, GLFW.GLFW_KEY_RIGHT_CONTROL,
                 GLFW.GLFW_KEY_LEFT_ALT, GLFW.GLFW_KEY_RIGHT_ALT -> "modifier";
            default -> "key";
        };
        // each letter gets its own slight pitch, like a real board
        float pitch = name.equals("key") ? 0.92f + Math.floorMod(key * 7, 17) * 0.01f : 1.0f;
        play(name, pitch);
    }

    public static void mouse(int button) {
        if (!ClickyConfig.INSTANCE.mouse) return;
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) play("left", 1.0f);
        else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) play("right", 1.0f);
    }

    public static void play(String name, float pitch) {
        ClickyConfig c = ClickyConfig.INSTANCE;
        Minecraft mc = Minecraft.getInstance();
        if (!c.enabled || c.volume <= 0 || mc.getSoundManager() == null) return;
        SoundEvent sound = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("clickycraft", name));
        mc.getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch, c.volume / 100f));
    }
}
