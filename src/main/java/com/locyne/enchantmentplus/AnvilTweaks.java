package com.locyne.enchantmentplus;

import net.minecraft.core.Holder;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.lang.reflect.Field;
import java.util.Map;

/** Shared anvil logic used by the Fabric and NeoForge mixins. */
public final class AnvilTweaks {
    private static final Logger LOGGER = LogManager.getLogger("EnchantmentPlus");
    private static final Field INPUT_SLOTS = field(ItemCombinerMenu.class, "inputSlots");
    private static final Field RESULT_SLOTS = field(ItemCombinerMenu.class, "resultSlots");
    private static final Field COST = field(AnvilMenu.class, "cost");

    private AnvilTweaks() {
    }

    private static Field field(Class<?> owner, String name) {
        try {
            Field f = owner.getDeclaredField(name);
            f.setAccessible(true);
            return f;
        } catch (Throwable t) {
            LOGGER.error("[EnchantmentPlus] could not access field {}.{}", owner.getSimpleName(), name, t);
            return null;
        }
    }

    public static void apply(AnvilMenu menu) {
        if (INPUT_SLOTS == null || RESULT_SLOTS == null || COST == null) {
            return;
        }
        try {
            Container inputSlots = (Container) INPUT_SLOTS.get(menu);
            ResultContainer resultSlots = (ResultContainer) RESULT_SLOTS.get(menu);
            DataSlot cost = (DataSlot) COST.get(menu);
            combineBooks(menu, inputSlots, resultSlots, cost);
            scaleCost(menu, resultSlots, cost);
        } catch (Throwable t) {
            LOGGER.error("[EnchantmentPlus] anvil tweak failed", t);
        }
    }

    private static void combineBooks(AnvilMenu menu, Container inputSlots, ResultContainer resultSlots, DataSlot cost) {
        if (!EnchantmentPlusConfig.anvilCombine()) {
            return;
        }
        ItemStack left = inputSlots.getItem(0);
        ItemStack right = inputSlots.getItem(1);
        if (!left.is(Items.ENCHANTED_BOOK) || !right.is(Items.ENCHANTED_BOOK)) {
            return;
        }
        ItemEnchantments leftEnchants = EnchantmentHelper.getEnchantmentsForCrafting(left);
        ItemEnchantments rightEnchants = EnchantmentHelper.getEnchantmentsForCrafting(right);
        if (leftEnchants.keySet().size() != 1 || rightEnchants.keySet().size() != 1) {
            return;
        }
        Map.Entry<Holder<Enchantment>, Integer> leftEntry = leftEnchants.entrySet().iterator().next();
        Map.Entry<Holder<Enchantment>, Integer> rightEntry = rightEnchants.entrySet().iterator().next();
        if (!leftEntry.getKey().equals(rightEntry.getKey())) {
            return;
        }
        int level = leftEntry.getValue();
        if (level != rightEntry.getValue()) {
            return;
        }
        int max = EnchantmentPlusConfig.maxLevel(leftEntry.getKey().value());
        if (level >= max) {
            return;
        }
        ItemStack result = EnchantmentHelper.createBook(new EnchantmentInstance(leftEntry.getKey(), level + 1));
        resultSlots.setItem(0, result);
        cost.set(EnchantmentPlusConfig.anvilCost());
        menu.broadcastChanges();
    }

    private static void scaleCost(AnvilMenu menu, ResultContainer resultSlots, DataSlot cost) {
        ItemStack result = resultSlots.getItem(0);
        if (result.isEmpty()) {
            return;
        }
        int current = cost.get();
        if (current <= 0) {
            return;
        }
        ItemEnchantments enchantments = EnchantmentHelper.getEnchantmentsForCrafting(result);
        double ratio = 1.0D;
        boolean needsScaling = false;
        for (Map.Entry<Holder<Enchantment>, Integer> entry : enchantments.entrySet()) {
            Enchantment enchantment = entry.getKey().value();
            int vanillaMax = enchantment.definition().maxLevel();
            int configuredMax = EnchantmentPlusConfig.maxLevel(enchantment);
            if (configuredMax > vanillaMax) {
                ratio = Math.min(ratio, vanillaMax / (double) configuredMax);
                needsScaling = true;
            }
        }
        if (!needsScaling) {
            return;
        }
        int scaled = Math.max(1, (int) Math.round(current * ratio));
        if (scaled != current) {
            cost.set(scaled);
            menu.broadcastChanges();
        }
    }
}
