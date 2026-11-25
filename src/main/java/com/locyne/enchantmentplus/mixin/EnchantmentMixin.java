package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {
    @Inject(method = "getMaxLevel", at = @At("HEAD"), cancellable = true)
    private void enchantmentplus$getMaxLevel(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(EnchantmentPlusConfig.maxLevel((Enchantment) (Object) this));
    }

    @Inject(method = "getFullname", at = @At("HEAD"), cancellable = true)
    private static void enchantmentplus$getFullname(Holder<Enchantment> enchantment, int level,
                                                    CallbackInfoReturnable<Component> cir) {
        cir.setReturnValue(EnchantmentPlusConfig.fullname(enchantment, level));
    }
}
