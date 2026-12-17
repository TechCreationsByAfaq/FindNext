package com.mapbox.common;

/* loaded from: classes.dex */
public enum EventsServiceErrorCode extends Enum<EventsServiceErrorCode> {
    private static final /* synthetic */ EventsServiceErrorCode[] $VALUES = null;
    public static final EventsServiceErrorCode BAD_REQUEST = null;
    public static final EventsServiceErrorCode EVENTS_DISABLED = null;
    public static final EventsServiceErrorCode HTTP_ERROR = null;
    public static final EventsServiceErrorCode INVALID_ENDPOINT = null;
    public static final EventsServiceErrorCode INVALID_PAYLOAD = null;
    public static final EventsServiceErrorCode IOERROR = null;
    public static final EventsServiceErrorCode LARGE_PAYLOAD = null;
    public static final EventsServiceErrorCode MALFORMED_EVENT = null;
    public static final EventsServiceErrorCode MULTI_STATUS = null;
    public static final EventsServiceErrorCode NOT_FOUND = null;
    public static final EventsServiceErrorCode NO_TOKEN = null;
    public static final EventsServiceErrorCode NO_USER_AGENT = null;
    public static final EventsServiceErrorCode TIMEOUT = null;
    public static final EventsServiceErrorCode UNAUTHORIZED = null;
    private String str;

    private static /* synthetic */ EventsServiceErrorCode[] $values() {
        return new EventsServiceErrorCode[]{NO_TOKEN, NO_USER_AGENT, NOT_FOUND, UNAUTHORIZED, INVALID_PAYLOAD, LARGE_PAYLOAD, MULTI_STATUS, BAD_REQUEST, TIMEOUT, INVALID_ENDPOINT, MALFORMED_EVENT, HTTP_ERROR, EVENTS_DISABLED, IOERROR};
    }

    static {
        NO_TOKEN = new EventsServiceErrorCode("NO_TOKEN", 0, "NoToken");
        NO_USER_AGENT = new EventsServiceErrorCode("NO_USER_AGENT", 1, "NoUserAgent");
        NOT_FOUND = new EventsServiceErrorCode("NOT_FOUND", 2, "NotFound");
        UNAUTHORIZED = new EventsServiceErrorCode("UNAUTHORIZED", 3, "Unauthorized");
        INVALID_PAYLOAD = new EventsServiceErrorCode("INVALID_PAYLOAD", 4, "InvalidPayload");
        LARGE_PAYLOAD = new EventsServiceErrorCode("LARGE_PAYLOAD", 5, "LargePayload");
        MULTI_STATUS = new EventsServiceErrorCode("MULTI_STATUS", 6, "MultiStatus");
        BAD_REQUEST = new EventsServiceErrorCode("BAD_REQUEST", 7, "BadRequest");
        TIMEOUT = new EventsServiceErrorCode("TIMEOUT", 8, "Timeout");
        INVALID_ENDPOINT = new EventsServiceErrorCode("INVALID_ENDPOINT", 9, "InvalidEndpoint");
        MALFORMED_EVENT = new EventsServiceErrorCode("MALFORMED_EVENT", 10, "MalformedEvent");
        HTTP_ERROR = new EventsServiceErrorCode("HTTP_ERROR", 11, "HttpError");
        EVENTS_DISABLED = new EventsServiceErrorCode("EVENTS_DISABLED", 12, "EventsDisabled");
        IOERROR = new EventsServiceErrorCode("IOERROR", 13, "IOError");
        $VALUES = $values();
    }

    EventsServiceErrorCode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static EventsServiceErrorCode valueOf(String r12) {
        return (EventsServiceErrorCode) Enum.valueOf(EventsServiceErrorCode.class, r12);
    }

    public static EventsServiceErrorCode[] values() {
        return (EventsServiceErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
