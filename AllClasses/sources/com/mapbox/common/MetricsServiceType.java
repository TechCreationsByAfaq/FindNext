package com.mapbox.common;

/* loaded from: classes.dex */
public enum MetricsServiceType extends Enum<MetricsServiceType> {
    private static final /* synthetic */ MetricsServiceType[] $VALUES = null;
    public static final MetricsServiceType LOG = null;
    public static final MetricsServiceType TELEMETRY = null;
    private String str;

    private static /* synthetic */ MetricsServiceType[] $values() {
        return new MetricsServiceType[]{TELEMETRY, LOG};
    }

    static {
        TELEMETRY = new MetricsServiceType("TELEMETRY", 0, "Telemetry");
        LOG = new MetricsServiceType("LOG", 1, "Log");
        $VALUES = $values();
    }

    MetricsServiceType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MetricsServiceType valueOf(String r12) {
        return (MetricsServiceType) Enum.valueOf(MetricsServiceType.class, r12);
    }

    public static MetricsServiceType[] values() {
        return (MetricsServiceType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
