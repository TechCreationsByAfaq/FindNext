package com.mapbox.common;

/* loaded from: classes.dex */
public enum TelemetryCollectionState extends Enum<TelemetryCollectionState> {
    private static final /* synthetic */ TelemetryCollectionState[] $VALUES = null;
    public static final TelemetryCollectionState BACKGROUND_LOCATIONS_DISABLED = null;
    public static final TelemetryCollectionState ENABLED = null;
    public static final TelemetryCollectionState TURNSTILE_EVENTS_ONLY = null;
    public static final TelemetryCollectionState UNKNOWN = null;
    private String str;

    private static /* synthetic */ TelemetryCollectionState[] $values() {
        return new TelemetryCollectionState[]{ENABLED, TURNSTILE_EVENTS_ONLY, UNKNOWN, BACKGROUND_LOCATIONS_DISABLED};
    }

    static {
        ENABLED = new TelemetryCollectionState("ENABLED", 0, "Enabled");
        TURNSTILE_EVENTS_ONLY = new TelemetryCollectionState("TURNSTILE_EVENTS_ONLY", 1, "TurnstileEventsOnly");
        UNKNOWN = new TelemetryCollectionState("UNKNOWN", 2, "Unknown");
        BACKGROUND_LOCATIONS_DISABLED = new TelemetryCollectionState("BACKGROUND_LOCATIONS_DISABLED", 3, "BackgroundLocationsDisabled");
        $VALUES = $values();
    }

    TelemetryCollectionState(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TelemetryCollectionState valueOf(String r12) {
        return (TelemetryCollectionState) Enum.valueOf(TelemetryCollectionState.class, r12);
    }

    public static TelemetryCollectionState[] values() {
        return (TelemetryCollectionState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
