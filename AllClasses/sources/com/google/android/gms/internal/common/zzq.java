package com.google.android.gms.internal.common;

import java.util.Objects;

/* loaded from: classes.dex */
public final class zzq {
    public static final CharSequence zza(Object r02, String r12) {
        Objects.requireNonNull(r02);
        if ((r02 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r02;
    L6:
        return r02.toString();
    }
}
