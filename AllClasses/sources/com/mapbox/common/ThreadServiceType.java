package com.mapbox.common;

/* loaded from: classes.dex */
public enum ThreadServiceType extends Enum<ThreadServiceType> {
    private static final /* synthetic */ ThreadServiceType[] $VALUES = null;
    public static final ThreadServiceType BACKGROUND = null;
    public static final ThreadServiceType DEFAULT = null;
    public static final ThreadServiceType IMPORTANT = null;
    public static final ThreadServiceType INTERACTIVE = null;
    public static final ThreadServiceType UNSPECIFIED = null;
    public static final ThreadServiceType UTILITY = null;
    private String str;

    private static /* synthetic */ ThreadServiceType[] $values() {
        return new ThreadServiceType[]{INTERACTIVE, IMPORTANT, DEFAULT, UTILITY, BACKGROUND, UNSPECIFIED};
    }

    static {
        INTERACTIVE = new ThreadServiceType("INTERACTIVE", 0, "Interactive");
        IMPORTANT = new ThreadServiceType("IMPORTANT", 1, "Important");
        DEFAULT = new ThreadServiceType("DEFAULT", 2, "Default");
        UTILITY = new ThreadServiceType("UTILITY", 3, "Utility");
        BACKGROUND = new ThreadServiceType("BACKGROUND", 4, "Background");
        UNSPECIFIED = new ThreadServiceType("UNSPECIFIED", 5, "Unspecified");
        $VALUES = $values();
    }

    ThreadServiceType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static ThreadServiceType valueOf(String r12) {
        return (ThreadServiceType) Enum.valueOf(ThreadServiceType.class, r12);
    }

    public static ThreadServiceType[] values() {
        return (ThreadServiceType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
