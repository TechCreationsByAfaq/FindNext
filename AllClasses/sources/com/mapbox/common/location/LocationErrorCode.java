package com.mapbox.common.location;

/* loaded from: classes.dex */
public enum LocationErrorCode extends Enum<LocationErrorCode> {
    private static final /* synthetic */ LocationErrorCode[] $VALUES = null;
    public static final LocationErrorCode ACCESS_DENIED = null;
    public static final LocationErrorCode CANCELLED = null;
    public static final LocationErrorCode COMMUNICATION_FAILURE = null;
    public static final LocationErrorCode FAILED_TO_DETECT_LOCATION = null;
    public static final LocationErrorCode INVALID_ARGUMENT = null;
    public static final LocationErrorCode NONE = null;
    public static final LocationErrorCode NOT_AVAILABLE = null;
    public static final LocationErrorCode NOT_READY = null;
    public static final LocationErrorCode NOT_SUPPORTED = null;
    public static final LocationErrorCode UNKNOWN = null;
    private String str;

    private static /* synthetic */ LocationErrorCode[] $values() {
        return new LocationErrorCode[]{NONE, NOT_READY, NOT_AVAILABLE, ACCESS_DENIED, INVALID_ARGUMENT, FAILED_TO_DETECT_LOCATION, COMMUNICATION_FAILURE, CANCELLED, NOT_SUPPORTED, UNKNOWN};
    }

    static {
        NONE = new LocationErrorCode("NONE", 0, "None");
        NOT_READY = new LocationErrorCode("NOT_READY", 1, "NotReady");
        NOT_AVAILABLE = new LocationErrorCode("NOT_AVAILABLE", 2, "NotAvailable");
        ACCESS_DENIED = new LocationErrorCode("ACCESS_DENIED", 3, "AccessDenied");
        INVALID_ARGUMENT = new LocationErrorCode("INVALID_ARGUMENT", 4, "InvalidArgument");
        FAILED_TO_DETECT_LOCATION = new LocationErrorCode("FAILED_TO_DETECT_LOCATION", 5, "FailedToDetectLocation");
        COMMUNICATION_FAILURE = new LocationErrorCode("COMMUNICATION_FAILURE", 6, "CommunicationFailure");
        CANCELLED = new LocationErrorCode("CANCELLED", 7, "Cancelled");
        NOT_SUPPORTED = new LocationErrorCode("NOT_SUPPORTED", 8, "NotSupported");
        UNKNOWN = new LocationErrorCode("UNKNOWN", 9, "Unknown");
        $VALUES = $values();
    }

    LocationErrorCode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static LocationErrorCode valueOf(String r12) {
        return (LocationErrorCode) Enum.valueOf(LocationErrorCode.class, r12);
    }

    public static LocationErrorCode[] values() {
        return (LocationErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
