package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzqu;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzqq {
    private static final zzor<zzqu> zza = null;
    private static final zzps<zzqp, zzqw> zzb = null;
    private static final zzps<zzqp, zzcc> zzc = null;
    private static final zzbh<zzcc> zzd = null;

    static {
        zza = new zzqt();
        zzb = zzps.zza(new zzqs(), zzqp.class, zzqw.class);
        zzc = zzps.zza(new zzqv(), zzqp.class, zzcc.class);
        zzd = zzod.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", zzcc.class, zzwx.zzb.zzb, zzsw.zzf());
    }

    public static /* synthetic */ zzcc zza(zzqp r12) {
        zza((zzqu) ((zzrn) r12.zza()));
        return zzaag.zza(r12);
    }

    public static /* synthetic */ zzqw zzb(zzqp r12) {
        zza((zzqu) ((zzrn) r12.zza()));
        return zzsh.zza(r12);
    }

    public static /* synthetic */ zzqp zza(zzqu r12, Integer r22) {
        zza(r12);
        return zzqp.zzc().zza(r12).zza(zzaal.zza(r12.zzc())).zza(r22).zza();
    }

    public static void zza(boolean r32) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzrz.zza();
        zzop.zza().zza(zza, zzqu.class);
        zzpa.zza().zza(zzb);
        zzpa.zza().zza(zzc);
        zzox r33 = zzox.zza();
        HashMap r02 = new HashMap();
        zzqu r12 = zzrt.zzc;
        r02.put("AES_CMAC", r12);
        r02.put("AES256_CMAC", r12);
        r02.put("AES256_CMAC_RAW", zzqu.zzd().zza(32).zzb(16).zza(zzqu.zza.zzd).zza());
        r33.zza(Collections.unmodifiableMap(r02));
        zznq.zza().zza(zzd, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
    }

    private static void zza(zzqu r12) {
        if (r12.zzc() != 32) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
    }
}
