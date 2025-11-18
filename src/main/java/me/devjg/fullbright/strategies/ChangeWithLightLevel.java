package me.devjg.fullbright.strategies;

import me.devjg.fullbright.FullbrightManager;
import me.devjg.fullbright.common.Animator;
import me.devjg.fullbright.common.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.lighting.LightEngine;

public class ChangeWithLightLevel implements IBrightnessChanger {
    private final FullbrightManager fullbrightManager;

    private Animator brightnessAnimator;
    private double previousGammaValue;
    private double targetGamma;

    // TODO: make configurable in gui with ability to set back to defaults
    private static final double MAX_GAMMA = 12.0;
    private static final double NIGHT_SUFURACE_GAMMA = 1.0;
    private static final double MIN_GAMMA = 0.3;
    private static final double EPSILON = 1e-6;
    private static final int SHELTERED_ENOUGH_LIGHT_LEVEL = 12;

    public ChangeWithLightLevel(FullbrightManager fullbrightManager) {
        this.fullbrightManager = fullbrightManager;
    }

    @Override
    public void changeBrightnessIfRequired() {
        calculateTargetGamma();

        if (previousGammaValue != targetGamma)
            fullbrightManager.setChangingBrightness(true);
    }

    @Override
    public void setAnimator(Animator animator) {
        brightnessAnimator = animator;

        brightnessAnimator.setOnAnimationTick(this::onAnimationTick);
        brightnessAnimator.setOnAnimationFinished(this::onAnimationFinished);

        brightnessAnimator.setEasingFunction((t) -> { return t; });
        brightnessAnimator.resetElapsedTime();
    }

    private void calculateTargetGamma() {
        Minecraft minecraft = Minecraft.getInstance();
        Level level = minecraft.level;
        Entity playerCamera = minecraft.getCameraEntity();

        if (playerCamera == null)
            return;

        // using camera for compatibility with freecam
        BlockPos playerBlockPos = playerCamera.blockPosition();

        int maxLight = level.getChunkSource().getLightEngine().getRawBrightness(playerBlockPos, 0);
        int skyLight = level.getBrightness(LightLayer.SKY, playerBlockPos);
        int blockLight = level.getBrightness(LightLayer.BLOCK, playerBlockPos);

        boolean isCurrentlyDarkOutside = level.isDarkOutside();
        double newGamma;

        if (!isCurrentlyDarkOutside) {
            newGamma = Mth.map(maxLight, 0, LightEngine.MAX_LEVEL, MAX_GAMMA, MIN_GAMMA);
        } else {
            double max = (skyLight > SHELTERED_ENOUGH_LIGHT_LEVEL) ? NIGHT_SUFURACE_GAMMA : MAX_GAMMA;
            newGamma = Mth.map(blockLight, 0.0, LightEngine.MAX_LEVEL, max, MIN_GAMMA);
        }

        if (Math.abs(newGamma - targetGamma) < EPSILON)
            return;

        targetGamma = newGamma;
        brightnessAnimator.resetElapsedTime();;
    }

    private void onAnimationTick(Float interpolationFactor) {
        previousGammaValue = Minecraft.getInstance().options.gamma().get();

        double fromGamma = previousGammaValue;
        double toGamma = targetGamma;

        double newGamma = Utils.lerp(fromGamma, toGamma, interpolationFactor);
        Minecraft.getInstance().options.gamma().set(newGamma);
    }

    private void onAnimationFinished() {
        fullbrightManager.setChangingBrightness(false);
    }
}
