package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkb;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzke extends zzlj {
    private final zzkh zza;
    private final zzaam zzb;
    private final zzaal zzc;

    private zzke(zzkh r12, zzaam r22, zzaal r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzkb) zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj, com.google.android.gms.internal.p002firebaseauthapi.zzce
    public final /* synthetic */ zzbi zzc() {
        return (zzkh) zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj
    public final /* synthetic */ zzlg zzd() {
        return (zzkb) ((zzlg) this.zza.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj
    public final /* synthetic */ zzli zze() {
        return this.zza;
    }

    public final zzaam zzf() {
        return this.zzb;
    }

    public final zzaal zzg() {
        return this.zzc;
    }

    public static zzke zza(zzkh r42, zzaal r52) {
        if (r42 == null) goto L21;
        if (r42.zze() == null) goto L19;
        if (r52 == null) goto L17;
        byte[] r02 = r52.zza(zzbf.zza());
        byte[] r12 = r42.zze().zzb();
        if (r02.length != 32) goto L15;
        if (Arrays.equals(zzaah.zza(r02), r12) == false) goto L13;
        return new zzke(r42, null, r52);
    L13:
        throw new GeneralSecurityException("Invalid private key for public key.");
    L15:
        throw new GeneralSecurityException("Private key bytes length for X25519 curve must be 32");
    L17:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
    L19:
        throw new GeneralSecurityException("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
    L21:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
    }

    public static zzke zza(zzkh r6, zzaam r7) {
        if (r6 == null) goto L23;
        if (r6.zzf() == null) goto L21;
        if (r7 == null) goto L19;
        BigInteger r02 = r7.zza(zzbf.zza());
        ECPoint r12 = r6.zzf();
        zzkb.zzc r22 = ((zzkb) ((zzlg) r6.zza())).zzd();
        BigInteger r32 = zza(r22).getOrder();
        if (r02.signum() <= 0) goto L17;
        if (r02.compareTo(r32) >= 0) goto L17;
        if (zznj.zza(r02, zza(r22)).equals(r12) == false) goto L15;
        return new zzke(r6, r7, null);
    L15:
        throw new GeneralSecurityException("Invalid private value");
    L17:
        throw new GeneralSecurityException("Invalid private value");
    L19:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
    L21:
        throw new GeneralSecurityException("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
    L23:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
    }

    private static ECParameterSpec zza(zzkb.zzc r22) {
        if (r22 != zzkb.zzc.zza) goto L7;
        return zznj.zza;
    L7:
        if (r22 != zzkb.zzc.zzb) goto L11;
        return zznj.zzb;
    L11:
        if (r22 != zzkb.zzc.zzc) goto L15;
        return zznj.zzc;
    L15:
        throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(r22)));
    }
}
