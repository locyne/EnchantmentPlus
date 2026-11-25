package com.locyne.enchantmentplus;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** Config + runtime helpers for EnchantmentPlus. */
public final class EnchantmentPlusConfig {
    private static final Logger LOGGER = LogManager.getLogger("EnchantmentPlus");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = Path.of("config", "enchantmentplus.json");

    public static final int ABSOLUTE_MAX = 500;

    /** Mechanically safe upper limits (config values are clamped to these). */
    private static final Map<String, Integer> HARD_CAPS = new LinkedHashMap<>();
    static {
        HARD_CAPS.put("minecraft:infinity", 1);
        HARD_CAPS.put("minecraft:mending", 1);
        HARD_CAPS.put("minecraft:silk_touch", 1);
        HARD_CAPS.put("minecraft:channeling", 1);
        HARD_CAPS.put("minecraft:aqua_affinity", 1);
        HARD_CAPS.put("minecraft:binding_curse", 1);
        HARD_CAPS.put("minecraft:vanishing_curse", 1);
        HARD_CAPS.put("minecraft:flame", 1);
        HARD_CAPS.put("minecraft:depth_strider", 3);
        HARD_CAPS.put("minecraft:quick_charge", 5);
        HARD_CAPS.put("minecraft:swift_sneak", 5);
        HARD_CAPS.put("minecraft:frost_walker", 14);
        HARD_CAPS.put("minecraft:multishot", 18);
        HARD_CAPS.put("minecraft:loyalty", 86);
        HARD_CAPS.put("minecraft:piercing", 127);
        HARD_CAPS.put("minecraft:soul_speed", 100);
        HARD_CAPS.put("minecraft:lure", 5);
        HARD_CAPS.put("minecraft:riptide", 3);
    }

    /** Human-readable reason keys for enchantments whose cap is below 500. */
    private static final Map<String, String> CAP_REASONS = new LinkedHashMap<>();
    static {
        CAP_REASONS.put("minecraft:infinity", "enchantmentplus.reason.infinity");
        CAP_REASONS.put("minecraft:mending", "enchantmentplus.reason.mending");
        CAP_REASONS.put("minecraft:silk_touch", "enchantmentplus.reason.silk_touch");
        CAP_REASONS.put("minecraft:channeling", "enchantmentplus.reason.channeling");
        CAP_REASONS.put("minecraft:aqua_affinity", "enchantmentplus.reason.aqua_affinity");
        CAP_REASONS.put("minecraft:binding_curse", "enchantmentplus.reason.curse");
        CAP_REASONS.put("minecraft:vanishing_curse", "enchantmentplus.reason.curse");
        CAP_REASONS.put("minecraft:flame", "enchantmentplus.reason.flame");
        CAP_REASONS.put("minecraft:depth_strider", "enchantmentplus.reason.depth_strider");
        CAP_REASONS.put("minecraft:riptide", "enchantmentplus.reason.riptide");
        CAP_REASONS.put("minecraft:quick_charge", "enchantmentplus.reason.quick_charge");
        CAP_REASONS.put("minecraft:swift_sneak", "enchantmentplus.reason.swift_sneak");
        CAP_REASONS.put("minecraft:frost_walker", "enchantmentplus.reason.frost_walker");
        CAP_REASONS.put("minecraft:multishot", "enchantmentplus.reason.multishot");
        CAP_REASONS.put("minecraft:loyalty", "enchantmentplus.reason.loyalty");
        CAP_REASONS.put("minecraft:piercing", "enchantmentplus.reason.piercing");
        CAP_REASONS.put("minecraft:soul_speed", "enchantmentplus.reason.soul_speed");
        CAP_REASONS.put("minecraft:lure", "enchantmentplus.reason.lure");
    }

    /** Defaults that differ from "min(10, hard cap)". */
    private static final Map<String, Integer> DEFAULT_OVERRIDES = new LinkedHashMap<>();
    static {
        DEFAULT_OVERRIDES.put("minecraft:multishot", 5);
        DEFAULT_OVERRIDES.put("minecraft:soul_speed", 5);
    }

    private static final String[] VANILLA_IDS = {
        "aqua_affinity", "bane_of_arthropods", "binding_curse", "blast_protection", "breach", "channeling",
        "density", "depth_strider", "efficiency", "feather_falling", "fire_aspect", "fire_protection",
        "flame", "fortune", "frost_walker", "impaling", "infinity", "knockback", "looting", "loyalty",
        "luck_of_the_sea", "lunge", "lure", "mending", "multishot", "piercing", "power",
        "projectile_protection", "protection", "punch", "quick_charge", "respiration", "riptide",
        "sharpness", "silk_touch", "smite", "soul_speed", "sweeping_edge", "swift_sneak", "thorns",
        "unbreaking", "vanishing_curse", "wind_burst"
    };

    public int configVersion = 2;
    public String displayMode = "ARABIC";
    public int tableMaxLevel = 10;
    public int lootMaxLevel = 10;
    public boolean anvilCombine = true;
    public int anvilCombineCost = 1;
    public int creativeAllLevelsCap = 10;
    public int unknownEnchantmentMaxLevel = -1;
    public Map<String, Integer> enchantments = new LinkedHashMap<>();

