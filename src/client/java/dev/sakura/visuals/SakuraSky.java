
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
        switch (SakuraConfig.skyMode) {
            case NORMAL ->
                SakuraConfig.skyMode = MORNING;

            case MORNING ->
                SakuraConfig.skyMode = EVENING;

            case EVENING ->
                SakuraConfig.skyMode = NIGHT;

            default ->
                SakuraConfig.skyMode = NORMAL;
        }
    }

    public static String getModeName() {
        return switch (SakuraConfig.skyMode) {
            case MORNING -> "УТРЕННЕЕ";
            case EVENING -> "ВЕЧЕРНЕЕ";
            case NIGHT -> "НОЧНОЕ";
            default -> "ОБЫЧНОЕ";
        };
    }

    private SakuraSky() {
    }
}
