package dev.sakura.visuals;

public class SakuraAura {

    // Состояние ауры
    public static boolean enabled = false;

    // Готовые цвета
    public static final int COLOR_TURQUOISE = 0x00FFB4;
    public static final int COLOR_WHITE = 0xFFFFFF;
    public static final int COLOR_PURPLE = 0xA020F0;

    // Выбранный цвет
    public static int selectedColor = COLOR_TURQUOISE;

    // RGB
    public static int red = 0;
    public static int green = 255;
    public static int blue = 180;

    // Размер обводки
    public static float size = 1.0f;

    // Тень
    public static boolean shadow = true;

    // Основная рука
    public static boolean mainHand = true;

    // Вторая рука
    public static boolean offHand = true;

    public static void setColor(int color) {
        selectedColor = color;

        red = (color >> 16) & 0xFF;
        green = (color >> 8) & 0xFF;
        blue = color & 0xFF;
    }
}