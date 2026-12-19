package dev.sakura.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SakuraCrosshair {

    public static void register() {
        HudElementRegistry.replaceElement(
            VanillaHudElements.CROSSHAIR,
            vanillaCrosshair -> (graphics, tickCounter) -> {

                if (!SakuraConfig.crosshairEnabled) {
                    vanillaCrosshair.render(graphics, tickCounter);
                    return;
                }

                render(graphics);
            }
        );
    }

    private static void render(GuiGraphics graphics) {
        if ("OFF".equals(SakuraConfig.crosshairMode)) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();

        int centerX = mc.getWindow().getGuiScaledWidth() / 2;
        int centerY = mc.getWindow().getGuiScaledHeight() / 2;

        int size = Math.max(1,
            Math.min(30, SakuraConfig.crosshairSize));

        int thickness = Math.max(1,
            Math.min(10, SakuraConfig.crosshairThickness));

        int color = SakuraConfig.crosshairColor;

        if ("DOT".equals(SakuraConfig.crosshairMode)) {
            graphics.fill(
                centerX - size / 2,
                centerY - size / 2,
                centerX + (size + 1) / 2,
                centerY + (size + 1) / 2,
                color
            );
            return;
        }

        // Horizontal line
        graphics.fill(
            centerX - size,
            centerY - thickness / 2,
            centerX + size + 1,
            centerY + (thickness + 1) / 2,
            color
        );

        // Vertical line
        graphics.fill(
            centerX - thickness / 2,
            centerY - size,
            centerX + (thickness + 1) / 2,
            centerY + size + 1,
            color
        );
    }
}
