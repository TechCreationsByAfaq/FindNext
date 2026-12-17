package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzmg {
    private static final zzps<zzki, zzbd> zza = null;
    private static final zzps<zzkq, zzbg> zzb = null;
    private static final zzcd<zzbd> zzc = null;
    private static final zzbh<zzbg> zzd = null;
    private static final zzor<zzkg> zze = null;

    static {
        zza = zzps.zza(new zzmj(), zzki.class, zzbd.class);
        zzb = zzps.zza(new zzmi(), zzkq.class, zzbg.class);
        zzc = zzod.zza("type.googleapis.com/google.crypto.tink.HpkePrivateKey", zzbd.class, zzwr.zzf());
        zzd = zzod.zza("type.googleapis.com/google.crypto.tink.HpkePublicKey", zzbg.class, zzwx.zzb.zzd, zzwu.zzg());
        zze = new zzml();
    }

    public static /* synthetic */ zzki zza(zzkg r9, Integer r10) {
        if (r9.zze().equals(zzkg.zzf.zzd) == false) goto L6;
        byte[] r02 = zzaah.zza();
        zzaal r12 = zzaal.zza(r02, zzbf.zza());
        zzaaj r03 = zzaaj.zza(zzaah.zza(r02));
    L35:
        return zzki.zza(zzkq.zza(r9, r03, r10), r12);
    L6:
        if (r9.zze().equals(zzkg.zzf.zza) == false) goto L8;
    L14:
        zzzi r04 = zzmk.zzc(r9.zze());
        KeyPair r13 = zzzf.zza(zzzf.zza(r04));
        zzzh r22 = zzzh.zza;
        ECPoint r32 = ((ECPublicKey) r13.getPublic()).getW();
        EllipticCurve r05 = zzzf.zza(r04).getCurve();
        zznj.zza(r32, r05);
        int r06 = zzzf.zza(r05);
        int r42 = r22.ordinal();
        if (r42 == 0) goto L32;
        int r7 = 2;
        if (r42 == 1) goto L28;
        if (r42 != 2) goto L27;
        int r23 = r06 * 2;
        byte[] r43 = new byte[r23];
        byte[] r52 = zzne.zza(r32.getAffineX());
        if (r52.length <= r06) goto L22;
        r52 = Arrays.copyOfRange(r52, r52.length - r06, r52.length);
    L22:
        byte[] r33 = zzne.zza(r32.getAffineY());
        if (r33.length <= r06) goto L25;
        r33 = Arrays.copyOfRange(r33, r33.length - r06, r33.length);
    L25:
        System.arraycopy(r33, 0, r43, r23 - r33.length, r33.length);
        System.arraycopy(r52, 0, r43, r06 - r52.length, r52.length);
    L33:
        r03 = zzaaj.zza(r43);
        r12 = zzaal.zza(zzne.zza(((ECPrivateKey) r13.getPrivate()).getS(), zzmk.zza(r9.zze())), zzbf.zza());
        goto L35
    L27:
        throw new GeneralSecurityException("invalid format:".concat(String.valueOf(r22)));
    L28:
        int r07 = r06 + 1;
        r43 = new byte[r07];
        byte[] r24 = zzne.zza(r32.getAffineX());
        System.arraycopy(r24, 0, r43, r07 - r24.length, r24.length);
        if (r32.getAffineY().testBit(0) == false) goto L31;
        r7 = 3;
    L31:
        r43[0] = (byte) r7;
        goto L33
    L32:
        int r25 = (r06 * 2) + 1;
        r43 = new byte[r25];
        byte[] r72 = zzne.zza(r32.getAffineX());
        byte[] r34 = zzne.zza(r32.getAffineY());
        System.arraycopy(r34, 0, r43, r25 - r34.length, r34.length);
        System.arraycopy(r72, 0, r43, (r06 + 1) - r72.length, r72.length);
        r43[0] = 4;
        goto L33
    L8:
        if (r9.zze().equals(zzkg.zzf.zzb) == true) goto L14;
        if (r9.zze().equals(zzkg.zzf.zzc) == true) goto L14;
        throw new GeneralSecurityException("Unknown KEM ID");
    }

    public static void zza(boolean r10) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzkl.zza();
        zzox r102 = zzox.zza();
        HashMap r02 = new HashMap();
        zzkg.zzd r12 = zzkg.zzc();
        zzkg.zze r22 = zzkg.zze.zza;
        zzkg.zzd r13 = r12.zza(r22);
        zzkg.zzf r32 = zzkg.zzf.zzd;
        zzkg.zzd r14 = r13.zza(r32);
        zzkg.zzc r42 = zzkg.zzc.zza;
        zzkg.zzd r15 = r14.zza(r42);
        zzkg.zzb r52 = zzkg.zzb.zza;
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", r15.zza(r52).zza());
        zzkg.zzd r16 = zzkg.zzc();
        zzkg.zze r6 = zzkg.zze.zzc;
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", r16.zza(r6).zza(r32).zza(r42).zza(r52).zza());
        zzkg.zzd r17 = zzkg.zzc().zza(r22).zza(r32).zza(r42);
        zzkg.zzb r7 = zzkg.zzb.zzb;
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", r17.zza(r7).zza());
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzkg.zzc().zza(r6).zza(r32).zza(r42).zza(r7).zza());
        zzkg.zzd r18 = zzkg.zzc().zza(r22).zza(r32).zza(r42);
        zzkg.zzb r8 = zzkg.zzb.zzc;
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", r18.zza(r8).zza());
        r02.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", zzkg.zzc().zza(r6).zza(r32).zza(r42).zza(r8).zza());
        zzkg.zzd r19 = zzkg.zzc().zza(r22);
        zzkg.zzf r33 = zzkg.zzf.zza;
        r02.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", r19.zza(r33).zza(r42).zza(r52).zza());
        r02.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", zzkg.zzc().zza(r6).zza(r33).zza(r42).zza(r52).zza());
        r02.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", zzkg.zzc().zza(r22).zza(r33).zza(r42).zza(r7).zza());
        r02.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzkg.zzc().zza(r6).zza(r33).zza(r42).zza(r7).zza());
        zzkg.zzd r110 = zzkg.zzc().zza(r22);
        zzkg.zzf r34 = zzkg.zzf.zzb;
        zzkg.zzd r111 = r110.zza(r34);
        zzkg.zzc r43 = zzkg.zzc.zzb;
        r02.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", r111.zza(r43).zza(r52).zza());
        r02.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", zzkg.zzc().zza(r6).zza(r34).zza(r43).zza(r52).zza());
        r02.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", zzkg.zzc().zza(r22).zza(r34).zza(r43).zza(r7).zza());
        r02.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", zzkg.zzc().zza(r6).zza(r34).zza(r43).zza(r7).zza());
        zzkg.zzd r112 = zzkg.zzc().zza(r22);
        zzkg.zzf r35 = zzkg.zzf.zzc;
        zzkg.zzd r113 = r112.zza(r35);
        zzkg.zzc r44 = zzkg.zzc.zzc;
        r02.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", r113.zza(r44).zza(r52).zza());
        r02.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", zzkg.zzc().zza(r6).zza(r35).zza(r44).zza(r52).zza());
        r02.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", zzkg.zzc().zza(r22).zza(r35).zza(r44).zza(r7).zza());
        r02.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", zzkg.zzc().zza(r6).zza(r35).zza(r44).zza(r7).zza());
        r102.zza(Collections.unmodifiableMap(r02));
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
        zzop.zza().zza(zze, zzkg.class);
        zznq.zza().zza(zzc, true);
        zznq.zza().zza(zzd, false);
        return;
    L7:
        throw new GeneralSecurityException("Registering HPKE Hybrid Encryption is not supported in FIPS mode");
    }
}
