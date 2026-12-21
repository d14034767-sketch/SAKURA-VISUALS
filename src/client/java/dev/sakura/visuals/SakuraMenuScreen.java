package dev.sakura.visuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SakuraMenuScreen extends Screen {

    private String selected = "Главная";
    private long openedAt;
    private long tabChangedAt;

    private boolean draggingMain;
    private boolean draggingOff;

    private static final String[] TABS = {
    "Главная", "Прицел", "Небо",
    "Рука", "Предметы", "Хотбар", "HUD"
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

    private int alpha(int color, float amount) {
        int a = (int)(((color >>> 24) & 255) * amount);
        return (a << 24) | (color & 0x00FFFFFF);
    }

    private void rounded(
        GuiGraphics g, int x, int y,
        int w, int h, int r, int color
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

    private void drawCard(
        GuiGraphics g,
        int x, int y, int w,
        String title, String subtitle,
        float animation
    ) {
        int offset = (int)(18 * (1 - animation));
        int drawY = y + offset;

        rounded(g, x, drawY, w, 42, 8,
            alpha(0xFF211B27, animation));

        g.drawString(font, title, x + 10, drawY + 9,
            alpha(0xFFF4EAF2, animation));

        g.drawString(font, subtitle, x + 10, drawY + 24,
            alpha(0xFFAA9BAA, animation));

        rounded(g, x + w - 25, drawY + 13,
            14, 14, 6, alpha(0xFF8F356B, animation));

        rounded(g, x + w - 21, drawY + 17,
            6, 6, 3, alpha(0xFFFFB5D8, animation));
    }

    private void drawOption(
        GuiGraphics g, int x, int y, int w,
        String label, String value, float animation
    ) {
        rounded(g, x, y, w, 24, 6,
            alpha(0xFF211B27, animation));

        g.drawString(font, label, x + 8, y + 8,
            alpha(0xFFF4EAF2, animation));

        int valueX = x + w - 8 - font.width(value);

        g.drawString(font, value, valueX, y + 8,
            alpha(0xFFFFA8D0, animation));
    }

    private void drawSlider(
        GuiGraphics g, int x, int y, int w,
        String label, float value, float animation
    ) {
        g.drawString(font, label, x, y,
            alpha(0xFFF4EAF2, animation));

        String number = String.format(
            java.util.Locale.ROOT, "%.2f", value
        );

        g.drawString(font, number,
            x + w - font.width(number), y,
            alpha(0xFFFFA8D0, animation));

        int barX = x + 5;
        int barY = y + 25;
        int barW = w - 10;

        rounded(g, barX, barY, barW, 5, 2,
            alpha(0xFF493044, animation));

        float progress = (value - 0.5f) / 1.5f;

        rounded(g, barX, barY,
            (int)(barW * progress), 5, 2,
            alpha(0xFFFF80B9, animation));

        rounded(g, barX + (int)(barW * progress) - 4,
            barY - 4, 9, 13, 4,
            alpha(0xFFFFB5D8, animation));
    }

    private void drawSettings(GuiGraphics g, int left, int top) {
        float elapsed =
            (System.currentTimeMillis() - tabChangedAt) / 400f;

        float animation = smooth(elapsed);

        int x = left + 146;
        int y = top + 105;
        int w = 198;

        g.drawString(font, selected.toUpperCase(),
            x, top + 69, 0xFFFFA8D0);g.drawString(font, "VISUAL CONFIGURATION",
            x, top + 84, 0xFF887C8B);

        if (selected.equals("Прицел")) {
            drawOption(g, x, y, w, "Прицел",
                SakuraConfig.crosshairEnabled ? "ВКЛ" : "ВЫКЛ",
                animation);

            drawOption(g, x, y + 27, w, "Режим",
                SakuraConfig.crosshairMode, animation);

            drawOption(g, x, y + 54, w, "Размер",
                String.valueOf(SakuraConfig.crosshairSize),
                animation);

            drawOption(g, x, y + 81, w, "Толщина",
                String.valueOf(SakuraConfig.crosshairThickness),
                animation);

        } else if (selected.equals("Рука")) {
            drawSlider(g, x, y, w,
                "MAIN HAND SIZE",
                SakuraHandConfig.mainHandScale, animation);

            drawSlider(g, x, y + 60, w,
                "OFF HAND SIZE",
                SakuraHandConfig.offHandScale, animation);

        } else if (selected.equals("Главная")) {
            drawCard(g, x, y, w,
                "Sakura Visuals",
                "Visual client interface", animation);

            drawCard(g, x, y + 51, w,
                "Appearance",
                "Black / Pink theme", animation);

        } else {
            drawCard(g, x, y, w,
                "Enable " + selected,
                "Visual option", animation);

            drawCard(g, x, y + 51, w,
                "Appearance",
                "Customize visual style", animation);
        }

        int lineY = top + 218;

        rounded(g, x, lineY, w, 1, 0,
            alpha(0xFF493044, animation));

        g.drawString(font, "SAKURA / VISUALS",
            x, lineY + 8,
            alpha(0xFF887C8B, animation));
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

        g.pose().pushMatrix();

        g.pose().translate(width / 2.0f, height / 2.0f);

        float scale = 0.88f + 0.12f * open;
        g.pose().scale(scale, scale);

        g.pose().translate(-width / 2.0f, -height / 2.0f);

        rounded(g, left, top, panelW, panelH, 15,
            0xFF151219);

        rounded(g, left + 8, top + 8,
            panelW - 16, 36, 10, 0xFF211B27);

        g.drawCenteredString(font, "SAKURA VISUALS",
            width / 2, top + 21, 0xFFFFB5D8);

        int tabX = left + 14;
        int tabY = top + 56;

        for (int i = 0; i < TABS.length; i++) {
            int y = tabY + i * 25;

            boolean hovered =
                mouseX >= tabX && mouseX <= tabX + 112
                && mouseY >= y && mouseY <= y + 24;

            boolean active = selected.equals(TABS[i]);

            int color = active ? 0xFF63304E
                : hovered ? 0xFF382A38 : 0xFF211D26;

            rounded(g, tabX, y, 112, 24, 7, color);

            if (active) {
                rounded(g, tabX, y + 4, 3, 16, 2,
                    0xFFFF80B9);
            }

            g.drawString(font, TABS[i],
                tabX + 12, y + 8,
                active || hovered
                    ? 0xFFFFB5D8 : 0xFFBDB2BF);
        }

        drawSettings(g, left, top);

        int closeX = left + panelW - 104;
        int closeY = top + panelH - 37;

        boolean closeHover =
            mouseX >= closeX && mouseX <= closeX + 88
            && mouseY >= closeY && mouseY <= closeY + 25;

        rounded(g, closeX, closeY, 88, 25, 8,
            closeHover ? 0xFF8F356B : 0xFF29232F);

        g.drawCenteredString(font, "ЗАКРЫТЬ",
            closeX + 44, closeY + 9, 0xFFFFFFFF);

        g.pose().popMatrix();
    }

    private void updateHandSlider(
        double mouseX, int x, int w, boolean main
    ) {
        float value = 0.5f + (float)Math.max(0,
            Math.min(1, (mouseX - x) / w)) * 1.5f;

        if (main) {
            SakuraHandConfig.mainHandScale = value;
        } else {
            SakuraHandConfig.offHandScale = value;
        }
    }

    @Override
    public boolean mouseClicked(
        net.minecraft.client.input.MouseButtonEvent click,
        boolean doubled
    ) {
        if (click.button() != 0) return false;

        draggingMain = false;
        draggingOff = false;

        double mouseX = click.x();
        double mouseY = click.y();

        int panelW = 360;
        int panelH = 250;
        int left = (width - panelW) / 2;
        int top = (height - panelH) / 2;

        int tabX = left + 14;
        int tabY = top + 56;

        for (int i = 0; i < TABS.length; i++) {
            int y = tabY + i * 25;

            if (mouseX >= tabX && mouseX <= tabX + 112
                && mouseY >= y && mouseY <= y + 24) {
                selected = TABS[i];
                tabChangedAt = System.currentTimeMillis();
                return true;
            }
        }

        if (selected.equals("Прицел")) {
            int optionX = left + 146;
            int optionY = top + 105;

            if (mouseX >= optionX && mouseX <= optionX + 198) {
                if (mouseY >= optionY && mouseY < optionY + 24) {
                    SakuraConfig.crosshairEnabled =
                        !SakuraConfig.crosshairEnabled;
                    return true;
                }

                if (mouseY >= optionY + 27
                    && mouseY < optionY + 51) {

                    if (SakuraConfig.crosshairMode.equals("CROSS")) {
                        SakuraConfig.crosshairMode = "DOT";
                    } else if (SakuraConfig.crosshairMode.equals("DOT")) {
                        SakuraConfig.crosshairMode = "OFF";
                    } else {
                        SakuraConfig.crosshairMode = "CROSS";
                    }

                    return true;
                }

                if (mouseY >= optionY + 54
                    && mouseY < optionY + 78) {
                    SakuraConfig.crosshairSize =
                        SakuraConfig.crosshairSize >= 20
                            ? 1 : SakuraConfig.crosshairSize + 1;
                    return true;
                }

                if (mouseY >= optionY + 81
                    && mouseY < optionY + 105) {
                    SakuraConfig.crosshairThickness =
                        SakuraConfig.crosshairThickness >= 8
                            ? 1 : SakuraConfig.crosshairThickness + 1;
                    return true;
                }
            }
        }
if (selected.equals("HUD")) {
    int optionX = left + 146;
    int optionY = top + 105;

    if (mouseX >= optionX && mouseX <= optionX + 198
        && mouseY >= optionY && mouseY < optionY + 24) {

        SakuraHudConfig.enabled = !SakuraHudConfig.enabled;
        return true;
    }
}
        if (selected.equals("Рука")) {
            int sliderX = left + 151;
            int sliderW = 188;
            int sliderY = top + 130;

            if (mouseX >= sliderX && mouseX <= sliderX + sliderW) {
                if (mouseY >= sliderY - 4
                    && mouseY <= sliderY + 13) {
                    draggingMain = true;
                    updateHandSlider(mouseX, sliderX, sliderW, true);
                    return true;
                }

                if (mouseY >= sliderY + 56
                    && mouseY <= sliderY + 73) {
                    draggingOff = true;
                    updateHandSlider(mouseX, sliderX, sliderW, false);
                    return true;
                }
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

    @Override
public boolean mouseDragged(
    net.minecraft.client.input.MouseButtonEvent click,
    double dragX,
    double dragY
) {
    if (click.button() != 0) return false;

    int left = (width - 360) / 2;
    int sliderX = left + 151;
    int sliderW = 188;

    if (draggingMain) {
        updateHandSlider(click.x(), sliderX, sliderW, true);
        return true;
    }

    if (draggingOff) {
        updateHandSlider(click.x(), sliderX, sliderW, false);
        return true;
    }

    return super.mouseDragged(click, dragX, dragY);
}

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
