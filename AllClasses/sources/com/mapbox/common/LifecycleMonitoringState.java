package com.mapbox.common;

/* loaded from: classes.dex */
public enum LifecycleMonitoringState extends Enum<LifecycleMonitoringState> {
    private static final /* synthetic */ LifecycleMonitoringState[] $VALUES = null;
    public static final LifecycleMonitoringState STARTED = null;
    public static final LifecycleMonitoringState STOPPED = null;
    private String str;

    private static /* synthetic */ LifecycleMonitoringState[] $values() {
        return new LifecycleMonitoringState[]{STOPPED, STARTED};
    }

    static {
        STOPPED = new LifecycleMonitoringState("STOPPED", 0, "STOPPED");
        STARTED = new LifecycleMonitoringState("STARTED", 1, "STARTED");
        $VALUES = $values();
    }

    LifecycleMonitoringState(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static LifecycleMonitoringState valueOf(String r12) {
        return (LifecycleMonitoringState) Enum.valueOf(LifecycleMonitoringState.class, r12);
    }

    public static LifecycleMonitoringState[] values() {
        return (LifecycleMonitoringState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
