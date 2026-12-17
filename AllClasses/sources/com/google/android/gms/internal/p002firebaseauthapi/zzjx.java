package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdi;
import com.google.android.gms.internal.p002firebaseauthapi.zzdx;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzkb;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzjx {
    private static final zzps<zzke, zzbd> zza = null;
    private static final zzps<zzkh, zzbg> zzb = null;
    private static final zzcd<zzbd> zzc = null;
    private static final zzbh<zzbg> zzd = null;
    private static final zzor<zzkb> zze = null;

    static {
        zza = zzps.zza(new zzka(), zzke.class, zzbd.class);
        zzb = zzps.zza(new zzjz(), zzkh.class, zzbg.class);
        zzc = zzod.zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzbd.class, zzvn.zzf());
        zzd = zzod.zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zzbg.class, zzwx.zzb.zzd, zzvq.zzh());
        zze = new zzkc();
    }

    public static /* synthetic */ zzke zza(zzkb r22, Integer r32) {
        zzkb.zzc r02 = r22.zzd();
        if (r02 != zzkb.zzc.zza) goto L6;
        ECParameterSpec r03 = zznj.zza;
    L11:
        KeyPair r04 = zzzf.zza(r03);
        ECPublicKey r12 = (ECPublicKey) r04.getPublic();
        ECPrivateKey r05 = (ECPrivateKey) r04.getPrivate();
        return zzke.zza(zzkh.zza(r22, r12.getW(), r32), zzaam.zza(r05.getS(), zzbf.zza()));
    L6:
        if (r02 != zzkb.zzc.zzb) goto L9;
        r03 = zznj.zzb;
        goto L11
    L9:
        if (r02 != zzkb.zzc.zzc) goto L14;
        r03 = zznj.zzc;
        goto L11
    L14:
        throw new GeneralSecurityException("Unsupported curve type: ".concat(String.valueOf(r02)));
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    public static void zza(boolean r13) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzlq.zza();
        zzox r132 = zzox.zza();
        HashMap r02 = new HashMap();
        zzkb.zza r12 = zzkb.zzc();
        zzkb.zzc r22 = zzkb.zzc.zza;
        zzkb.zza r14 = r12.zza(r22);
        zzkb.zzb r32 = zzkb.zzb.zzc;
        zzkb.zza r15 = r14.zza(r32);
        zzkb.zze r42 = zzkb.zze.zzb;
        zzkb.zza r16 = r15.zza(r42);
        zzkb.zzd r52 = zzkb.zzd.zza;
        zzkb.zza r17 = r16.zza(r52);
        zzdx.zzb r6 = zzdx.zze().zza(12).zzb(16).zzc(16);
        zzdx.zza r9 = zzdx.zza.zzc;
        r02.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", r17.zza(r6.zza(r9).zza()).zza());
        zzkb.zza r18 = zzkb.zzc().zza(r22).zza(r32).zza(r42);
        zzkb.zzd r62 = zzkb.zzd.zzc;
        r02.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", r18.zza(r62).zza(zzdx.zze().zza(12).zzb(16).zzc(16).zza(r9).zza()).zza());
        zzkb.zza r19 = zzkb.zzc().zza(r22).zza(r32);
        zzkb.zze r10 = zzkb.zze.zza;
        r02.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", r19.zza(r10).zza(r52).zza(zzdx.zze().zza(12).zzb(16).zzc(16).zza(r9).zza()).zza());
        r02.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzkb.zzc().zza(r22).zza(r32).zza(r10).zza(r62).zza(zzdx.zze().zza(12).zzb(16).zzc(16).zza(r9).zza()).zza());
        r02.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", zzkb.zzc().zza(r22).zza(r32).zza(r10).zza(r62).zza(zzdx.zze().zza(12).zzb(16).zzc(16).zza(r9).zza()).zza());
        zzkb.zza r110 = zzkb.zzc().zza(r22).zza(r32).zza(r42).zza(r52);
        zzdi.zzb r7 = zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16);
        zzdi.zza r11 = zzdi.zza.zzc;
        zzdi.zzb r72 = r7.zza(r11);
        zzdi.zzc r122 = zzdi.zzc.zzc;
        r02.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", r110.zza(r72.zza(r122).zza()).zza());
        r02.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzkb.zzc().zza(r22).zza(r32).zza(r42).zza(r62).zza(zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16).zza(r11).zza(r122).zza()).zza());
        r02.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzkb.zzc().zza(r22).zza(r32).zza(r10).zza(r52).zza(zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16).zza(r11).zza(r122).zza()).zza());
        r02.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzkb.zzc().zza(r22).zza(r32).zza(r10).zza(r62).zza(zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16).zza(r11).zza(r122).zza()).zza());
        r132.zza(Collections.unmodifiableMap(r02));
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
        zzop.zza().zza(zze, zzkb.class);
        zznq.zza().zza(zzc, true);
        zznq.zza().zza(zzd, false);
        return;
    L7:
        throw new GeneralSecurityException("Registering ECIES Hybrid Encryption is not supported in FIPS mode");
    }
}
