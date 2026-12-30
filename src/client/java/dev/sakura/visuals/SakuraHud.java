
package dev.sakura.visuals;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.resources.Identifier;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

public class SakuraHud {

    public static void register() {
        HudElementRegistry.attachElementBefore(
            VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath("sakura_visuals", "hud"),
            SakuraHud::render
        );
    }

    private static void render(
        GuiGraphics g,
        net.minecraft.client.DeltaTracker tickCounter
    ) {
        Minecraft client = Minecraft.getInstance();

        if (!SakuraHudConfig.enabled || client.player == null) {
            return;
        }

        int width = client.getWindow().getGuiScaledWidth();

        int panelW = 300;
        int panelH = 26;

        float scale = 0.75f;

        int x = (int) ((width - panelW * scale) / 2);
        int y = 6;

        g.pose().pushMatrix();
        g.pose().translate(x, y);
        g.pose().scale(scale, scale);

        rounded(g, 0, 0, panelW, panelH, 7, 0xE6101015);

        // Логотип сакуры
        int flowerX = 11;
        int flowerY = 11;

        g.fill(flowerX + 4, flowerY - 5,
            flowerX + 8, flowerY + 1, 0xFFFF80B9);

        g.fill(flowerX - 1, flowerY - 1,
            flowerX + 5, flowerY + 3, 0xFFFF80B9);

        g.fill(flowerX + 7, flowerY - 1,
            flowerX + 13, flowerY + 3, 0xFFFF80B9);

        g.fill(flowerX + 3, flowerY + 2,
            flowerX + 9, flowerY + 7, 0xFFFF80B9);

        g.fill(flowerX + 4, flowerY,
            flowerX + 8, flowerY + 3, 0xFFFFD6E8);

        g.drawString(
            client.font,
            "SAKURA",
            28, 9,
            0xFFFFB5D8
        );

        // Разделители
        g.fill(100, 6, 101, 20, 0xFF493044);
        g.fill(170, 6, 171, 20, 0xFF493044);
        g.fill(235, 6, 236, 20, 0xFF493044);

        // FPS
        g.drawString(
            client.font,
            "FPS " + client.getFps(),
            108, 9,
            0xFFFFFFFF
        );

        // Ping
        String ping = "--";

        if (client.getConnection() != null) {
            PlayerInfo info = client.getConnection()
                .getPlayerInfo(client.player.getUUID());

            if (info != null) {
                ping = String.valueOf(info.getLatency());
            }
        }

        g.drawString(
            client.font,
            "PING " + ping,
            178, 9,
            0xFFFFFFFF
        );

        // Часы
        String time = LocalTime.now().format(
            DateTimeFormatter.ofPattern("HH:mm")
        );

        g.drawString(
            client.font,
            time,
            243, 9,
            0xFFFFB5D8
        );

        g.pose().popMatrix();
    }

    private static void rounded(
        GuiGraphics g,
        int x, int y,
        int w, int h,
        int r, int color
    ) {
        for (int i = 0; i < r; i++) {
            int inset = (int) Math.ceil(
                r - Math.sqrt(r * r - (r - i) * (r - i))
            );

            g.fill(x + inset, y + i,
                x + w - inset, y + i + 1, color);

            g.fill(x + inset, y + h - i - 1,
                x + w - inset, y + h - i, color);
        }

        g.fill(x, y + r, x + w, y + h - r, color);
    }

    private SakuraHud() {}
}