    private static EnchantmentPlusConfig instance;
    private static boolean arabic = true;

    public EnchantmentPlusConfig() {
    }

    public static EnchantmentPlusConfig get() {
        if (instance == null) {
            synchronized (EnchantmentPlusConfig.class) {
                if (instance == null) {
                    instance = load();
                    arabic = "ARABIC".equalsIgnoreCase(instance.displayMode);
                }
            }
        }
        return instance;
    }

    public static EnchantmentPlusConfig defaults() {
        EnchantmentPlusConfig cfg = new EnchantmentPlusConfig();
        cfg.enchantments = new LinkedHashMap<>();
        for (String id : VANILLA_IDS) {
            String full = "minecraft:" + id;
            int cap = HARD_CAPS.getOrDefault(full, ABSOLUTE_MAX);
            int def = DEFAULT_OVERRIDES.getOrDefault(full, Math.min(10, cap));
            cfg.enchantments.put(full, def);
        }
        return cfg;
    }

    private static EnchantmentPlusConfig load() {
        EnchantmentPlusConfig def = defaults();
        try {
            if (Files.exists(CONFIG_PATH)) {
                String json = Files.readString(CONFIG_PATH, StandardCharsets.UTF_8);
                boolean hasVersion = json.contains("\"configVersion\"");
                EnchantmentPlusConfig loaded = GSON.fromJson(json, EnchantmentPlusConfig.class);
                if (loaded != null) {
                    boolean clamped = sanitize(loaded);
                    if (!hasVersion || loaded.configVersion != 2) {
                        try {
                            Files.copy(CONFIG_PATH, CONFIG_PATH.resolveSibling("enchantmentplus.json.v1.bak"),
                                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                        } catch (IOException ignored) {
                        }
                        Files.writeString(CONFIG_PATH, GSON.toJson(def), StandardCharsets.UTF_8);
                        LOGGER.info("[EnchantmentPlus] migrated config to v2 defaults (old file backed up as enchantmentplus.json.v1.bak)");
                        return def;
                    }
                    if (clamped) {
                        Files.writeString(CONFIG_PATH, GSON.toJson(loaded), StandardCharsets.UTF_8);
                        LOGGER.info("[EnchantmentPlus] clamped config values to current hard caps");
                    }
                    LOGGER.info("[EnchantmentPlus] loaded config: {} entries, display={}, tableMax={}, lootMax={}",
                            loaded.enchantments.size(), loaded.displayMode, loaded.tableMaxLevel, loaded.lootMaxLevel);
                    return loaded;
                }
            }
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(def), StandardCharsets.UTF_8);
            LOGGER.info("[EnchantmentPlus] created default config at {} ({} enchantments)",
                    CONFIG_PATH.toAbsolutePath(), def.enchantments.size());
        } catch (IOException e) {
            LOGGER.error("[EnchantmentPlus] failed to read/write config, using defaults", e);
        }
        return def;
    }

    private static boolean sanitize(EnchantmentPlusConfig cfg) {
        boolean changed = false;
        if (cfg.displayMode == null || (!cfg.displayMode.equalsIgnoreCase("ARABIC") && !cfg.displayMode.equalsIgnoreCase("ROMAN"))) {
            cfg.displayMode = "ARABIC";
        }
        if (cfg.tableMaxLevel <= 0) {
            cfg.tableMaxLevel = 10;
        }
        if (cfg.lootMaxLevel <= 0) {
            cfg.lootMaxLevel = 10;
        }
        if (cfg.creativeAllLevelsCap <= 0) {
            cfg.creativeAllLevelsCap = 10;
        }
        if (cfg.anvilCombineCost <= 0) {
            cfg.anvilCombineCost = 1;
        }
        if (cfg.enchantments == null) {
            cfg.enchantments = new LinkedHashMap<>();
        }
        for (Map.Entry<String, Integer> entry : cfg.enchantments.entrySet()) {
            int cap = hardCapOf(entry.getKey());
            int clamped = Math.max(1, Math.min(entry.getValue() == null ? 1 : entry.getValue(), cap));
            if (!Integer.valueOf(clamped).equals(entry.getValue())) {
                entry.setValue(clamped);
                changed = true;
            }
        }
        return changed;
    }

