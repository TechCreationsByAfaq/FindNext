package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzjh {
    static {
        zzyc.zzb();
        zzyc.zzb();
        zza();     // Catch: GeneralSecurityException -> L5
        return;
    L5:
        e = move-exception;
        throw new ExceptionInInitializerError(e);
    }

    public static void zza() {
        zzjm.zzc();
        if (zziv.zzb() == false) goto L5;
        return;
    L5:
        zzjb.zza(true);
    }
}
