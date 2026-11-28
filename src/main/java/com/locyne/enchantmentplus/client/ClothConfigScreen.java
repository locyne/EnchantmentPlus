package com.locyne.enchantmentplus.client;

import com.locyne.enchantmentplus.EnchantmentPlusConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClothConfigScreen {
    private ClothConfigScreen() {
    }

    public static Screen create(Screen parent) {
        EnchantmentPlusConfig cfg = EnchantmentPlusConfig.copyOfCurrent();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("enchantmentplus.config.title"))
                .setDoesConfirmSave(false);
        ConfigEntryBuilder eb = builder.entryBuilder();

        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("enchantmentplus.config.general"));
        general.addEntry(eb.startBooleanToggle(Component.translatable("enchantmentplus.config.roman"), "ROMAN".equalsIgnoreCase(cfg.displayMode))
                .setDefaultValue(false)
                .setSaveConsumer(v -> cfg.displayMode = v ? "ROMAN" : "ARABIC")
                .setTooltip(Component.translatable("enchantmentplus.config.roman.tooltip"))
                .build());
        general.addEntry(eb.startIntField(Component.translatable("enchantmentplus.config.table"), cfg.tableMaxLevel)
                .setMin(1)
                .setMax(EnchantmentPlusConfig.ABSOLUTE_MAX)
                .setDefaultValue(10)
                .setSaveConsumer(v -> cfg.tableMaxLevel = v)
                .setTooltip(Component.translatable("enchantmentplus.config.table.tooltip"))
                .build());
        general.addEntry(eb.startIntField(Component.translatable("enchantmentplus.config.loot"), cfg.lootMaxLevel)
                .setMin(1)
                .setMax(EnchantmentPlusConfig.ABSOLUTE_MAX)
                .setDefaultValue(10)
                .setSaveConsumer(v -> cfg.lootMaxLevel = v)
                .build());
        general.addEntry(eb.startIntField(Component.translatable("enchantmentplus.config.creative"), cfg.creativeAllLevelsCap)
                .setMin(1)
                .setMax(EnchantmentPlusConfig.ABSOLUTE_MAX)
                .setDefaultValue(10)
                .setSaveConsumer(v -> cfg.creativeAllLevelsCap = v)
                .build());
        general.addEntry(eb.startBooleanToggle(Component.translatable("enchantmentplus.config.anvil_combine"), cfg.anvilCombine)
                .setDefaultValue(true)
                .setSaveConsumer(v -> cfg.anvilCombine = v)
                .build());
        general.addEntry(eb.startIntField(Component.translatable("enchantmentplus.config.anvil_cost"), cfg.anvilCombineCost)
                .setMin(1)
                .setMax(100)
                .setDefaultValue(1)
                .setSaveConsumer(v -> cfg.anvilCombineCost = v)
                .build());

        ConfigCategory levels = builder.getOrCreateCategory(Component.translatable("enchantmentplus.config.levels"));
        for (String id : EnchantmentPlusConfig.enchantmentIds()) {
            String key = EnchantmentPlusConfig.translationKey(id);
            Component label = key == null ? Component.literal(id) : Component.translatable(key);
            int cap = EnchantmentPlusConfig.hardCapOf(id);
            int value = cfg.enchantments.getOrDefault(id, EnchantmentPlusConfig.defaultOf(id));
            int def = EnchantmentPlusConfig.defaultOf(id);
            java.util.List<Component> tips = new java.util.ArrayList<>();
            tips.add(Component.translatable("enchantmentplus.tooltip.range", 1, cap));
            if (cap >= EnchantmentPlusConfig.ABSOLUTE_MAX) {
                tips.add(Component.translatable("enchantmentplus.tooltip.no_limit"));
            } else {
                String reasonKey = EnchantmentPlusConfig.capReasonKey(id);
                if (reasonKey != null) {
                    tips.add(Component.translatable("enchantmentplus.tooltip.reason", Component.translatable(reasonKey)));
                }
            }
            levels.addEntry(eb.startIntField(label, value)
                    .setMin(1)
                    .setMax(cap)
                    .setDefaultValue(def)
                    .setSaveConsumer(v -> cfg.enchantments.put(id, v))
                    .setTooltip(tips.toArray(new Component[0]))
                    .build());
        }

        builder.setSavingRunnable(() -> EnchantmentPlusConfig.saveFromGui(cfg));
        return builder.build();
    }
}
