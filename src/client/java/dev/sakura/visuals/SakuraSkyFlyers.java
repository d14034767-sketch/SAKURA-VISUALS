


package dev.sakura.visuals;

import net.minecraft.resources.Identifier;

public class SakuraSkyFlyers {

    public static final int FLYER_COUNT = 12;

    public static final Identifier TEXTURE =
        Identifier.fromNamespaceAndPath(
            "sakura_visuals",
            "textures/sky/flyer.png"
        );

    private static double time(int index) {
        return System.currentTimeMillis() / 1000.0
            + index * 2.7;
    }

    public static float getX(int index) {
        double t = time(index);

        return (float) (
            Math.sin(t * 0.32) * 22.0
            + Math.sin(t * 0.71) * 4.0
        );
    }

    public static float getY(int index) {
        double t = time(index);

        return (float) (
            Math.sin(t * 0.48) * 5.0
            + Math.cos(t * 0.23) * 3.0
        );
    }

    public static float getSize(int index) {
        return 0.12f + (index % 3) * 0.025f;
    }

    public static float getGlow(int index) {
        return 1.0f;
    }

    public static int getColor(int index) {
        return 0xFFFFFFFF;
    }

    public static float getTrailX(int index, int segment) {
        double t = time(index) - segment * 0.055;

        return (float) (
            Math.sin(t * 0.32) * 22.0
            + Math.sin(t * 0.71) * 4.0
        );
    }

    public static float getTrailY(int index, int segment) {
        double t = time(index) - segment * 0.055;

        return (float) (
            Math.sin(t * 0.48) * 5.0
            + Math.cos(t * 0.23) * 3.0
        );
    }

    private SakuraSkyFlyers() {
    }
}
