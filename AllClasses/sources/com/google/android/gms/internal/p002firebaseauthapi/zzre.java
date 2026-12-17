package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzrh;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzre {
    private static final zzps<zzra, zzqw> zza = null;
    private static final zzps<zzra, zzcc> zzb = null;
    private static final zzbh<zzcc> zzc = null;
    private static final zzot<zzrh> zzd = null;
    private static final zzor<zzrh> zze = null;
    private static final zziv.zza zzf = null;

    static {
        zza = zzps.zza(new zzrd(), zzra.class, zzqw.class);
        zzb = zzps.zza(new zzrg(), zzra.class, zzcc.class);
        zzc = zzod.zza("type.googleapis.com/google.crypto.tink.HmacKey", zzcc.class, zzwx.zzb.zzb, zzwb.zzg());
        zzd = new zzrf();
        zze = new zzri();
        zzf = zziv.zza.zzb;
    }

    public static zzra zza(zzrh r12, Integer r22) {
        return zzra.zzc().zza(r12).zza(zzaal.zza(r12.zzc())).zza(r22).zza();
    }

    public static void zza(boolean r10) {
        zziv.zza r102 = zzf;
        if (r102.zza() == false) goto L7;
        zzsj.zza();
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
        zzox r02 = zzox.zza();
        HashMap r12 = new HashMap();
        r12.put("HMAC_SHA256_128BITTAG", zzrt.zza);
        zzrh.zzb r22 = zzrh.zzd().zza(32).zzb(16);
        zzrh.zzc r52 = zzrh.zzc.zzd;
        zzrh.zzb r23 = r22.zza(r52);
        zzrh.zza r6 = zzrh.zza.zzc;
        r12.put("HMAC_SHA256_128BITTAG_RAW", r23.zza(r6).zza());
        zzrh.zzb r24 = zzrh.zzd().zza(32).zzb(32);
        zzrh.zzc r7 = zzrh.zzc.zza;
        r12.put("HMAC_SHA256_256BITTAG", r24.zza(r7).zza(r6).zza());
        r12.put("HMAC_SHA256_256BITTAG_RAW", zzrh.zzd().zza(32).zzb(32).zza(r52).zza(r6).zza());
        zzrh.zzb r25 = zzrh.zzd().zza(64).zzb(16).zza(r7);
        zzrh.zza r8 = zzrh.zza.zze;
        r12.put("HMAC_SHA512_128BITTAG", r25.zza(r8).zza());
        r12.put("HMAC_SHA512_128BITTAG_RAW", zzrh.zzd().zza(64).zzb(16).zza(r52).zza(r8).zza());
        r12.put("HMAC_SHA512_256BITTAG", zzrh.zzd().zza(64).zzb(32).zza(r7).zza(r8).zza());
        r12.put("HMAC_SHA512_256BITTAG_RAW", zzrh.zzd().zza(64).zzb(32).zza(r52).zza(r8).zza());
        r12.put("HMAC_SHA512_512BITTAG", zzrt.zzb);
        r12.put("HMAC_SHA512_512BITTAG_RAW", zzrh.zzd().zza(64).zzb(64).zza(r52).zza(r8).zza());
        r02.zza(Collections.unmodifiableMap(r12));
        zzop.zza().zza(zze, zzrh.class);
        zzou.zza().zza(zzd, zzrh.class);
        zznq.zza().zza(zzc, r102, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
