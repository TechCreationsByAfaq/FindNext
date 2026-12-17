package com.mapbox.common;

/* loaded from: classes.dex */
public enum MovementMode extends Enum<MovementMode> {
    private static final /* synthetic */ MovementMode[] $VALUES = null;
    public static final MovementMode CYCLING = null;
    public static final MovementMode IN_VEHICLE = null;
    public static final MovementMode ON_FOOT = null;
    public static final MovementMode RUNNING = null;
    public static final MovementMode STATIONARY = null;
    public static final MovementMode UNKNOWN = null;
    public static final MovementMode WALKING = null;
    private String str;

    private static /* synthetic */ MovementMode[] $values() {
        return new MovementMode[]{IN_VEHICLE, CYCLING, RUNNING, WALKING, ON_FOOT, STATIONARY, UNKNOWN};
    }

    static {
        IN_VEHICLE = new MovementMode("IN_VEHICLE", 0, "InVehicle");
        CYCLING = new MovementMode("CYCLING", 1, "Cycling");
        RUNNING = new MovementMode("RUNNING", 2, "Running");
        WALKING = new MovementMode("WALKING", 3, "Walking");
        ON_FOOT = new MovementMode("ON_FOOT", 4, "OnFoot");
        STATIONARY = new MovementMode("STATIONARY", 5, "Stationary");
        UNKNOWN = new MovementMode("UNKNOWN", 6, "Unknown");
        $VALUES = $values();
    }

    MovementMode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MovementMode valueOf(String r12) {
        return (MovementMode) Enum.valueOf(MovementMode.class, r12);
    }

    public static MovementMode[] values() {
        return (MovementMode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
