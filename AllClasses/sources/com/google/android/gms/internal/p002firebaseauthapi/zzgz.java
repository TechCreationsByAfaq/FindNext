package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzgz implements zzba {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private static final byte[] zzd = null;
    private static final byte[] zze = null;
    private final zzhc<Cipher> zzf;
    private final SecretKey zzg;
    private final byte[] zzh;

    static {
        zza = zzzx.zza("7a806c");
        zzb = zzzx.zza("46bb91c3c5");
        zzc = zzzx.zza("36864200e0eaf5284d884a0e77d31646");
        zzd = zzzx.zza("bae8e37fc83441b16034566b");
        zze = zzzx.zza("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    }

    private zzgz(byte[] r22, byte[] r32, zzhc<Cipher> r42) {
        this.zzh = r32;
        zzaai.zza(r22.length);
        this.zzg = new SecretKeySpec(r22, "AES");
        this.zzf = r42;
    }

    public static zzba zza(zzdz r32, zzhc<Cipher> r42) {
        if (zza(r42.zza()) == false) goto L7;
        return new zzgz(r32.zzf().zza(zzbf.zza()), r32.zzd().zzb(), r42);
    L7:
        throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r8, byte[] r9) {
        Cipher r12 = this.zzf.zza();
        int r02 = r8.length;
        byte[] r22 = this.zzh;
        if (r02 > (2147483619 - r22.length)) goto L15;
        byte[] r03 = Arrays.copyOf(r22, ((r22.length + 12) + r8.length) + 16);
        byte[] r23 = zzqd.zza(12);
        System.arraycopy(r23, 0, r03, this.zzh.length, 12);
        AlgorithmParameterSpec r24 = zza(r23, 0, r23.length);
        r12.init(1, this.zzg, r24);
        if (r9 != null) goto L7;
    L9:
        int r92 = r12.doFinal(r8, 0, r8.length, r03, this.zzh.length + 12);
        if (r92 != (r8.length + 16)) goto L13;
        return r03;
    L13:
        throw new GeneralSecurityException(AbstractC0028w.o("encryption failed; AES-GCM-SIV tag must be 16 bytes, but got only ", r92 - r8.length, " bytes"));
    L7:
        if (r9.length == 0) goto L9;
        r12.updateAAD(r9);
        goto L9
    L15:
        throw new GeneralSecurityException("plaintext too long");
    }

    private static AlgorithmParameterSpec zza(byte[] r22, int r32, int r42) {
        return new GCMParameterSpec(128, r22, r32, r42);
    }

    public static boolean zza(Cipher r52) {
        byte[] r12 = zzd;     // Catch: GeneralSecurityException -> L5
        AlgorithmParameterSpec r13 = zza(r12, 0, r12.length);     // Catch: GeneralSecurityException -> L5
        r52.init(2, new SecretKeySpec(zzc, "AES"), r13);     // Catch: GeneralSecurityException -> L5
        r52.updateAAD(zzb);     // Catch: GeneralSecurityException -> L5
        byte[] r14 = zze;     // Catch: GeneralSecurityException -> L5
        return MessageDigest.isEqual(r52.doFinal(r14, 0, r14.length), zza);
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        int r02 = r6.length;
        byte[] r12 = this.zzh;
        if (r02 < (r12.length + 28)) goto L16;
        if (zzqn.zza(r12, r6) == false) goto L14;
        Cipher r03 = this.zzf.zza();
        AlgorithmParameterSpec r13 = zza(r6, this.zzh.length, 12);
        r03.init(2, this.zzg, r13);
        if (r7 != null) goto L9;
    L11:
        byte[] r72 = this.zzh;
        return r03.doFinal(r6, r72.length + 12, (r6.length - r72.length) - 12);
    L9:
        if (r7.length == 0) goto L11;
        r03.updateAAD(r7);
        goto L11
    L14:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L16:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
