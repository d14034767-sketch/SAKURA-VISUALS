
package dev.sakura.visuals;

public class SakuraSkyRenderer {

    // Sakura Sky colors

    public static int getTopColor() {
        return switch (SakuraSky.getMode()) {
            case SakuraSky.MORNING -> 0xFFB88BEA;
            case SakuraSky.EVENING -> 0xFF673A91;
            case SakuraSky.NIGHT -> 0xFF17132F;
            default -> 0xFF000000;
        };
    }

    public static int getBottomColor() {
        return switch (SakuraSky.getMode()) {
            case SakuraSky.MORNING -> 0xFFFFC5B5;
            case SakuraSky.EVENING -> 0xFFE783A9;
            case SakuraSky.NIGHT -> 0xFF34305F;
            default -> 0xFF000000;
        };
    }

    // Smooth animation

    public static float getAnimation(float speed) {
        return (float) (
            Math.sin(System.currentTimeMillis() / speed) * 0.5 + 0.5
        );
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
