package me.devjg.fullbright.common;

import java.util.function.Consumer;

public class Animator {
    private EasingFunction easingFunction;

    private Runnable onAnimationFinished;
    private Consumer<Float> onAnimationTick;

    private double duration;
    private double elapsedTimeTicks = 0;

    public Animator(double duration, EasingFunction easingFunction) {
        this.duration = duration;
        this.easingFunction = easingFunction;
    }

    public void tick() {
        elapsedTimeTicks++;

        double animationProgress = (elapsedTimeTicks / 20) / Math.max(1e-8f, duration);
        animationProgress = Math.min(animationProgress, 1);

        float interpolationFactor = easingFunction.apply((float)animationProgress);
        onAnimationTick.accept(interpolationFactor);

        if (animationProgress >= 1) {
            elapsedTimeTicks = 0;
            onAnimationFinished.run();
        }
    }

    public void resetElapsedTime() {
        elapsedTimeTicks = 0;
    }

    public void setEasingFunction(EasingFunction easingFunction) {
        this.easingFunction = easingFunction;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public void setOnAnimationTick(Consumer<Float> onAnimationTick) {
        this.onAnimationTick = onAnimationTick;
    }

    public void setOnAnimationFinished(Runnable onAnimationFinished) {
        this.onAnimationFinished = onAnimationFinished;
    }

    @FunctionalInterface
    public interface EasingFunction {
        float apply(float f);
    }
}
