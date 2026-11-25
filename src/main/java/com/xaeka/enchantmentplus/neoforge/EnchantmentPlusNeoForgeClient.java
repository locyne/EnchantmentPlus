package com.xaeka.enchantmentplus.neoforge;

import com.xaeka.enchantmentplus.ConfigScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class EnchantmentPlusNeoForgeClient {
    private EnchantmentPlusNeoForgeClient() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mc, parent) -> new ConfigScreen(parent));
    }
}
