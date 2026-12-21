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
            Identifier.fromNamespaceAndPath(
                "sakura_visuals", "hud"
            ),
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

        int panelW = 330;
        int panelH = 30;

        int x = (width - panelW) / 2;
        int y = 8;

        // Основная панель
        rounded(g, x, y, panelW, panelH, 8, 0xE6101015);

        // Логотип сакуры
        int flowerX = x + 13;
        int flowerY = y + 13;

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
            x + 32,
            y + 11,
            0xFFFFB5D8
        );

        // Разделители
        g.fill(x + 112, y + 7,
            x + 113, y + 23, 0xFF493044);

        g.fill(x + 190, y + 7,
            x + 191, y + 23, 0xFF493044);

        g.fill(x + 260, y + 7,
            x + 261, y + 23, 0xFF493044);

        // FPS
        g.drawString(
            client.font,
            "FPS " + client.getFps(),
            x + 122,
            y + 11,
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
            x + 200,
            y + 11,
            0xFFFFFFFF
        );

        // Часы
        String time = LocalTime.now().format(
            DateTimeFormatter.ofPattern("HH:mm")
        );

        int clockX = x + 270;

        g.drawString(
            client.font,
            time,
            clockX,
            y + 11,
            0xFFFFB5D8
        );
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

            g.fill(
                x + inset, y + i,
                x + w - inset, y + i + 1,
                color
            );

            g.fill(
                x + inset, y + h - i - 1,
                x + w - inset, y + h - i,
                color
            );
        }

        g.fill(x, y + r, x + w, y + h - r, color);
    }

    private SakuraHud() {}
}
