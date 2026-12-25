

package dev.sakura.visuals;

import net.minecraft.resources.Identifier;

public class SakuraSkyFlyers {

    public static final int FLYER_COUNT = 12;

    public static final Identifier TEXTURE =
        Identifier.fromNamespaceAndPath(
            "sakura_visuals",
            "textures/sky/flyer.png"
        );

    public static float getX(int index) {
        double time = System.currentTimeMillis() / 2200.0;
        return (float) (
            Math.sin(time + index * 1.8) * 18.0
        );
    }

    public static float getY(int index) {
        double time = System.currentTimeMillis() / 1700.0;
        return (float) (
            Math.cos(time + index * 1.4) * 7.0
        );
    }

    public static float getSize(int index) {
        return 0.8f + (index % 3) * 0.25f;
    }

    public static float getGlow(int index) {
        double time = System.currentTimeMillis() / 600.0;
        return (float) (
            0.5 + Math.sin(time + index * 1.6) * 0.5
        );
    }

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

