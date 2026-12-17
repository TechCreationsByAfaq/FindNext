package com.mapbox.common.location;

/* loaded from: classes.dex */
public enum AccuracyLevel extends Enum<AccuracyLevel> {
    private static final /* synthetic */ AccuracyLevel[] $VALUES = null;
    public static final AccuracyLevel HIGH = null;
    public static final AccuracyLevel HIGHEST = null;
    public static final AccuracyLevel LOW = null;
    public static final AccuracyLevel MEDIUM = null;
    public static final AccuracyLevel PASSIVE = null;

    private static /* synthetic */ AccuracyLevel[] $values() {
        return new AccuracyLevel[]{PASSIVE, LOW, MEDIUM, HIGH, HIGHEST};
    }

    static {
        PASSIVE = new AccuracyLevel("PASSIVE", 0);
        LOW = new AccuracyLevel("LOW", 1);
        MEDIUM = new AccuracyLevel("MEDIUM", 2);
        HIGH = new AccuracyLevel("HIGH", 3);
        HIGHEST = new AccuracyLevel("HIGHEST", 4);
        $VALUES = $values();
    }

    AccuracyLevel(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static AccuracyLevel valueOf(String r12) {
        return (AccuracyLevel) Enum.valueOf(AccuracyLevel.class, r12);
    }

    public static AccuracyLevel[] values() {
        return (AccuracyLevel[]) $VALUES.clone();
    }
}
