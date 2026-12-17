package com.google.android.recaptcha;

import S0.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class RecaptchaAction {
    public static final Companion Companion = null;
    public static final RecaptchaAction LOGIN = null;
    public static final RecaptchaAction SIGNUP = null;
    private final String action;

    public static final class Companion {
        private Companion() {
        }

        public final RecaptchaAction custom(String r32) {
            return new RecaptchaAction(r32, null);
        }

        public /* synthetic */ Companion(f r12) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
        LOGIN = new RecaptchaAction("login");
        SIGNUP = new RecaptchaAction("signup");
    }

    private RecaptchaAction(String r12) {
        this.action = r12;
    }

    public static /* synthetic */ RecaptchaAction copy$default(RecaptchaAction r02, String r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = r02.action;
    L6:
        return r02.copy(r12);
    }

    public static final RecaptchaAction custom(String r12) {
        return Companion.custom(r12);
    }

    public final String component1() {
        return this.action;
    }

    public final RecaptchaAction copy(String r22) {
        return new RecaptchaAction(r22);
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof RecaptchaAction) == true) goto L9;
        return false;
    L9:
        if (l.c(this.action, ((RecaptchaAction) r42).action) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final String getAction() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    public String toString() {
        return r.u(new StringBuilder("RecaptchaAction(action="), this.action, ")");
    }

    public /* synthetic */ RecaptchaAction(String r12, f r22) {
        this(r12);
    }
}
