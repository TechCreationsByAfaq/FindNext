package com.google.android.gms.internal.mlkit_code_scanner;

import f5.f;

/* loaded from: classes.dex */
final class zzi {
    public static void zza(Object r22, Object r32) {
        if (r22 == null) goto L8;
        if (r32 == null) goto L6;
        return;
    L6:
        throw new NullPointerException(f.s("null value in entry: ", r22.toString(), "=null"));
    L8:
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(r32)));
    }
}
