package me.ljws11.mixin.renderer;

import me.ljws11.Bobbles;
import me.ljws11.config.BobblesConfigData;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
    @Unique
    private BobblesConfigData config = Bobbles.config;

    @Redirect(
            method = "renderWorld",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/GameRenderer;bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V"
            )
    )
    private void disableScreenBobbing(GameRenderer instance, MatrixStack matrices, float tickDelta) {
        GameRendererAccessor accessor = (GameRendererAccessor) instance;

        if (config.viewBobbing) {
            if (config.screenBobbing) {
                float scaledTickDelta = MathHelper.clamp(tickDelta * config.screenBobbingMultiplier, 0.0F, 1.0F);
                accessor.invokeBobView(matrices, scaledTickDelta);
            }
        }
    }
}