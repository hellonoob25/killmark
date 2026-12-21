/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 */
package dev.imsbdev.killmark;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class KillMarkConfig {
    public static final double DEFAULT_DURATION = 3.0;
    public static final double DEFAULT_SCALE = 1.0;
    public static final double DEFAULT_SATURATION = 1.0;
    public static final double DEFAULT_OPACITY = 1.0;
    public static final boolean DEFAULT_FLASH = true;
    public static final boolean DEFAULT_ARROW = true;
    public static final double DEFAULT_SOUND_VOLUME = 1.0;
    public static final boolean DEFAULT_LEVEL_UP_SOUND = true;
    public static final boolean DEFAULT_TRIDENT_SOUND = false;
    public static final boolean DEFAULT_LIGHTNING = false;
    public static double durationSeconds = 3.0;
    public static double scale = 1.0;
    public static double saturation = 1.0;
    public static double opacity = 1.0;
    public static boolean flash = true;
    public static boolean arrow = true;
    public static double soundVolume = 1.0;
    public static boolean levelUpSound = true;
    public static boolean tridentSound = false;
    public static boolean lightning = false;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("killmark.properties");

    private KillMarkConfig() {
    }

    public static void load() {
        KillMarkConfig.applyDefaults();
        if (!Files.isRegularFile(FILE, new LinkOption[0])) {
            return;
        }
        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(FILE, StandardCharsets.UTF_8);){
            properties.load(reader);
        }
        catch (Exception e) {
            System.err.println("[KillMark] Failed to read " + String.valueOf(FILE) + ": " + e.getMessage());
            return;
        }
        durationSeconds = KillMarkConfig.readDouble(properties, "durationSeconds", 3.0, 1.0, 10.0);
        scale = KillMarkConfig.readDouble(properties, "scale", 1.0, 0.1, 3.0);
        saturation = KillMarkConfig.readDouble(properties, "saturation", 1.0, 0.0, 1.0);
        opacity = KillMarkConfig.readDouble(properties, "opacity", 1.0, 0.1, 1.0);
        flash = KillMarkConfig.readBoolean(properties, "flash", true);
        arrow = KillMarkConfig.readBoolean(properties, "arrow", true);
        soundVolume = KillMarkConfig.readDouble(properties, "soundVolume", 1.0, 0.0, 1.0);
        levelUpSound = KillMarkConfig.readBoolean(properties, "levelUpSound", true);
        tridentSound = KillMarkConfig.readBoolean(properties, "tridentSound", false);
        lightning = KillMarkConfig.readBoolean(properties, "lightning", false);
    }

    public static void save() {
        String text = "# KillMark client settings\n# Author: IMsbDEV | t.me/IMsbDEV\ndurationSeconds=" + KillMarkConfig.number(durationSeconds) + "\nscale=" + KillMarkConfig.number(scale) + "\nsaturation=" + KillMarkConfig.number(saturation) + "\nopacity=" + KillMarkConfig.number(opacity) + "\nflash=" + flash + "\narrow=" + arrow + "\nsoundVolume=" + KillMarkConfig.number(soundVolume) + "\nlevelUpSound=" + levelUpSound + "\ntridentSound=" + tridentSound + "\nlightning=" + lightning + "\n";
        try {
            Files.createDirectories(FILE.getParent(), new FileAttribute[0]);
            Files.writeString(FILE, (CharSequence)text, StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException e) {
            System.err.println("[KillMark] Failed to save " + String.valueOf(FILE) + ": " + e.getMessage());
        }
    }

    public static void resetToDefaults() {
        KillMarkConfig.applyDefaults();
    }

    private static void applyDefaults() {
        durationSeconds = 3.0;
        scale = 1.0;
        saturation = 1.0;
        opacity = 1.0;
        flash = true;
        arrow = true;
        soundVolume = 1.0;
        levelUpSound = true;
        tridentSound = false;
        lightning = false;
    }

    private static double readDouble(Properties properties, String key, double fallback, double min, double max) {
        try {
            return KillMarkConfig.clamp(Double.parseDouble(properties.getProperty(key, Double.toString(fallback)).trim()), min, max);
        }
        catch (NumberFormatException e) {
            return KillMarkConfig.clamp(fallback, min, max);
        }
    }

    private static boolean readBoolean(Properties properties, String key, boolean fallback) {
        String value = properties.getProperty(key);
        if (value == null) {
            return fallback;
        }
        return value.trim().equalsIgnoreCase("true");
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private static String number(double value) {
        String text = String.format(Locale.ROOT, "%.4f", value);
        return (text = text.replaceAll("0+$", "").replaceAll("\\.$", "")).isEmpty() || "-0".equals(text) ? "0" : text;
    }
}