    /** Applies a JSON string (from the in-game editor). Returns an error message or null. */
    public static synchronized String applyJson(String json) {
        try {
            EnchantmentPlusConfig parsed = GSON.fromJson(json, EnchantmentPlusConfig.class);
            if (parsed == null) {
                return "JSON is empty / invalid";
            }
            sanitize(parsed);
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(parsed), StandardCharsets.UTF_8);
            instance = parsed;
            arabic = "ARABIC".equalsIgnoreCase(parsed.displayMode);
            LOGGER.info("[EnchantmentPlus] config updated from GUI ({} entries)", parsed.enchantments.size());
            return null;
        } catch (Exception e) {
            return e.getClass().getSimpleName() + ": " + e.getMessage();
        }
    }

    public static String currentJson() {
        return GSON.toJson(get());
    }

    public static String defaultsJson() {
        return GSON.toJson(defaults());
    }

    public static java.util.List<String> enchantmentIds() {
        java.util.List<String> ids = new java.util.ArrayList<>(VANILLA_IDS.length);
        for (String id : VANILLA_IDS) {
            ids.add("minecraft:" + id);
        }
        return ids;
    }

    public static int hardCapOf(String fullId) {
        return HARD_CAPS.getOrDefault(fullId, ABSOLUTE_MAX);
    }

    /** Translation key explaining why an enchantment has a cap below 500, or null. */
    public static String capReasonKey(String fullId) {
        return CAP_REASONS.get(fullId);
    }

    public static int defaultOf(String fullId) {
        return DEFAULT_OVERRIDES.getOrDefault(fullId, Math.min(10, hardCapOf(fullId)));
    }

    /** Vanilla translation key for an enchantment id, or null for modded ids. */
    public static String translationKey(String fullId) {
        if (fullId.startsWith("minecraft:")) {
            return "enchantment.minecraft." + fullId.substring("minecraft:".length());
        }
        return null;
    }

    public static EnchantmentPlusConfig copyOfCurrent() {
        EnchantmentPlusConfig copy = GSON.fromJson(currentJson(), EnchantmentPlusConfig.class);
        if (copy == null) {
            copy = defaults();
        }
        sanitize(copy);
        return copy;
    }

    /** Persists a config edited by the GUI and makes it live immediately. */
    public static synchronized void saveFromGui(EnchantmentPlusConfig cfg) {
        try {
            sanitize(cfg);
            cfg.configVersion = 2;
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(cfg), StandardCharsets.UTF_8);
            instance = cfg;
            arabic = "ARABIC".equalsIgnoreCase(cfg.displayMode);
            LOGGER.info("[EnchantmentPlus] config saved from GUI ({} entries)", cfg.enchantments.size());
        } catch (IOException e) {
            LOGGER.error("[EnchantmentPlus] failed to save config from GUI", e);
        }
    }

    public static int maxLevel(Enchantment enchantment) {
        int vanilla = enchantment.definition().maxLevel();
        String id = idOf(enchantment);
        if (id == null) {
            return vanilla;
        }
        EnchantmentPlusConfig cfg = get();
        Integer configured = cfg.enchantments.get(id);
        if (configured == null) {
            if (cfg.unknownEnchantmentMaxLevel > 0) {
                return Math.max(1, Math.min(cfg.unknownEnchantmentMaxLevel, ABSOLUTE_MAX));
            }
            return vanilla;
        }
        int hard = HARD_CAPS.getOrDefault(id, ABSOLUTE_MAX);
        return Math.max(1, Math.min(Math.min(configured, hard), ABSOLUTE_MAX));
    }

    public static int tableMax() {
        return Math.max(1, Math.min(get().tableMaxLevel, ABSOLUTE_MAX));
    }

    public static int lootMax() {
        return Math.max(1, Math.min(get().lootMaxLevel, ABSOLUTE_MAX));
    }

    public static int anvilCost() {
        return Math.max(1, get().anvilCombineCost);
    }

    public static boolean anvilCombine() {
        return get().anvilCombine;
    }

    public static int creativeCap() {
        return Math.max(1, Math.min(get().creativeAllLevelsCap, ABSOLUTE_MAX));
    }

    public static String idOf(Enchantment enchantment) {
        try {
            Component description = enchantment.description();
            if (description.getContents() instanceof TranslatableContents tc) {
                String key = tc.getKey();
                if (key.startsWith("enchantment.")) {
                    String rest = key.substring("enchantment.".length());
                    int dot = rest.indexOf('.');
                    if (dot > 0) {
                        return rest.substring(0, dot) + ":" + rest.substring(dot + 1);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static Component fullname(Holder<Enchantment> enchantment, int level) {
        Enchantment value = enchantment.value();
        MutableComponent result = value.description().copy();
        ChatFormatting color = enchantment.is(EnchantmentTags.CURSE) ? ChatFormatting.RED : ChatFormatting.GRAY;
        MutableComponent styled = ComponentUtils.mergeStyles(result, Style.EMPTY.withColor(color));
        if (level != 1 || value.getMaxLevel() != 1) {
            styled.append(CommonComponents.SPACE).append(Component.literal(formatLevel(level)));
        }
        return styled;
    }

    public static String formatLevel(int level) {
        get();
        return arabic ? Integer.toString(level) : toRoman(level);
    }

    private static final int[] ROMAN_VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN_SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    public static String toRoman(int value) {
        if (value <= 0 || value > 3999) {
            return Integer.toString(value);
        }
        StringBuilder sb = new StringBuilder();
        int remaining = value;
        for (int i = 0; i < ROMAN_VALUES.length; i++) {
            while (remaining >= ROMAN_VALUES[i]) {
                remaining -= ROMAN_VALUES[i];
                sb.append(ROMAN_SYMBOLS[i]);
            }
        }
        return sb.toString();
    }
}
