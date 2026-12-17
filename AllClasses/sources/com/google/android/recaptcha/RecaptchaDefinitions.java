package com.google.android.recaptcha;

/* loaded from: classes.dex */
public final class RecaptchaDefinitions {
    public static final long DEFAULT_TIMEOUT_EXECUTE = 10000;
    public static final long DEFAULT_TIMEOUT_INIT = 10000;
    public static final RecaptchaDefinitions INSTANCE = null;
    public static final long MIN_TIMEOUT_EXECUTE = 5000;
    public static final long MIN_TIMEOUT_INIT = 5000;

    static {
        INSTANCE = new RecaptchaDefinitions();
    }

    private RecaptchaDefinitions() {
    }
}
