package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ItemEnchantments.class)
public class ItemEnchantmentsMixin {
    @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 255))
    private static int enchantmentplus$codecMax(int original) {
        return EnchantmentPlusConfig.ABSOLUTE_MAX;
    }

    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 255))
    private int enchantmentplus$ctorMax(int original) {
        return EnchantmentPlusConfig.ABSOLUTE_MAX;
    }
}
