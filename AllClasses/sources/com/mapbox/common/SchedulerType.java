package com.mapbox.common;

/* loaded from: classes.dex */
public enum SchedulerType extends Enum<SchedulerType> {
    private static final /* synthetic */ SchedulerType[] $VALUES = null;
    public static final SchedulerType PARALLEL = null;
    public static final SchedulerType SEQUENTIAL = null;

    private static /* synthetic */ SchedulerType[] $values() {
        return new SchedulerType[]{PARALLEL, SEQUENTIAL};
    }

    static {
        PARALLEL = new SchedulerType("PARALLEL", 0);
        SEQUENTIAL = new SchedulerType("SEQUENTIAL", 1);
        $VALUES = $values();
    }

    SchedulerType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static SchedulerType valueOf(String r12) {
        return (SchedulerType) Enum.valueOf(SchedulerType.class, r12);
    }

    public static SchedulerType[] values() {
        return (SchedulerType[]) $VALUES.clone();
    }
}
