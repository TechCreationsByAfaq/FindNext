package com.mapbox.common.geofencing;

/* loaded from: classes.dex */
public enum GeofencingErrorType extends Enum<GeofencingErrorType> {
    private static final /* synthetic */ GeofencingErrorType[] $VALUES = null;
    public static final GeofencingErrorType DEFAULT_RADIUS_TOO_LARGE = null;
    public static final GeofencingErrorType DEVICE_LOCATION_PROVIDER_ERROR = null;
    public static final GeofencingErrorType FEATURE_ALREADY_ADDED = null;
    public static final GeofencingErrorType FEATURE_INVALID = null;
    public static final GeofencingErrorType FEATURE_NOT_FOUND = null;
    public static final GeofencingErrorType FEATURE_NOT_STORED = null;
    public static final GeofencingErrorType GENERIC = null;
    public static final GeofencingErrorType LOCATION_SERVICE_INACCURATE = null;
    public static final GeofencingErrorType LOCATION_SERVICE_UNAUTHORIZED = null;
    public static final GeofencingErrorType LOCATION_SERVICE_UNAVAILABLE = null;
    public static final GeofencingErrorType MONITORED_FEATURES_LIMIT_REACHED = null;
    public static final GeofencingErrorType NOT_AVAILABLE = null;
    public static final GeofencingErrorType OBSERVER_ALREADY_ADDED = null;
    public static final GeofencingErrorType OBSERVER_NOT_FOUND = null;

    private static final /* synthetic */ GeofencingErrorType[] $values() {
        return new GeofencingErrorType[]{GENERIC, NOT_AVAILABLE, DEFAULT_RADIUS_TOO_LARGE, MONITORED_FEATURES_LIMIT_REACHED, LOCATION_SERVICE_UNAVAILABLE, LOCATION_SERVICE_UNAUTHORIZED, LOCATION_SERVICE_INACCURATE, DEVICE_LOCATION_PROVIDER_ERROR, FEATURE_ALREADY_ADDED, FEATURE_NOT_FOUND, FEATURE_INVALID, OBSERVER_ALREADY_ADDED, OBSERVER_NOT_FOUND, FEATURE_NOT_STORED};
    }

    static {
        GENERIC = new GeofencingErrorType("GENERIC", 0);
        NOT_AVAILABLE = new GeofencingErrorType("NOT_AVAILABLE", 1);
        DEFAULT_RADIUS_TOO_LARGE = new GeofencingErrorType("DEFAULT_RADIUS_TOO_LARGE", 2);
        MONITORED_FEATURES_LIMIT_REACHED = new GeofencingErrorType("MONITORED_FEATURES_LIMIT_REACHED", 3);
        LOCATION_SERVICE_UNAVAILABLE = new GeofencingErrorType("LOCATION_SERVICE_UNAVAILABLE", 4);
        LOCATION_SERVICE_UNAUTHORIZED = new GeofencingErrorType("LOCATION_SERVICE_UNAUTHORIZED", 5);
        LOCATION_SERVICE_INACCURATE = new GeofencingErrorType("LOCATION_SERVICE_INACCURATE", 6);
        DEVICE_LOCATION_PROVIDER_ERROR = new GeofencingErrorType("DEVICE_LOCATION_PROVIDER_ERROR", 7);
        FEATURE_ALREADY_ADDED = new GeofencingErrorType("FEATURE_ALREADY_ADDED", 8);
        FEATURE_NOT_FOUND = new GeofencingErrorType("FEATURE_NOT_FOUND", 9);
        FEATURE_INVALID = new GeofencingErrorType("FEATURE_INVALID", 10);
        OBSERVER_ALREADY_ADDED = new GeofencingErrorType("OBSERVER_ALREADY_ADDED", 11);
        OBSERVER_NOT_FOUND = new GeofencingErrorType("OBSERVER_NOT_FOUND", 12);
        FEATURE_NOT_STORED = new GeofencingErrorType("FEATURE_NOT_STORED", 13);
        $VALUES = $values();
    }

    GeofencingErrorType(String r12, int r22) {
    }

    public static GeofencingErrorType valueOf(String r12) {
        return (GeofencingErrorType) Enum.valueOf(GeofencingErrorType.class, r12);
    }

    public static GeofencingErrorType[] values() {
        return (GeofencingErrorType[]) $VALUES.clone();
    }

    public final int getValue() {
        return ordinal();
    }
}
