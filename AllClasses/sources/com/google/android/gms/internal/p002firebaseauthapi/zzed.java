package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzeg;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzed {
    private static final zzps<zzdz, zzba> zza = null;
    private static final zzor<zzeg> zzb = null;
    private static final zzot<zzeg> zzc = null;
    private static final zzbh<zzba> zzd = null;

    static {
        zza = zzps.zza(new zzec(), zzdz.class, zzba.class);
        zzb = new zzef();
        zzc = new zzee();
        zzd = zzod.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzba.class, zzwx.zzb.zzb, zzuj.zze());
    }

    public static /* synthetic */ zzdz zza(zzeg r12, Integer r22) {
        return zzdz.zze().zza(r12).zza(r22).zza(zzaal.zza(r12.zzb())).zza();
    }

    public static void zza(boolean r52) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzhb.zza();
        zzox r53 = zzox.zza();
        HashMap r02 = new HashMap();
        zzeg.zza r12 = zzeg.zzc().zza(16);
        zzeg.zzb r32 = zzeg.zzb.zza;
        r02.put("AES128_GCM_SIV", r12.zza(r32).zza());
        zzeg.zza r13 = zzeg.zzc().zza(16);
        zzeg.zzb r22 = zzeg.zzb.zzc;
        r02.put("AES128_GCM_SIV_RAW", r13.zza(r22).zza());
        r02.put("AES256_GCM_SIV", zzeg.zzc().zza(32).zza(r32).zza());
        r02.put("AES256_GCM_SIV_RAW", zzeg.zzc().zza(32).zza(r22).zza());
        r53.zza(Collections.unmodifiableMap(r02));
        zzou.zza().zza(zzc, zzeg.class);
        zzop.zza().zza(zzb, zzeg.class);
        zzpa.zza().zza(zza);
        zznq.zza().zza(zzd, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
    }
}
