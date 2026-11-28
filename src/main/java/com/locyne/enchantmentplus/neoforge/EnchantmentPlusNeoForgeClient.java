package com.locyne.enchantmentplus.neoforge;

import com.locyne.enchantmentplus.client.ConfigScreens;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class EnchantmentPlusNeoForgeClient {
    private EnchantmentPlusNeoForgeClient() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mc, parent) -> ConfigScreens.create(parent));
    }
}
