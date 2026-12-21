/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ClientModInitializer
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
 *  net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents
 *  net.minecraft.class_1297
 *  net.minecraft.class_1299
 *  net.minecraft.class_1538
 *  net.minecraft.class_1657
 *  net.minecraft.class_1921
 *  net.minecraft.class_1937
 *  net.minecraft.class_243
 *  net.minecraft.class_2960
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_3414
 *  net.minecraft.class_3417
 *  net.minecraft.class_3419
 *  net.minecraft.class_3675$class_307
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  net.minecraft.class_4588
 *  net.minecraft.class_4597
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4608
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 */
package dev.imsbdev.killmark;

import dev.imsbdev.killmark.KillMarkConfig;
import dev.imsbdev.killmark.KillMarkConfigScreen;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1538;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_638;
import net.minecraft.class_742;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class KillMarkClient
implements ClientModInitializer {
    public static final String AUTHOR = "IMsbDEV | t.me/IMsbDEV";
    private static final class_2960 CIRCLE_TEXTURE = class_2960.method_60655((String)"killmark", (String)"textures/killmark/yuanquan.png");
    private static final class_2960 ARROW_TEXTURE = class_2960.method_60655((String)"killmark", (String)"textures/killmark/jiantou.png");
    private static final long FLASH_INTERVAL_MS = 200L;
    private static final float BASE_SCALE = 0.0245f;
    private static final float HALF_SIZE = 32.0f;
    private static final float ARROW_SIZE = 64.0f;
    private static final List<DeathEffect> EFFECTS = new ArrayList<DeathEffect>();
    private static final Set<UUID> DEAD_PLAYERS = new HashSet<UUID>();
    private static class_638 lastWorld;
    private static class_304 openSettingsKey;
    private static int nextLightningId;

    public void onInitializeClient() {
        KillMarkConfig.load();
        openSettingsKey = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.killmark.open", class_3675.class_307.field_1668, 75, "key.categories.misc"));
        ClientTickEvents.END_CLIENT_TICK.register(KillMarkClient::onEndTick);
        WorldRenderEvents.LAST.register(KillMarkClient::render);
    }

    private static void onEndTick(class_310 client) {
        while (openSettingsKey.method_1436()) {
            if (client.field_1755 != null) continue;
            client.method_1507((class_437)new KillMarkConfigScreen(null));
        }
        class_638 world = client.field_1687;
        if (world != lastWorld) {
            lastWorld = world;
            DEAD_PLAYERS.clear();
            EFFECTS.clear();
        }
        if (world == null) {
            return;
        }
        List players = world.method_18456();
        HashSet<UUID> online = new HashSet<UUID>();
        for (class_742 player : players) {
            UUID uuid = player.method_5667();
            online.add(uuid);
            if (player.method_29504()) {
                if (!DEAD_PLAYERS.add(uuid)) continue;
                double x = player.method_23317();
                double y = player.method_23318();
                double z = player.method_23321();
                EFFECTS.add(new DeathEffect(x, y + 1.0, z, world.method_27983().method_29177(), System.currentTimeMillis()));
                KillMarkClient.playDeathEffects(world, player, x, y, z);
                continue;
            }
            DEAD_PLAYERS.remove(uuid);
        }
        DEAD_PLAYERS.retainAll(online);
        long now = System.currentTimeMillis();
        long durationMs = Math.round(KillMarkConfig.durationSeconds * 1000.0);
        EFFECTS.removeIf(effect -> now - effect.startMs() >= durationMs);
    }

    private static void playDeathEffects(class_638 world, class_742 player, double x, double y, double z) {
        double volumePercent;
        if (KillMarkConfig.lightning) {
            class_1538 lightning = new class_1538(class_1299.field_6112, (class_1937)world);
            lightning.method_5838(KillMarkClient.allocateClientEntityId(world));
            lightning.method_24203(x, y, z);
            world.method_53875((class_1297)lightning);
        }
        if ((volumePercent = Math.max(0.0, Math.min(1.0, KillMarkConfig.soundVolume))) <= 0.0) {
            return;
        }
        if (KillMarkConfig.levelUpSound) {
            world.method_43128((class_1657)player, x, y, z, class_3417.field_14709, class_3419.field_15248, (float)(100.0 * volumePercent), 1.0f);
        }
        if (KillMarkConfig.tridentSound) {
            world.method_43128((class_1657)player, x, y, z, (class_3414)class_3417.field_14896.comp_349(), class_3419.field_15250, (float)(999.0 * volumePercent), 1.0f);
        }
    }

    private static int allocateClientEntityId(class_638 world) {
        while (nextLightningId == 0 || world.method_8469(nextLightningId) != null) {
            nextLightningId = nextLightningId == Integer.MIN_VALUE ? -1 : nextLightningId - 1;
        }
        int id = nextLightningId;
        nextLightningId = nextLightningId == Integer.MIN_VALUE ? -1 : nextLightningId - 1;
        return id;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void render(WorldRenderContext context) {
        class_638 world = context.world();
        if (world == null || EFFECTS.isEmpty()) {
            return;
        }
        class_4597 class_45972 = context.consumers();
        if (!(class_45972 instanceof class_4597.class_4598)) {
            return;
        }
        class_4597.class_4598 immediate = (class_4597.class_4598)class_45972;
        long now = System.currentTimeMillis();
        long durationMs = Math.round(KillMarkConfig.durationSeconds * 1000.0);
        EFFECTS.removeIf(effect -> now - effect.startMs() >= durationMs);
        if (EFFECTS.isEmpty()) {
            return;
        }
        if (KillMarkConfig.flash && (now / 200L & 1L) != 0L) {
            return;
        }
        class_2960 dimension = world.method_27983().method_29177();
        boolean anyVisible = false;
        for (DeathEffect effect2 : EFFECTS) {
            if (!effect2.dimension().equals((Object)dimension)) continue;
            anyVisible = true;
            break;
        }
        if (!anyVisible) {
            return;
        }
        double saturation = Math.max(0.0, Math.min(1.0, KillMarkConfig.saturation));
        double opacity = Math.max(0.0, Math.min(1.0, KillMarkConfig.opacity));
        if (opacity <= 0.0) {
            return;
        }
        float tintRed = 1.0f;
        float tintGreen = (float)(1.0 - saturation);
        float tintBlue = (float)(1.0 - saturation);
        float alpha = (float)opacity;
        float scale = (float)((double)0.0245f * Math.max(0.1, Math.min(3.0, KillMarkConfig.scale)));
        boolean drawArrow = KillMarkConfig.arrow;
        class_4587 matrices = context.matrixStack();
        class_243 cameraPos = context.camera().method_19326();
        Quaternionf cameraRotation = context.camera().method_23767();
        class_1921 circleLayer = class_1921.method_42600((class_2960)CIRCLE_TEXTURE);
        class_1921 arrowLayer = class_1921.method_42600((class_2960)ARROW_TEXTURE);
        class_4588 circleBuffer = immediate.getBuffer(circleLayer);
        class_4588 arrowBuffer = drawArrow ? immediate.getBuffer(arrowLayer) : null;
        boolean drewCircle = false;
        boolean drewArrow = false;
        matrices.method_22903();
        try {
            matrices.method_22904(-cameraPos.field_1352, -cameraPos.field_1351, -cameraPos.field_1350);
            for (DeathEffect effect3 : EFFECTS) {
                if (!effect3.dimension().equals((Object)dimension)) continue;
                matrices.method_22903();
                try {
                    matrices.method_22904(effect3.x(), effect3.y(), effect3.z());
                    matrices.method_22907(cameraRotation);
                    matrices.method_22905(scale, scale, scale);
                    Matrix4f matrix = matrices.method_23760().method_23761();
                    KillMarkClient.drawQuad(circleBuffer, matrix, -32.0f, -32.0f, 64.0f, 64.0f, tintRed, tintGreen, tintBlue, alpha);
                    drewCircle = true;
                    if (!drawArrow) continue;
                    KillMarkClient.drawQuad(arrowBuffer, matrix, -5.0f, -5.0f, 64.0f, 64.0f, tintRed, tintGreen, tintBlue, alpha);
                    drewArrow = true;
                }
                finally {
                    matrices.method_22909();
                }
            }
        }
        finally {
            matrices.method_22909();
        }
        if (drewCircle) {
            immediate.method_22994(circleLayer);
        }
        if (drewArrow) {
            immediate.method_22994(arrowLayer);
        }
    }

    private static void drawQuad(class_4588 buffer, Matrix4f matrix, float x, float y, float width, float height, float red, float green, float blue, float alpha) {
        KillMarkClient.vertex(buffer, matrix, x, y + height, 0.0f, 0.0f, red, green, blue, alpha);
        KillMarkClient.vertex(buffer, matrix, x + width, y + height, 1.0f, 0.0f, red, green, blue, alpha);
        KillMarkClient.vertex(buffer, matrix, x + width, y, 1.0f, 1.0f, red, green, blue, alpha);
        KillMarkClient.vertex(buffer, matrix, x, y, 0.0f, 1.0f, red, green, blue, alpha);
    }

    private static void vertex(class_4588 buffer, Matrix4f matrix, float x, float y, float u, float v, float red, float green, float blue, float alpha) {
        buffer.method_22918(matrix, x, y, 0.0f).method_22915(red, green, blue, alpha).method_22913(u, v).method_22922(class_4608.field_21444).method_60803(0xF000F0).method_22914(0.0f, 0.0f, 1.0f);
    }

    static {
        nextLightningId = -1;
    }

    private record DeathEffect(double x, double y, double z, class_2960 dimension, long startMs) {
    }
}

