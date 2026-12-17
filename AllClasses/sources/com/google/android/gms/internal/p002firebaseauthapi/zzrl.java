package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzrl {
    static {
        zzyc.zzb();
        zza();     // Catch: GeneralSecurityException -> L5
        return;
    L5:
        e = move-exception;
        throw new ExceptionInInitializerError(e);
    }

    public static void zza() {
        zzrm.zzc();
        zzqz.zzc();
        zzre.zza(true);
        if (zziv.zzb() == false) goto L5;
        return;
    L5:
        zzqq.zza(true);
    }
}
