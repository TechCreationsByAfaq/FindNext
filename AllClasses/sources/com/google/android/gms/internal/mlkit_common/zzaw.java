package com.google.android.gms.internal.mlkit_common;

import f5.f;

/* loaded from: classes.dex */
public final class zzaw {
    public static Object[] zza(Object[] r22, int r32) {
        int r02 = 0;
    L3:
        if (r02 >= r32) goto L9;
        if (r22[r02] == null) goto L8;
        r02 = r02 + 1;
        goto L3
    L8:
        throw new NullPointerException(f.q(r02, "at index "));
    L9:
        return r22;
    }
}
