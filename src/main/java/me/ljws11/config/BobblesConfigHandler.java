package me.ljws11.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BobblesConfigHandler {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("bobbles.json");

    public static BobblesConfigData loadConfig() {
        if (Files.exists(CONFIG_FILE)) {
            try {
                String json = Files.readString(CONFIG_FILE);
                return GSON.fromJson(json, BobblesConfigData.class);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        BobblesConfigData defaultConfig = new BobblesConfigData();
        saveConfig(defaultConfig);
        return defaultConfig;
    }

    public static void saveConfig(BobblesConfigData config) {
        try {
            String json = GSON.toJson(config);
            Files.writeString(CONFIG_FILE, json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}