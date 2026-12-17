package com.google.android.recaptcha;

import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class RecaptchaException extends Exception {
    private final RecaptchaErrorCode errorCode;
    private final String errorMessage;

    public RecaptchaException(RecaptchaErrorCode r12, String r22) {
        super(r22);
        this.errorCode = r12;
        this.errorMessage = r22;
    }

    public final RecaptchaErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public /* synthetic */ RecaptchaException(RecaptchaErrorCode r12, String r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = r12.getErrorMessage();
    L5:
        this(r12, r22);
    }
}
