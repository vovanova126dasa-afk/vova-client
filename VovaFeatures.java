package ru.vova.client;

/** Client-side display and laboratory settings. No combat automation or packet spoofing. */
public final class VovaFeatures {
    public static boolean showFps = true;
    public static boolean showVitals = true;
    public static boolean showCoordinates = true;
    public static boolean showKeystrokes = true;
    public static boolean showArmor = true;
    public static boolean showCps = true;
    public static boolean showCombo = true;

    // KillAura laboratory profile: values configure a local test panel only.
    public static double testRange = 3.0;
    public static int testCps = 10;
    public static int targetMode = 0; // 0: players, 1: mobs, 2: all (display setting only)
    public static int targetPriority = 0; // 0: nearest, 1: lowest health
    public static int serverProfile = 0; // 0: Local test, 1: Grim test, 2: Custom
    public static boolean players = true;
    public static boolean mobs = false;
    public static boolean teamCheck = true;
    public static boolean debug = true;

    private VovaFeatures() {}
}
