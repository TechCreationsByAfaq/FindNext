package com.mapbox.common;

/* loaded from: classes.dex */
public enum EventPriority extends Enum<EventPriority> {
    private static final /* synthetic */ EventPriority[] $VALUES = null;
    public static final EventPriority DEFERRED = null;
    public static final EventPriority IMMEDIATE = null;
    public static final EventPriority QUEUED = null;

    private static /* synthetic */ EventPriority[] $values() {
        return new EventPriority[]{DEFERRED, QUEUED, IMMEDIATE};
    }

    static {
        DEFERRED = new EventPriority("DEFERRED", 0);
        QUEUED = new EventPriority("QUEUED", 1);
        IMMEDIATE = new EventPriority("IMMEDIATE", 2);
        $VALUES = $values();
    }

    EventPriority(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static EventPriority valueOf(String r12) {
        return (EventPriority) Enum.valueOf(EventPriority.class, r12);
    }

    public static EventPriority[] values() {
        return (EventPriority[]) $VALUES.clone();
    }
}
