package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzks {
    private static final zznp zza = null;

    static {
        zza = zzb();
    }

    public static zzbb zza() {
        if (zziv.zzb() == true) goto L7;
        return zza;
    L7:
        throw new GeneralSecurityException("Cannot use non-FIPS-compliant HybridConfigurationV1 in FIPS mode");
    }

    private static zznp zzb() {
        zzpy r22 = zzpw.zza();     // Catch: GeneralSecurityException -> L5
        zzld.zza(r22);     // Catch: GeneralSecurityException -> L5
        r22.zza(zzps.zza(new zzkv(), zzkh.class, zzbg.class));     // Catch: GeneralSecurityException -> L5
        r22.zza(zzps.zza(new zzku(), zzkq.class, zzbg.class));     // Catch: GeneralSecurityException -> L5
        zzkz.zza(r22);     // Catch: GeneralSecurityException -> L5
        r22.zza(zzps.zza(new zzkx(), zzke.class, zzbd.class));     // Catch: GeneralSecurityException -> L5
        r22.zza(zzps.zza(new zzkw(), zzki.class, zzbd.class));     // Catch: GeneralSecurityException -> L5
        return zznp.zza(r22.zza());
    L5:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
