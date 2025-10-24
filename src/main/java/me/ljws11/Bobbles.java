package me.ljws11;

import me.ljws11.config.BobblesConfigData;
import me.ljws11.config.BobblesConfigHandler;
import net.fabricmc.api.ClientModInitializer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;

public class Bobbles implements ClientModInitializer {
	public static BobblesConfigData config;

	@Override
	public void onInitializeClient() {
		config = BobblesConfigHandler.loadConfig();

		MinecraftClient.getInstance().execute(() -> {
			GameOptions options = MinecraftClient.getInstance().options;
			options.getBobView().setValue(config.viewBobbing);

			options.write();
		});
	}
}