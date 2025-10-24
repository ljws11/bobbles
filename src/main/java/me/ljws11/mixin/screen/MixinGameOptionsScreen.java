package me.ljws11.mixin.screen;

import me.ljws11.Bobbles;
import me.ljws11.screen.BobblesConfigScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.OptionListWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameOptionsScreen.class)
public class MixinGameOptionsScreen {
    @Shadow protected @Nullable OptionListWidget body;
    @Final @Shadow protected GameOptions gameOptions;

    @Unique
    private ButtonWidget customBobbingWidget;

    @Inject(method = "initBody", at = @At("TAIL"))
    private void onInitBody(CallbackInfo ci) {
        if (body == null) return;

        var bobbingOption = gameOptions.getBobView();
        var bobbingWidget = body.getWidgetFor(bobbingOption);

        if (bobbingWidget == null) return;

        bobbingWidget.visible = false;

        Screen thisScreen = (Screen) (Object) this;

        customBobbingWidget = ButtonWidget.builder(Text.translatable("options.viewBobbing"), b -> {
            Screen currentScreen = MinecraftClient.getInstance().currentScreen;
            MinecraftClient.getInstance().setScreen(new BobblesConfigScreen(Text.translatable("bobbles.configScreenTitle"), Bobbles.config, thisScreen));
        }).build();

        customBobbingWidget.active = true;

        body.addWidgetEntry(customBobbingWidget, null);
    }
}