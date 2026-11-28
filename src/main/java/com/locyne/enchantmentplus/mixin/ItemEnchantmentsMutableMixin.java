package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ItemEnchantments.Mutable.class)
public class ItemEnchantmentsMutableMixin {
    @ModifyConstant(method = "set", constant = @Constant(intValue = 255))
    private int enchantmentplus$setMax(int original) {
        return EnchantmentPlusConfig.ABSOLUTE_MAX;
    }

    @ModifyConstant(method = "upgrade", constant = @Constant(intValue = 255))
    private int enchantmentplus$upgradeMax(int original) {
        return EnchantmentPlusConfig.ABSOLUTE_MAX;
    }
}
