package com.google.android.gms.internal.fido;

import f5.f;

/* loaded from: classes.dex */
public final class zzbq {
    public static Object zza(Object r12, int r22) {
        if (r12 == null) goto L5;
        return r12;
    L5:
        throw new NullPointerException(f.q(r22, "at index "));
    }

    public static Object[] zzb(Object[] r22, int r32) {
        int r02 = 0;
    L3:
        if (r02 >= r32) goto L5;
        zza(r22[r02], r02);
        r02 = r02 + 1;
        goto L3
    L5:
        return r22;
    }
}
