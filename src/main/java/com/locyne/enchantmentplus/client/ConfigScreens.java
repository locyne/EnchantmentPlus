package com.locyne.enchantmentplus.client;

import com.locyne.enchantmentplus.ConfigScreen;
import net.minecraft.client.gui.screens.Screen;

public final class ConfigScreens {
    private ConfigScreens() {
    }

    /**
     * Uses Cloth Config when it is installed, otherwise falls back to the built-in
     * JSON editor screen. The Cloth class is resolved reflectively so the mod still
     * loads on instances without Cloth Config.
     */
    public static Screen create(Screen parent) {
        try {
            Class<?> cloth = Class.forName("com.locyne.enchantmentplus.client.ClothConfigScreen");
            return (Screen) cloth.getMethod("create", Screen.class).invoke(null, parent);
        } catch (Throwable ignored) {
            return new ConfigScreen(parent);
        }
    }
}
