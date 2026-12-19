package com.notyug.clickycraft;

import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public class ClickyConfig {
    public boolean enabled = true;
    public boolean keyboard = true;
    public boolean mouse = true;
    public int volume = 40;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("clickycraft.json");
    public static final ClickyConfig INSTANCE = load();

    private static ClickyConfig load() {
        try {
            ClickyConfig c = new Gson().fromJson(Files.readString(FILE), ClickyConfig.class);
            if (c != null) return c;
        } catch (Exception ignored) {}
        return new ClickyConfig();
    }

    public void save() {
        try { Files.writeString(FILE, new Gson().toJson(this)); } catch (Exception ignored) {}
    }
}
