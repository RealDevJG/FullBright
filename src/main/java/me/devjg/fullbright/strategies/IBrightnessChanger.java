package me.devjg.fullbright.strategies;

import me.devjg.fullbright.common.Animator;

public interface IBrightnessChanger {
    void changeBrightnessIfRequired();
    void setAnimator(Animator animator);
    void onReady();
}
