package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class zzdn {
    public static zzdj zza(zzdj r12) {
        if ((r12 instanceof zzdl) == false) goto L5;
    L12:
        return r12;
    L5:
        if ((r12 instanceof zzdk) == true) goto L12;
        if ((r12 instanceof Serializable) == false) goto L11;
        return new zzdk(r12);
    L11:
        return new zzdl(r12);
    }

    public static zzdj zzb(Object r12) {
        return new zzdm(r12);
    }
}
