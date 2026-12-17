package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzco {
    private static final zznp zza = null;

    static {
        zza = zzb();
    }

    public static /* synthetic */ zzba zza(zzgb r12) {
        if (zzik.zza() == false) goto L7;
        return zzik.zza(r12);
    L7:
        return zzaak.zza(r12);
    }

    private static zznp zzb() {
        zzpy r12 = zzpw.zza();     // Catch: GeneralSecurityException -> L5
        zzcx.zza(r12);     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcn(), zzdd.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcq(), zzds.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcp(), zzdz.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcs(), zzdl.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcr(), zzej.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzcu(), zzgb.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        r12.zza(zzps.zza(new zzct(), zzfw.class, zzba.class));     // Catch: GeneralSecurityException -> L5
        return zznp.zza(r12.zza());
    L5:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static /* synthetic */ zzba zza(zzej r12) {
        if (zzhh.zzb() == false) goto L7;
        return zzhh.zza(r12);
    L7:
        return zzzc.zza(r12);
    }

    public static zzbb zza() {
        if (zziv.zzb() == true) goto L7;
        return zza;
    L7:
        throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
    }
}
