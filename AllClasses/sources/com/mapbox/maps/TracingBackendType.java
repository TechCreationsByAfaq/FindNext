package com.mapbox.maps;

@Deprecated
/* loaded from: classes.dex */
public enum TracingBackendType extends Enum<TracingBackendType> {
    private static final /* synthetic */ TracingBackendType[] $VALUES = null;
    public static final TracingBackendType LOGGER = null;
    public static final TracingBackendType NOOP = null;
    public static final TracingBackendType PLATFORM = null;
    private String str;

    private static /* synthetic */ TracingBackendType[] $values() {
        return new TracingBackendType[]{NOOP, PLATFORM, LOGGER};
    }

    static {
        NOOP = new TracingBackendType("NOOP", 0, "Noop");
        PLATFORM = new TracingBackendType("PLATFORM", 1, "Platform");
        LOGGER = new TracingBackendType("LOGGER", 2, "Logger");
        $VALUES = $values();
    }

    TracingBackendType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TracingBackendType valueOf(String r12) {
        return (TracingBackendType) Enum.valueOf(TracingBackendType.class, r12);
    }

    public static TracingBackendType[] values() {
        return (TracingBackendType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
