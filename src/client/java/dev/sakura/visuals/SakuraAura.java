
package dev.sakura.visuals;

public class SakuraAura {

    public static boolean enabled = false;

    public static final int COLOR_TURQUOISE = 0x00FFB4;
    public static final int COLOR_WHITE = 0xFFFFFF;
    public static final int COLOR_PURPLE = 0xA020F0;

    public static int selectedColor = COLOR_TURQUOISE;

    public static int red = 0;
    public static int green = 255;
    public static int blue = 180;

    // Параметры контура
    public static float size = 1.0f;
    public static float outlineWidth = 1.5f;

    // Параметры свечения
    public static boolean glow = true;
    public static float glowStrength = 0.7f;

    public static boolean shadow = true;

    public static boolean mainHand = true;
    public static boolean offHand = true;

    public static float alpha = 1.0f;

    public static void setColor(int color) {
        selectedColor = color;
        red = (color >> 16) & 0xFF;
        green = (color >> 8) & 0xFF;
        blue = color & 0xFF;
    }

    public static int getColor() {
        return (red << 16) | (green << 8) | blue;
    }

    public static int getRGBA() {
        int a = Math.max(0, Math.min(255, (int) (alpha * 255)));

        return (a << 24)
            | (red << 16)
            | (green << 8)
            | blue;
    }

    public static void setRGB(int r, int g, int b) {
        red = Math.max(0, Math.min(255, r));
        green = Math.max(0, Math.min(255, g));
        blue = Math.max(0, Math.min(255, b));
        selectedColor = getColor();
    }
}
