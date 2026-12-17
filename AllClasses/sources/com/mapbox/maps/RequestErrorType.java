package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RequestErrorType extends Enum<RequestErrorType> {
    private static final /* synthetic */ RequestErrorType[] $VALUES = null;
    public static final RequestErrorType CONNECTION = null;
    public static final RequestErrorType IN_OFFLINE_MODE = null;
    public static final RequestErrorType NOT_FOUND = null;
    public static final RequestErrorType OTHER = null;
    public static final RequestErrorType RATE_LIMIT = null;
    public static final RequestErrorType SERVER = null;
    public static final RequestErrorType SUCCESS = null;
    private String str;

    private static /* synthetic */ RequestErrorType[] $values() {
        return new RequestErrorType[]{SUCCESS, NOT_FOUND, SERVER, CONNECTION, RATE_LIMIT, IN_OFFLINE_MODE, OTHER};
    }

    static {
        SUCCESS = new RequestErrorType("SUCCESS", 0, "Success");
        NOT_FOUND = new RequestErrorType("NOT_FOUND", 1, "NotFound");
        SERVER = new RequestErrorType("SERVER", 2, "Server");
        CONNECTION = new RequestErrorType("CONNECTION", 3, "Connection");
        RATE_LIMIT = new RequestErrorType("RATE_LIMIT", 4, "RateLimit");
        IN_OFFLINE_MODE = new RequestErrorType("IN_OFFLINE_MODE", 5, "InOfflineMode");
        OTHER = new RequestErrorType("OTHER", 6, "Other");
        $VALUES = $values();
    }

    RequestErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RequestErrorType valueOf(String r12) {
        return (RequestErrorType) Enum.valueOf(RequestErrorType.class, r12);
    }

    public static RequestErrorType[] values() {
        return (RequestErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
