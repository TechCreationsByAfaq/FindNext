package com.mapbox.common;

/* loaded from: classes.dex */
public enum ConfigurationServiceErrorCode extends Enum<ConfigurationServiceErrorCode> {
    private static final /* synthetic */ ConfigurationServiceErrorCode[] $VALUES = null;
    public static final ConfigurationServiceErrorCode EXPIRED_CONFIGURATION = null;
    public static final ConfigurationServiceErrorCode HTTP_ERROR = null;
    public static final ConfigurationServiceErrorCode IOERROR = null;
    public static final ConfigurationServiceErrorCode MALFORMED_CONFIGURATION = null;
    public static final ConfigurationServiceErrorCode NO_CONFIGURATION = null;
    public static final ConfigurationServiceErrorCode NO_TOKEN = null;
    public static final ConfigurationServiceErrorCode UNEXPECTED_HTTPRESPONSE_CODE = null;
    public static final ConfigurationServiceErrorCode UPDATE_IN_PROGRESS = null;
    private String str;

    private static /* synthetic */ ConfigurationServiceErrorCode[] $values() {
        return new ConfigurationServiceErrorCode[]{NO_TOKEN, NO_CONFIGURATION, HTTP_ERROR, MALFORMED_CONFIGURATION, IOERROR, UPDATE_IN_PROGRESS, UNEXPECTED_HTTPRESPONSE_CODE, EXPIRED_CONFIGURATION};
    }

    static {
        NO_TOKEN = new ConfigurationServiceErrorCode("NO_TOKEN", 0, "NoToken");
        NO_CONFIGURATION = new ConfigurationServiceErrorCode("NO_CONFIGURATION", 1, "NoConfiguration");
        HTTP_ERROR = new ConfigurationServiceErrorCode("HTTP_ERROR", 2, "HttpError");
        MALFORMED_CONFIGURATION = new ConfigurationServiceErrorCode("MALFORMED_CONFIGURATION", 3, "MalformedConfiguration");
        IOERROR = new ConfigurationServiceErrorCode("IOERROR", 4, "IOError");
        UPDATE_IN_PROGRESS = new ConfigurationServiceErrorCode("UPDATE_IN_PROGRESS", 5, "UpdateInProgress");
        UNEXPECTED_HTTPRESPONSE_CODE = new ConfigurationServiceErrorCode("UNEXPECTED_HTTPRESPONSE_CODE", 6, "UnexpectedHTTPResponseCode");
        EXPIRED_CONFIGURATION = new ConfigurationServiceErrorCode("EXPIRED_CONFIGURATION", 7, "ExpiredConfiguration");
        $VALUES = $values();
    }

    ConfigurationServiceErrorCode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static ConfigurationServiceErrorCode valueOf(String r12) {
        return (ConfigurationServiceErrorCode) Enum.valueOf(ConfigurationServiceErrorCode.class, r12);
    }

    public static ConfigurationServiceErrorCode[] values() {
        return (ConfigurationServiceErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
