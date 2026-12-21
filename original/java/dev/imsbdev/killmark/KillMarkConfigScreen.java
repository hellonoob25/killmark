/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_357
 *  net.minecraft.class_364
 *  net.minecraft.class_4185
 *  net.minecraft.class_437
 */
package dev.imsbdev.killmark;

import dev.imsbdev.killmark.KillMarkConfig;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_357;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class KillMarkConfigScreen
extends class_437 {
    private static final int ROW_HEIGHT = 20;
    private static final int ROW_STEP = 25;
    private static final int COL_GAP = 10;
    private final class_437 parent;

    public KillMarkConfigScreen(class_437 parent) {
        super((class_2561)class_2561.method_43470((String)"KillMark Settings"));
        this.parent = parent;
    }

    protected void method_25426() {
        int colWidth = Math.min(160, (this.field_22789 - 30 - 10) / 2);
        colWidth = Math.max(90, colWidth);
        int totalWidth = colWidth * 2 + 10;
        int left = (this.field_22789 - totalWidth) / 2;
        int right = left + colWidth + 10;
        int top = Math.max(30, (this.field_22790 - 145) / 2);
        this.method_37063((class_364)new SettingSlider(left, top, colWidth, 20, "Duration \u6301\u7e8c\u6642\u9593", 1.0, 10.0, 0.1, KillMarkConfig.durationSeconds, value -> String.format(Locale.ROOT, "%.1fs", value), value -> {
            KillMarkConfig.durationSeconds = value;
        }));
        this.method_37063((class_364)new SettingSlider(left, top + 25, colWidth, 20, "Scale \u5927\u5c0f", 0.1, 3.0, 0.1, KillMarkConfig.scale, value -> String.format(Locale.ROOT, "%.1fx", value), value -> {
            KillMarkConfig.scale = value;
        }));
        this.method_37063((class_364)new SettingSlider(left, top + 50, colWidth, 20, "Saturation \u98fd\u548c\u5ea6", 0.0, 1.0, 0.05, KillMarkConfig.saturation, value -> Math.round(value * 100.0) + "%", value -> {
            KillMarkConfig.saturation = value;
        }));
        this.method_37063((class_364)new SettingSlider(left, top + 75, colWidth, 20, "Opacity \u4e0d\u900f\u660e\u5ea6", 0.1, 1.0, 0.05, KillMarkConfig.opacity, value -> Math.round(value * 100.0) + "%", value -> {
            KillMarkConfig.opacity = value;
        }));
        this.method_37063((class_364)this.toggle(left, top + 100, colWidth, "Flash \u9583\u720d", () -> KillMarkConfig.flash, value -> {
            KillMarkConfig.flash = value;
        }));
        this.method_37063((class_364)this.toggle(left, top + 125, colWidth, "Arrow \u7bad\u982d", () -> KillMarkConfig.arrow, value -> {
            KillMarkConfig.arrow = value;
        }));
        this.method_37063((class_364)new SettingSlider(right, top, colWidth, 20, "Sound Volume \u97f3\u91cf", 0.0, 1.0, 0.05, KillMarkConfig.soundVolume, value -> Math.round(value * 100.0) + "%", value -> {
            KillMarkConfig.soundVolume = value;
        }));
        this.method_37063((class_364)this.toggle(right, top + 25, colWidth, "LevelUp \u5347\u7d1a\u97f3\u6548", () -> KillMarkConfig.levelUpSound, value -> {
            KillMarkConfig.levelUpSound = value;
        }));
        this.method_37063((class_364)this.toggle(right, top + 50, colWidth, "Trident \u4e09\u53c9\u621f\u97f3\u6548", () -> KillMarkConfig.tridentSound, value -> {
            KillMarkConfig.tridentSound = value;
        }));
        this.method_37063((class_364)this.toggle(right, top + 75, colWidth, "Lightning \u9583\u96fb", () -> KillMarkConfig.lightning, value -> {
            KillMarkConfig.lightning = value;
        }));
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470((String)"Reset Defaults \u91cd\u8a2d"), button -> {
            KillMarkConfig.resetToDefaults();
            KillMarkConfig.save();
            this.field_22787.method_1507((class_437)new KillMarkConfigScreen(this.parent));
        }).method_46434(right, top + 100, colWidth, 20).method_46431());
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470((String)"Done \u5b8c\u6210"), button -> this.method_25419()).method_46434(right, top + 125, colWidth, 20).method_46431());
    }

    private class_4185 toggle(int x, int y, int width, String label, BooleanSupplier getter, Consumer<Boolean> setter) {
        return class_4185.method_46430((class_2561)KillMarkConfigScreen.toggleText(label, getter.getAsBoolean()), button -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            KillMarkConfig.save();
            button.method_25355(KillMarkConfigScreen.toggleText(label, next));
        }).method_46434(x, y, width, 20).method_46431();
    }

    private static class_2561 toggleText(String label, boolean enabled) {
        return class_2561.method_43470((String)(label + ": ")).method_10852((class_2561)class_2561.method_43470((String)(enabled ? "ON" : "OFF")).method_27692(enabled ? class_124.field_1060 : class_124.field_1061));
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        super.method_25394(context, mouseX, mouseY, delta);
        context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 16, 0xFFFFFF);
        context.method_27534(this.field_22793, (class_2561)class_2561.method_43470((String)"IMsbDEV | t.me/IMsbDEV"), this.field_22789 / 2, this.field_22790 - 12, 0xAAAAAA);
    }

    public boolean method_25421() {
        return false;
    }

    public void method_25419() {
        KillMarkConfig.save();
        if (this.field_22787 != null) {
            this.field_22787.method_1507(this.parent);
        }
    }

    private static final class SettingSlider
    extends class_357 {
        private final String label;
        private final double min;
        private final double max;
        private final double step;
        private final DoubleFunction<String> formatter;
        private final DoubleConsumer setter;
        private double actualValue;

        private SettingSlider(int x, int y, int width, int height, String label, double min, double max, double step, double initial, DoubleFunction<String> formatter, DoubleConsumer setter) {
            super(x, y, width, height, (class_2561)class_2561.method_43470((String)label), SettingSlider.normalize(initial, min, max));
            this.label = label;
            this.min = min;
            this.max = max;
            this.step = step;
            this.formatter = formatter;
            this.setter = setter;
            this.actualValue = SettingSlider.snap(initial, min, max, step);
            this.method_25346();
        }

        protected void method_25346() {
            this.method_25355((class_2561)class_2561.method_43470((String)(this.label + ": " + this.formatter.apply(this.actualValue))));
        }

        protected void method_25344() {
            double raw = this.min + this.field_22753 * (this.max - this.min);
            this.actualValue = SettingSlider.snap(raw, this.min, this.max, this.step);
            this.setter.accept(this.actualValue);
            KillMarkConfig.save();
            this.method_25346();
        }

        private static double normalize(double value, double min, double max) {
            if (max <= min) {
                return 0.0;
            }
            return Math.max(0.0, Math.min(1.0, (value - min) / (max - min)));
        }

        private static double snap(double value, double min, double max, double step) {
            double clamped = Math.max(min, Math.min(max, value));
            if (step <= 0.0) {
                return clamped;
            }
            double snapped = (double)Math.round(clamped / step) * step;
            return Math.max(min, Math.min(max, snapped));
        }
    }
}

