package com.mapbox.common;

/* loaded from: classes.dex */
public enum MovementModeProvider extends Enum<MovementModeProvider> {
    private static final /* synthetic */ MovementModeProvider[] $VALUES = null;
    public static final MovementModeProvider SDK = null;
    public static final MovementModeProvider SYSTEM = null;
    public static final MovementModeProvider UNKNOWN = null;
    private String str;

    private static /* synthetic */ MovementModeProvider[] $values() {
        return new MovementModeProvider[]{SYSTEM, SDK, UNKNOWN};
    }

    static {
        SYSTEM = new MovementModeProvider("SYSTEM", 0, "System");
        SDK = new MovementModeProvider("SDK", 1, "SDK");
        UNKNOWN = new MovementModeProvider("UNKNOWN", 2, "Unknown");
        $VALUES = $values();
    }

    MovementModeProvider(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MovementModeProvider valueOf(String r12) {
        return (MovementModeProvider) Enum.valueOf(MovementModeProvider.class, r12);
    }

    public static MovementModeProvider[] values() {
        return (MovementModeProvider[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
