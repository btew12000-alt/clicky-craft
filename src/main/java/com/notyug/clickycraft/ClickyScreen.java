package com.notyug.clickycraft;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClickyScreen extends Screen {
    private final Screen parent;
    private final ClickyConfig c = ClickyConfig.INSTANCE;

    public ClickyScreen(Screen parent) {
        super(Component.literal("ClickyCraft Settings"));
        this.parent = parent;
    }

    private static Component label(String name, boolean on) {
        return Component.literal(name + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100, y = height / 4;
        addRenderableWidget(Button.builder(label("Mod sounds", c.enabled), b -> {
            c.enabled = !c.enabled; b.setMessage(label("Mod sounds", c.enabled));
        }).bounds(x, y, 200, 20).build());
        addRenderableWidget(Button.builder(label("Keyboard", c.keyboard), b -> {
            c.keyboard = !c.keyboard; b.setMessage(label("Keyboard", c.keyboard));
        }).bounds(x, y + 24, 200, 20).build());
        addRenderableWidget(Button.builder(label("Mouse", c.mouse), b -> {
            c.mouse = !c.mouse; b.setMessage(label("Mouse", c.mouse));
        }).bounds(x, y + 48, 200, 20).build());
        addRenderableWidget(new AbstractSliderButton(x, y + 72, 200, 20,
                Component.literal("Volume: " + c.volume + "%"), c.volume / 100.0) {
            @Override protected void updateMessage() { setMessage(Component.literal("Volume: " + c.volume + "%")); }
            @Override protected void applyValue() { c.volume = (int) Math.round(value * 100); }
        });
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(x, y + 108, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, height / 4 - 24, 0xFFFFFFFF);
    }

    @Override
    public void onClose() {
        c.save();
        minecraft.setScreen(parent);
    }
}
