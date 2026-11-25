package com.xaeka.enchantmentplus.fabric;

import com.xaeka.enchantmentplus.EnchantmentPlusConfig;
import net.fabricmc.api.ModInitializer;

public class EnchantmentPlusFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        EnchantmentPlusConfig.get();
    }
}
