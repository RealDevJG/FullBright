package me.devjg.fullbright.strategies;

import me.devjg.fullbright.FullbrightManager;

public interface IBrightnessChangerFactory {
    IBrightnessChanger create(FullbrightManager parent);
}
