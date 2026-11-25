package com.xaeka.enchantmentplus.neoforge;

import com.xaeka.enchantmentplus.EnchantmentPlusConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod("enchantmentplus")
public class EnchantmentPlusNeoForge {
    public EnchantmentPlusNeoForge(ModContainer container) {
        EnchantmentPlusConfig.get();
        try {
            Object dist = Class.forName("net.neoforged.fml.loading.FMLEnvironment")
                    .getMethod("getDist").invoke(null);
            if (dist != null && "CLIENT".equals(dist.toString())) {
                Class.forName("com.xaeka.enchantmentplus.neoforge.EnchantmentPlusNeoForgeClient")
                        .getMethod("register", ModContainer.class)
                        .invoke(null, container);
            }
        } catch (Throwable t) {
            org.apache.logging.log4j.LogManager.getLogger("EnchantmentPlus")
                    .warn("[EnchantmentPlus] could not register NeoForge config screen", t);
        }
    }
}
