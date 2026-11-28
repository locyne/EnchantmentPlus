package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantRandomlyFunction.class)
public abstract class EnchantRandomlyFunctionMixin {
    @Shadow @Final private boolean includeAdditionalCostComponent;

    /**
     * Caps random loot/trade book levels at the configured loot max (default 50)
     * and keeps the additional trade cost formula in sync with the actual level.
     */
    @Inject(method = "enchantItem", at = @At("HEAD"), cancellable = true)
    private void enchantmentplus$enchantItem(ItemStack itemStack, Holder<Enchantment> enchantment, LootContext context,
                                             CallbackInfoReturnable<ItemStack> cir) {
        RandomSource random = context.getRandom();
        int min = enchantment.value().getMinLevel();
        int max = Math.min(EnchantmentPlusConfig.maxLevel(enchantment.value()), EnchantmentPlusConfig.lootMax());
        int level = Mth.nextInt(random, min, Math.max(min, max));
        if (itemStack.is(Items.BOOK)) {
            itemStack = new ItemStack(Items.ENCHANTED_BOOK);
        }
        itemStack.enchant(enchantment, level);
        if (this.includeAdditionalCostComponent && context.hasParameter(LootContextParams.ADDITIONAL_COST_COMPONENT_ALLOWED)) {
            itemStack.set(DataComponents.ADDITIONAL_TRADE_COST, 2 + random.nextInt(5 + level * 10) + 3 * level);
        }
        cir.setReturnValue(itemStack);
    }
}
