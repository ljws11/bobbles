package me.ljws11.screen;

import me.ljws11.config.BobblesConfigData;
import me.ljws11.config.BobblesConfigHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.text.Text;

public class BobblesConfigScreen extends Screen {
    private final BobblesConfigData config;
    private final Screen parent;

    public BobblesConfigScreen(Text title, BobblesConfigData config, Screen parent) {
        super(title);
        this.config = config;
        this.parent = parent;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        if (MinecraftClient.getInstance().world == null) {
            this.renderPanoramaBackground(context, deltaTicks);
        } else {
            this.renderDarkening(context);
        }

        super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    protected void init() {
        float[] sMultValues = {0.5F, 0.75F, 1F, 1.25F, 1.5F, 1.75F, 2F};
        float[] sMultCurrentValue = {config.screenBobbingMultiplier};

        float initialSliderValue = 0F;
        for (int i = 0; i < sMultValues.length; i++) {
            if (sMultValues[i] == sMultCurrentValue[0]) {
                initialSliderValue = (float)i / (sMultValues.length - 1);
                break;
            }
        }

        int startY = this.height / 2 - 10 - 24;

        SliderWidget screenBobbingSlider = new SliderWidget(this.width / 2 - 100, startY + 48, 200, 20, Text.translatable("bobbles.options.multiplier").append(": " + sMultCurrentValue[0]), initialSliderValue) {
            @Override
            protected void updateMessage() {
                setMessage(Text.translatable("bobbles.options.multiplier").append(": " + sMultCurrentValue[0]));
            }

            @Override
            protected void applyValue() {
                int index = Math.round((sMultValues.length - 1) * (float)value);
                sMultCurrentValue[0] = sMultValues[index];

                config.screenBobbingMultiplier = sMultCurrentValue[0];
                updateMessage();
                BobblesConfigHandler.saveConfig(config);
            }
        };

        ButtonWidget screenBobbingButton = ButtonWidget.builder(Text.translatable("bobbles.options.screenBobbing").append(": ").append(Text.translatable(config.screenBobbing ? "options.on" : "options.off")), b -> {
            config.screenBobbing = !config.screenBobbing;
            BobblesConfigHandler.saveConfig(config);

            screenBobbingSlider.active = config.viewBobbing && config.screenBobbing;

            b.setMessage(Text.translatable("bobbles.options.screenBobbing").append(": ").append(Text.translatable(config.screenBobbing ? "options.on" : "options.off")));
        })
        .position(this.width / 2 - 100, startY + 24)
        .size(200, 20)
        .build();

        ButtonWidget viewBobbingButton = ButtonWidget.builder(Text.translatable("options.viewBobbing").append(": ").append(Text.translatable(config.viewBobbing ? "options.on" : "options.off")), b -> {
            config.viewBobbing = !config.viewBobbing;
            BobblesConfigHandler.saveConfig(config);

            GameOptions options = MinecraftClient.getInstance().options;
            options.getBobView().setValue(config.viewBobbing);

            options.write();

            screenBobbingButton.active = config.viewBobbing;
            screenBobbingSlider.active = config.viewBobbing && config.screenBobbing;

            b.setMessage(Text.translatable("options.viewBobbing").append(": ").append(Text.translatable(config.viewBobbing ? "options.on" : "options.off")));
        })
        .position(this.width / 2 - 100, startY)
        .size(200, 20)
        .build();

        this.addDrawableChild(viewBobbingButton);
        this.addDrawableChild(screenBobbingButton);
        this.addDrawableChild(screenBobbingSlider);

        this.addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), b -> {
            MinecraftClient.getInstance().setScreen(parent);
        })
        .position(this.width / 2 - 100, this.height - 26)
        .size(200, 20)
        .build());

        screenBobbingButton.active = config.viewBobbing;
        screenBobbingSlider.active = config.viewBobbing && config.screenBobbing;
    }

    @Override
    public void close() {
        MinecraftClient.getInstance().setScreen(parent);
    }
}