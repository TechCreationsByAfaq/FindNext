package com.google.android.recaptcha.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzll extends IOException {
    public zzll() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzll(String r22, Throwable r32) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(r22)), r32);
    }

    public zzll(Throwable r22) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r22);
    }
}
