package com.mapbox.common;

/* loaded from: classes.dex */
public enum LifecycleState extends Enum<LifecycleState> {
    private static final /* synthetic */ LifecycleState[] $VALUES = null;
    public static final LifecycleState BACKGROUND = null;
    public static final LifecycleState FOREGROUND = null;
    public static final LifecycleState INACTIVE = null;
    public static final LifecycleState MOVING_BACKGROUND = null;
    public static final LifecycleState MOVING_FOREGROUND = null;
    public static final LifecycleState UNKNOWN = null;
    private String str;

    private static /* synthetic */ LifecycleState[] $values() {
        return new LifecycleState[]{UNKNOWN, MOVING_FOREGROUND, FOREGROUND, MOVING_BACKGROUND, BACKGROUND, INACTIVE};
    }

    static {
        UNKNOWN = new LifecycleState("UNKNOWN", 0, "Unknown");
        MOVING_FOREGROUND = new LifecycleState("MOVING_FOREGROUND", 1, "MovingForeground");
        FOREGROUND = new LifecycleState("FOREGROUND", 2, "Foreground");
        MOVING_BACKGROUND = new LifecycleState("MOVING_BACKGROUND", 3, "MovingBackground");
        BACKGROUND = new LifecycleState("BACKGROUND", 4, "Background");
        INACTIVE = new LifecycleState("INACTIVE", 5, "Inactive");
        $VALUES = $values();
    }

    LifecycleState(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static LifecycleState valueOf(String r12) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, r12);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
