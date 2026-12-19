package dev.sakura.visuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SakuraMenuScreen extends Screen {

    private String selected = "Главная";
    private long openedAt;
    private long tabChangedAt;

    private static final String[] TABS = {
        "Главная", "Прицел", "Небо",
        "Рука", "Предметы", "Хотбар"
    };

    public SakuraMenuScreen() {
        super(Component.literal("SAKURA VISUALS"));
    }

    @Override
    protected void init() {
        openedAt = System.currentTimeMillis();
        tabChangedAt = openedAt;
    }

    private float smooth(float value) {
        value = Math.max(0, Math.min(1, value));
        return value * value * (3 - 2 * value);
    }

    private void rounded(
        GuiGraphics g, int x, int y,
        int w, int h, int r, int color
    ) {
        for (int i = 0; i < r; i++) {
            int inset = (int) Math.ceil(
                r - Math.sqrt(r * r - (r - i) * (r - i))
            );

            g.fill(
                x + inset, y + i,
                x + w - inset, y + i + 1, color
            );

            g.fill(
                x + inset, y + h - i - 1,
                x + w - inset, y + h - i, color
            );
        }

        g.fill(x, y + r, x + w, y + h - r, color);
    }

    @Override
    public void render(
        GuiGraphics g,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        float open = smooth(
            (System.currentTimeMillis() - openedAt) / 300f
        );

        int panelW = 360;
        int panelH = 250;

        int left = (width - panelW) / 2;
        int top = (height - panelH) / 2;

        g.fill(0, 0, width, height,
            ((int)(150 * open) << 24));

        g.pose().pushPose();
g.pose().translate(width / 2.0, height / 2.0, 0);
float scale = 0.88f + 0.12f * open;
g.pose().scale(scale, scale, 1.0f);
g.pose().translate(-width / 2.0, -height / 2.0, 0);

        rounded(g, left - 2, top - 2,
            panelW + 4, panelH + 4, 17,
            0xFFFF69B4);

        rounded(g, left, top,
            panelW, panelH, 16,
            0xFF17131D);

        rounded(g, left + 8, top + 8,
            panelW - 16, 36, 11,
            0xFF30202F);

        g.drawCenteredString(
            font, "SAKURA VISUALS",
            width / 2, top + 21,
            0xFFFF80B9
        );

        int tabX = left + 14;
        int tabY = top + 56;

        for (int i = 0; i < TABS.length; i++) {
            int y = tabY + i * 29;

            boolean hovered =
                mouseX >= tabX && mouseX <= tabX + 112
                && mouseY >= y && mouseY <= y + 24;

            boolean active = selected.equals(TABS[i]);

            int color = active
                ? 0xFF8F356B
                : hovered
                    ? 0xFF493044
                    : 0xFF29232F;

            rounded(g, tabX, y, 112, 24, 8, color);

            if (active) {
                rounded(g, tabX, y + 4, 3, 16, 2,
                    0xFFFF80B9);
            }

            g.drawString(
                font, TABS[i],
                tabX + 12, y + 8,
                active || hovered
                    ? 0xFFFFB5D8
                    : 0xFFD8CCD8
            );
        }

        g.drawString(
            font, selected,
            left + 148, top + 70,
            0xFFFF80B9
        );

        float fade = smooth(
            (System.currentTimeMillis() - tabChangedAt) / 220f
        );

        int textColor = ((int)(255 * fade) << 24) | 0xFFFFFF;

        g.drawString(
            font,
            selected.equals("Главная")
                ? "Добро пожаловать!"
                : "Раздел: " + selected,
            left + 148, top + 100,
            textColor
        );

        int closeX = left + panelW - 104;
        int closeY = top + panelH - 37;

        boolean closeHover =
            mouseX >= closeX && mouseX <= closeX + 88
            && mouseY >= closeY && mouseY <= closeY + 25;

        rounded(g, closeX, closeY, 88, 25, 9,closeHover ? 0xFFB83C83 : 0xFF493044);

        g.drawCenteredString(
            font, "ЗАКРЫТЬ",
            closeX + 44, closeY + 9,
            0xFFFFFFFF
        );
    g.pose().popPose();
    }

    @Override
public boolean mouseClicked(
    net.minecraft.client.input.MouseButtonEvent click,
    boolean doubled
) {
    if (click.button() != 0) return false;

    double mouseX = click.x();
    double mouseY = click.y();

    int panelW = 360;
    int panelH = 250;
    int left = (width - panelW) / 2;
    int top = (height - panelH) / 2;

    int tabX = left + 14;
    int tabY = top + 56;

    for (int i = 0; i < TABS.length; i++) {
        int y = tabY + i * 29;

        if (mouseX >= tabX && mouseX <= tabX + 112
            && mouseY >= y && mouseY <= y + 24) {
            selected = TABS[i];
            tabChangedAt = System.currentTimeMillis();
            return true;
        }
    }

    int closeX = left + panelW - 104;
    int closeY = top + panelH - 37;

    if (mouseX >= closeX && mouseX <= closeX + 88
        && mouseY >= closeY && mouseY <= closeY + 25) {
        minecraft.setScreen(null);
        return true;
    }

    return true;
    }
}
