
package dev.sakura.visuals;

public class SakuraSkyFlyerRenderer {

    public static boolean isReady() {
        return SakuraSky.enabled
            && SakuraSky.NIGHT.equals(SakuraSky.getMode());
    }

    public static int getFlyerCount() {
        return SakuraSkyFlyers.FLYER_COUNT;
    }

    public static float getFlyerX(int index) {
        return SakuraSkyRenderer.getFlyerX(index);
    }

    public static float getFlyerY(int index) {
        return SakuraSkyRenderer.getFlyerY(index);
    }

    public static float getFlyerGlow(int index) {
        return SakuraSkyRenderer.getFlyerGlow(index);
    }

    private SakuraSkyFlyerRenderer() {
    }
}
