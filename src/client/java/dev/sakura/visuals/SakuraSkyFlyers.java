
package dev.sakura.visuals;

public class SakuraSkyFlyers {

    public static final int FLYER_COUNT = 8;

    // Положение пипидастров по горизонтали
    public static float getX(int index) {
        double time = System.currentTimeMillis() / 2200.0;
        return (float) (
            Math.sin(time + index * 1.8) * 18.0
        );
    }

    // Положение по вертикали
    public static float getY(int index) {
        double time = System.currentTimeMillis() / 1700.0;
        return (float) (
            Math.cos(time + index * 1.4) * 7.0
        );
    }

    // Размер каждого пипидастра
    public static float getSize(int index) {
        return 0.8f + (index % 3) * 0.25f;
    }

    // Плавное мерцание
    public static float getGlow(int index) {
        double time = System.currentTimeMillis() / 600.0;
        return (float) (
            0.5 + Math.sin(time + index * 1.6) * 0.5
        );
    }

    // Цвета Sakura
    public static int getColor(int index) {
        return switch (index % 3) {
            case 0 -> 0xFFFF80B9;
            case 1 -> 0xFFA855F7;
            default -> 0xFFFFC5E5;
        };
    }

    private SakuraSkyFlyers() {
    }
}
