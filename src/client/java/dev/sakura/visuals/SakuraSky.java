

package dev.sakura.visuals;

public class SakuraSky {

    public static final String NORMAL = "NORMAL";
    public static final String MORNING = "MORNING";
    public static final String EVENING = "EVENING";
    public static final String NIGHT = "NIGHT";

    public static boolean enabled = true;

    public static String getMode() {
        return SakuraConfig.skyMode;
    }

    public static void nextMode() {
        SakuraConfig.skyMode =
            NIGHT.equals(SakuraConfig.skyMode)
                ? NORMAL
                : NIGHT;
    }

    public static String getModeName() {
        return switch (SakuraConfig.skyMode) {
            case NIGHT -> "НОЧНОЕ";
            default -> "ОБЫЧНОЕ";
        };
    }

    private SakuraSky() {
    }
}
