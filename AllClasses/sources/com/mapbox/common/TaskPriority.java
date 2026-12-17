package com.mapbox.common;

/* loaded from: classes.dex */
public enum TaskPriority extends Enum<TaskPriority> {
    private static final /* synthetic */ TaskPriority[] $VALUES = null;
    public static final TaskPriority DEFAULT = null;
    public static final TaskPriority HIGH = null;

    private static /* synthetic */ TaskPriority[] $values() {
        return new TaskPriority[]{DEFAULT, HIGH};
    }

    static {
        DEFAULT = new TaskPriority("DEFAULT", 0);
        HIGH = new TaskPriority("HIGH", 1);
        $VALUES = $values();
    }

    TaskPriority(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static TaskPriority valueOf(String r12) {
        return (TaskPriority) Enum.valueOf(TaskPriority.class, r12);
    }

    public static TaskPriority[] values() {
        return (TaskPriority[]) $VALUES.clone();
    }
}
