

package dev.sakura.visuals;

public class SakuraSkyRenderer {

    public static final int STAR_COUNT = 100;

    // Sakura Sky colors

    public static int getTopColor() {
        return switch (SakuraSky.getMode()) {
            case SakuraSky.NIGHT -> 0xFF17132F;
            default -> 0xFF000000;
        };
    }

    public static int getBottomColor() {
        return switch (SakuraSky.getMode()) {
            case SakuraSky.NIGHT -> 0xFF34305F;
            default -> 0xFF000000;
        };
    }

    // Star positions

    public static float getStarX(int index) {
        return random(index * 31 + 7);
    }

    public static float getStarY(int index) {
        return random(index * 47 + 13);
    }

    public static float getStarSize(int index) {
        return 0.7f + random(index * 19 + 3) * 1.3f;
    }

    // Star twinkle

    public static float getStarAlpha(int index) {
        double time = System.currentTimeMillis() / 700.0;
        return (float) (
            0.35 + Math.sin(time + index * 1.7) * 0.35
        );
    }

    private static float random(int seed) {
        double value = Math.sin(seed * 127.1) * 43758.5453;
        return (float) (value - Math.floor(value));
    }

    // Flying decorations

    public static float getFlyerX(int index) {
        return (float) (
            Math.sin(
                System.currentTimeMillis() / 2500.0 + index * 2.1
            ) * 12.0
        );
    }

    public static float getFlyerY(int index) {
        return (float) (
            Math.cos(
                System.currentTimeMillis() / 1800.0 + index * 1.7
            ) * 5.0
        );
    }

    private SakuraSkyRenderer() {
    }
}
