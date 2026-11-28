package com.locyne.enchantmentplus.fabric;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.fabricmc.api.ModInitializer;

public class EnchantmentPlusFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        EnchantmentPlusConfig.get();
    }
}
