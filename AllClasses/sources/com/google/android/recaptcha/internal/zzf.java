package com.google.android.recaptcha.internal;

import L5.H0;

/* loaded from: classes.dex */
public final class zzf {
    public static final zzbd zza(Exception r22, zzbd r32) {
        if ((r22 instanceof H0) == false) goto L6;
        return new zzbd(zzbb.zzb, zzba.zzb, r22.getMessage());
    L6:
        if ((r22 instanceof zzbd) == true) goto L8;
        return r32;
    L8:
        return (zzbd) r22;
    }
}
