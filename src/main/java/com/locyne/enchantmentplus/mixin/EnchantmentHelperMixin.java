package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {
    /**
     * Replaces the vanilla enchanting-table candidate calculation.
     * The table's "enchantment cost" (1..30) is mapped proportionally to the configured
     * (capped) max level, so 30 levels can roll the full table max instead of being
     * limited by the vanilla per-level cost curve.
     */
    @Inject(method = "getAvailableEnchantmentResults", at = @At("HEAD"), cancellable = true)
    private static void enchantmentplus$tableResults(int value, ItemStack itemStack,
                                                     Stream<Holder<Enchantment>> source,
                                                     CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
        List<EnchantmentInstance> results = new ArrayList<>();
        boolean isBook = itemStack.is(Items.BOOK);
        int tableMax = EnchantmentPlusConfig.tableMax();
        source.filter(holder -> holder.value().isPrimaryItem(itemStack) || isBook).forEach(holder -> {
            int max = Math.min(EnchantmentPlusConfig.maxLevel(holder.value()), tableMax);
            int level = (int) Math.round(value * (double) max / 30.0D);
            level = Math.max(1, Math.min(level, max));
            results.add(new EnchantmentInstance(holder, level));
        });
        cir.setReturnValue(results);
    }
}
