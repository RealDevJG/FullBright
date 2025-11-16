package me.devjg.fullbright.common;

import java.util.function.Consumer;

public class Animator {
    private final EasingFunction easingFunction;
    private final Runnable onAnimationFinished;
    private final Consumer<Float> animationUpdater;

    private double duration;
    private double elapsedTimeTicks = 0;

    public Animator(double duration, EasingFunction easingFunction, Consumer<Float> animationUpdater, Runnable onAnimationFinished) {
        this.duration = duration;
        this.easingFunction = easingFunction;
        this.onAnimationFinished = onAnimationFinished;
        this.animationUpdater = animationUpdater;
    }

    public void tick() {
        elapsedTimeTicks++;

        double animationProgress = (elapsedTimeTicks / 20) / Math.max(1e-8f, duration);
        animationProgress = Math.min(animationProgress, 1);

        float interpolationFactor = easingFunction.apply((float)animationProgress);
        animationUpdater.accept(interpolationFactor);

        if (animationProgress >= 1) {
            elapsedTimeTicks = 0;
            onAnimationFinished.run();
        }
    }

    public void resetElapsedTime() {
        elapsedTimeTicks = 0;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    @FunctionalInterface
    public interface EasingFunction {
        float apply(float f);
    }
}
