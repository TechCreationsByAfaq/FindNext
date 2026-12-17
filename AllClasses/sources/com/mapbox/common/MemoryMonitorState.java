package com.mapbox.common;

/* loaded from: classes.dex */
public enum MemoryMonitorState extends Enum<MemoryMonitorState> {
    private static final /* synthetic */ MemoryMonitorState[] $VALUES = null;
    public static final MemoryMonitorState APP_RUNNING_IN_BACKGROUND = null;
    public static final MemoryMonitorState MEMORY_THRESHOLD_REACHED = null;
    public static final MemoryMonitorState OK = null;
    public static final MemoryMonitorState SYSTEM_MEMORY_WARNING_RECEIVED = null;
    private String str;

    private static /* synthetic */ MemoryMonitorState[] $values() {
        return new MemoryMonitorState[]{OK, APP_RUNNING_IN_BACKGROUND, MEMORY_THRESHOLD_REACHED, SYSTEM_MEMORY_WARNING_RECEIVED};
    }

    static {
        OK = new MemoryMonitorState("OK", 0, "Ok");
        APP_RUNNING_IN_BACKGROUND = new MemoryMonitorState("APP_RUNNING_IN_BACKGROUND", 1, "AppRunningInBackground");
        MEMORY_THRESHOLD_REACHED = new MemoryMonitorState("MEMORY_THRESHOLD_REACHED", 2, "MemoryThresholdReached");
        SYSTEM_MEMORY_WARNING_RECEIVED = new MemoryMonitorState("SYSTEM_MEMORY_WARNING_RECEIVED", 3, "SystemMemoryWarningReceived");
        $VALUES = $values();
    }

    MemoryMonitorState(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MemoryMonitorState valueOf(String r12) {
        return (MemoryMonitorState) Enum.valueOf(MemoryMonitorState.class, r12);
    }

    public static MemoryMonitorState[] values() {
        return (MemoryMonitorState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
