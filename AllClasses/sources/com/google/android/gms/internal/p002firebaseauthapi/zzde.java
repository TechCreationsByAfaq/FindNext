package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdi;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzde {
    private static final zzps<zzdd, zzba> zza = null;
    private static final zzbh<zzba> zzb = null;
    private static final zzot<zzdi> zzc = null;
    private static final zzor<zzdi> zzd = null;
    private static final zziv.zza zze = null;

    static {
        zza = zzps.zza(new zzdh(), zzdd.class, zzba.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzba.class, zzwx.zzb.zzb, zztf.zzf());
        zzc = new zzdg();
        zzd = new zzdj();
        zze = zziv.zza.zzb;
    }

    public static zzdd zza(zzdi r22, Integer r32) {
        if (r22.zzb() == 16) goto L10;
        if (r22.zzb() == 32) goto L10;
        throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
    L10:
        return zzdd.zze().zza(r22).zza(r32).zza(zzaal.zza(r22.zzb())).zzb(zzaal.zza(r22.zzc())).zza();
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    public static void zza(boolean r8) {
        zziv.zza r82 = zze;
        if (r82.zza() == false) goto L7;
        zzgg.zza();
        zzpa.zza().zza(zza);
        zzox r02 = zzox.zza();
        HashMap r12 = new HashMap();
        r12.put("AES128_CTR_HMAC_SHA256", zzfm.zze);
        zzdi.zzb r22 = zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16);
        zzdi.zza r52 = zzdi.zza.zzc;
        zzdi.zzb r23 = r22.zza(r52);
        zzdi.zzc r6 = zzdi.zzc.zzc;
        r12.put("AES128_CTR_HMAC_SHA256_RAW", r23.zza(r6).zza());
        r12.put("AES256_CTR_HMAC_SHA256", zzfm.zzf);
        r12.put("AES256_CTR_HMAC_SHA256_RAW", zzdi.zzf().zza(32).zzb(32).zzd(32).zzc(16).zza(r52).zza(r6).zza());
        r02.zza(Collections.unmodifiableMap(r12));
        zzou.zza().zza(zzc, zzdi.class);
        zzop.zza().zza(zzd, zzdi.class);
        zznq.zza().zza(zzb, r82, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
