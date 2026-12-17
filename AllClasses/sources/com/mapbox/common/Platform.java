package com.mapbox.common;

/* loaded from: classes.dex */
public enum Platform extends Enum<Platform> {
    private static final /* synthetic */ Platform[] $VALUES = null;
    public static final Platform ANDROID = null;
    public static final Platform IOS = null;
    public static final Platform LINUX = null;
    public static final Platform MAC_OS = null;
    private String str;

    private static /* synthetic */ Platform[] $values() {
        return new Platform[]{LINUX, IOS, ANDROID, MAC_OS};
    }

    static {
        LINUX = new Platform("LINUX", 0, "Linux");
        IOS = new Platform("IOS", 1, "IOS");
        ANDROID = new Platform("ANDROID", 2, "Android");
        MAC_OS = new Platform("MAC_OS", 3, "MacOS");
        $VALUES = $values();
    }

    Platform(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static Platform valueOf(String r12) {
        return (Platform) Enum.valueOf(Platform.class, r12);
    }

    public static Platform[] values() {
        return (Platform[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
