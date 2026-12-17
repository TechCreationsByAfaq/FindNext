package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;

/* loaded from: classes.dex */
final class zzae {
    public static int zza(int r22, String r32) {
        if (r22 < 0) goto L5;
        return r22;
    L5:
        throw new IllegalArgumentException(r32 + " cannot be negative but was: " + r22);
    }

    public static void zza(Object r22, Object r32) {
        if (r22 == null) goto L8;
        if (r32 == null) goto L6;
        return;
    L6:
        throw new NullPointerException(f.s("null value in entry: ", String.valueOf(r22), "=null"));
    L8:
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(r32)));
    }
}
