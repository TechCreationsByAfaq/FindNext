package com.google.android.recaptcha;

import v.AbstractC1816w;
import v5.InterfaceC1832a;

/* loaded from: classes.dex */
public enum RecaptchaErrorCode extends Enum<RecaptchaErrorCode> {
    private static final /* synthetic */ InterfaceC1832a $ENTRIES = null;
    private static final /* synthetic */ RecaptchaErrorCode[] $VALUES = null;
    public static final RecaptchaErrorCode INTERNAL_ERROR = null;
    public static final RecaptchaErrorCode INVALID_ACTION = null;
    public static final RecaptchaErrorCode INVALID_KEYTYPE = null;
    public static final RecaptchaErrorCode INVALID_PACKAGE_NAME = null;
    public static final RecaptchaErrorCode INVALID_SITEKEY = null;
    public static final RecaptchaErrorCode INVALID_TIMEOUT = null;
    public static final RecaptchaErrorCode NETWORK_ERROR = null;
    public static final RecaptchaErrorCode NO_NETWORK_FOUND = null;
    public static final RecaptchaErrorCode UNKNOWN_ERROR = null;
    private final int errorCode;
    private final String errorMessage;

    private static final /* synthetic */ RecaptchaErrorCode[] $values() {
        return new RecaptchaErrorCode[]{UNKNOWN_ERROR, NETWORK_ERROR, INVALID_SITEKEY, INVALID_KEYTYPE, INVALID_PACKAGE_NAME, INVALID_ACTION, INVALID_TIMEOUT, NO_NETWORK_FOUND, INTERNAL_ERROR};
    }

    static {
        UNKNOWN_ERROR = new RecaptchaErrorCode("UNKNOWN_ERROR", 0, 0, "Unknown Error");
        NETWORK_ERROR = new RecaptchaErrorCode("NETWORK_ERROR", 1, 1, "Network Error");
        INVALID_SITEKEY = new RecaptchaErrorCode("INVALID_SITEKEY", 2, 2, "Site key invalid");
        INVALID_KEYTYPE = new RecaptchaErrorCode("INVALID_KEYTYPE", 3, 3, "Key type invalid");
        INVALID_PACKAGE_NAME = new RecaptchaErrorCode("INVALID_PACKAGE_NAME", 4, 4, "Package name not allowed");
        INVALID_ACTION = new RecaptchaErrorCode("INVALID_ACTION", 5, 5, "Invalid action name, may only include alphanumeric characters like [A-Z], [a-z], [0-9], / and _. Do not include user-specific information");
        INVALID_TIMEOUT = new RecaptchaErrorCode("INVALID_TIMEOUT", 6, 6, "Invalid timeout, minimum value is 5_000L milliseconds");
        NO_NETWORK_FOUND = new RecaptchaErrorCode("NO_NETWORK_FOUND", 7, 7, "No network found on device");
        INTERNAL_ERROR = new RecaptchaErrorCode("INTERNAL_ERROR", 8, 100, "Internal Error");
        RecaptchaErrorCode[] r02 = $values();
        $VALUES = r02;
        $ENTRIES = AbstractC1816w.e(r02);
    }

    RecaptchaErrorCode(String r12, int r22, int r32, String r42) {
        this.errorCode = r32;
        this.errorMessage = r42;
    }

    public static InterfaceC1832a getEntries() {
        return $ENTRIES;
    }

    public static RecaptchaErrorCode valueOf(String r12) {
        return (RecaptchaErrorCode) Enum.valueOf(RecaptchaErrorCode.class, r12);
    }

    public static RecaptchaErrorCode[] values() {
        return (RecaptchaErrorCode[]) $VALUES.clone();
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}
