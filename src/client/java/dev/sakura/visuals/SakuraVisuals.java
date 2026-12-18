package dev.sakura.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

public final class SakuraVisuals implements ClientModInitializer {
    public static final String MOD_ID = "sakura_visuals";

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementBefore(
            VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath(MOD_ID, "sakura_crosshair"),
            SakuraVisuals::renderCrosshair
        );
    }

    private static void renderCrosshair(GuiGraphics graphics, DeltaTracker tickCounter) {
        int centerX = graphics.guiWidth() / 2;
        int centerY = graphics.guiHeight() / 2;

        // Sakura pink crosshair: four short arms with a small center gap.
        int color = 0xFFFF69B4;
        int arm = 5;
        int gap = 3;
        int thickness = 2;

        graphics.fill(centerX - thickness / 2, centerY - gap - arm,
                      centerX + (thickness + 1) / 2, centerY - gap, color);
        graphics.fill(centerX - thickness / 2, centerY + gap,
                      centerX + (thickness + 1) / 2, centerY + gap + arm, color);
        graphics.fill(centerX - gap - arm, centerY - thickness / 2,
                      centerX - gap, centerY + (thickness + 1) / 2, color);
        graphics.fill(centerX + gap, centerY - thickness / 2,
                      centerX + gap + arm, centerY + (thickness + 1) / 2, color);
    }
}
