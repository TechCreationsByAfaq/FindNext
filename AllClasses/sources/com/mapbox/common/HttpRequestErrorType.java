package com.mapbox.common;

/* loaded from: classes.dex */
public enum HttpRequestErrorType extends Enum<HttpRequestErrorType> {
    private static final /* synthetic */ HttpRequestErrorType[] $VALUES = null;
    public static final HttpRequestErrorType CONNECTION_ERROR = null;
    public static final HttpRequestErrorType OTHER_ERROR = null;
    public static final HttpRequestErrorType RANGE_ERROR = null;
    public static final HttpRequestErrorType REQUEST_CANCELLED = null;
    public static final HttpRequestErrorType REQUEST_TIMED_OUT = null;
    public static final HttpRequestErrorType SSLERROR = null;
    private String str;

    private static /* synthetic */ HttpRequestErrorType[] $values() {
        return new HttpRequestErrorType[]{CONNECTION_ERROR, SSLERROR, REQUEST_CANCELLED, REQUEST_TIMED_OUT, RANGE_ERROR, OTHER_ERROR};
    }

    static {
        CONNECTION_ERROR = new HttpRequestErrorType("CONNECTION_ERROR", 0, "ConnectionError");
        SSLERROR = new HttpRequestErrorType("SSLERROR", 1, "SSLError");
        REQUEST_CANCELLED = new HttpRequestErrorType("REQUEST_CANCELLED", 2, "RequestCancelled");
        REQUEST_TIMED_OUT = new HttpRequestErrorType("REQUEST_TIMED_OUT", 3, "RequestTimedOut");
        RANGE_ERROR = new HttpRequestErrorType("RANGE_ERROR", 4, "RangeError");
        OTHER_ERROR = new HttpRequestErrorType("OTHER_ERROR", 5, "OtherError");
        $VALUES = $values();
    }

    HttpRequestErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static HttpRequestErrorType valueOf(String r12) {
        return (HttpRequestErrorType) Enum.valueOf(HttpRequestErrorType.class, r12);
    }

    public static HttpRequestErrorType[] values() {
        return (HttpRequestErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
