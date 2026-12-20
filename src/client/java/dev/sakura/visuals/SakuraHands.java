package dev.sakura.visuals;

public class SakuraHands {

    public static float smoothMainScale = 1.0f;
    public static float smoothMainX = 0.0f;
    public static float smoothMainY = 0.0f;
    public static float smoothMainZ = 0.0f;

    public static float smoothOffScale = 1.0f;
    public static float smoothOffX = 0.0f;
    public static float smoothOffY = 0.0f;
    public static float smoothOffZ = 0.0f;

    public static void tick() {
        float speed = 0.18f;

        smoothMainScale = smooth(smoothMainScale, SakuraHandConfig.mainHandScale, speed);
        smoothMainX = smooth(smoothMainX, SakuraHandConfig.mainHandX, speed);
        smoothMainY = smooth(smoothMainY, SakuraHandConfig.mainHandY, speed);
        smoothMainZ = smooth(smoothMainZ, SakuraHandConfig.mainHandZ, speed);

        smoothOffScale = smooth(smoothOffScale, SakuraHandConfig.offHandScale, speed);
        smoothOffX = smooth(smoothOffX, SakuraHandConfig.offHandX, speed);
        smoothOffY = smooth(smoothOffY, SakuraHandConfig.offHandY, speed);
        smoothOffZ = smooth(smoothOffZ, SakuraHandConfig.offHandZ, speed);
    }

    private static float smooth(float current, float target, float speed) {
        return current + (target - current) * speed;
    }

    private SakuraHands() {}
}
