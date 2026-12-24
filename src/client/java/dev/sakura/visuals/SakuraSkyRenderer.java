


package dev.sakura.visuals;

public class SakuraSkyRenderer {

    // Sakura Night colors

    public static int getTopColor() {
        return SakuraSky.NIGHT.equals(SakuraSky.getMode())
            ? 0xFF17132F
            : 0xFF000000;
    }

    public static int getBottomColor() {
        return SakuraSky.NIGHT.equals(SakuraSky.getMode())
            ? 0xFF34305F
            : 0xFF000000;
    }

    // Положение пипидастров высоко в небе

    public static float getFlyerX(int index) {
        double time = System.currentTimeMillis() / 3500.0;
        return (float) (
            Math.sin(time + index * 1.8) * 20.0
        );
    }

    public static float getFlyerY(int index) {
        double time = System.currentTimeMillis() / 2800.0;
        return (float) (
            Math.cos(time + index * 1.4) * 4.0 - 18.0
        );
    }

    // Плавное свечение

    public static float getFlyerGlow(int index) {
        double time = System.currentTimeMillis() / 900.0;
        return (float) (
            0.65 + Math.sin(time + index * 1.5) * 0.25
        );
    }

    private SakuraSkyRenderer() {
    }
}
