package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzhh implements zzba {
    private static final zziv.zza zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private static final byte[] zzd = null;
    private static final ThreadLocal<Cipher> zze = null;
    private final SecretKey zzf;
    private final byte[] zzg;

    static {
        zza = zziv.zza.zza;
        zzb = zzzx.zza("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
        zzc = zzzx.zza("070000004041424344454647");
        zzd = zzzx.zza("a0784d7a4716f3feb4f64e7f4b39bf04");
        zze = new zzhk();
    }

    private zzhh(byte[] r32, byte[] r42) {
        if (zza.zza() == false) goto L15;
        if (zzb() == false) goto L13;
        if (r32.length != 32) goto L11;
        this.zzf = new SecretKeySpec(r32, "ChaCha20");
        this.zzg = r42;
        return;
    L11:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L13:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    L15:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static /* synthetic */ boolean zza(Cipher r02) {
        return zzb(r02);
    }

    public static boolean zzb() {
        if (zze.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static zzba zza(zzej r32) {
        return new zzhh(r32.zze().zza(zzbf.zza()), r32.zzd().zzb());
    }

    private static boolean zzb(Cipher r7) {
        IvParameterSpec r22 = new IvParameterSpec(zzc);     // Catch: GeneralSecurityException -> L11
        byte[] r42 = zzb;     // Catch: GeneralSecurityException -> L11
        r7.init(2, new SecretKeySpec(r42, "ChaCha20"), r22);     // Catch: GeneralSecurityException -> L11
        byte[] r32 = zzd;     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r32).length == 0) goto L6;
        return false;
    L6:
        r7.init(2, new SecretKeySpec(r42, "ChaCha20"), r22);     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r32).length == 0) goto L9;
        return false;
    L9:
        return true;
    L11:
        return false;
    }

    public static Cipher zza() {
        return zze.get();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r02 = r6.length;
        byte[] r12 = this.zzg;
        if (r02 < (r12.length + 28)) goto L17;
        if (zzqn.zza(r12, r6) == false) goto L15;
        byte[] r13 = new byte[12];
        System.arraycopy(r6, this.zzg.length, r13, 0, 12);
        IvParameterSpec r22 = new IvParameterSpec(r13);
        Cipher r14 = zze.get();
        r14.init(2, this.zzf, r22);
        if (r7 != null) goto L10;
    L12:
        byte[] r72 = this.zzg;
        return r14.doFinal(r6, r72.length + 12, (r6.length - r72.length) - 12);
    L10:
        if (r7.length == 0) goto L12;
        r14.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r11, byte[] r12) {
        if (r11 == null) goto L18;
        byte[] r13 = zzqd.zza(12);
        IvParameterSpec r22 = new IvParameterSpec(r13);
        Cipher r42 = zze.get();
        r42.init(1, this.zzf, r22);
        if (r12 != null) goto L6;
    L8:
        int r122 = r42.getOutputSize(r11.length);
        byte[] r23 = this.zzg;
        if (r122 > (2147483635 - r23.length)) goto L16;
        byte[] r24 = Arrays.copyOf(r23, (r23.length + 12) + r122);
        System.arraycopy(r13, 0, r24, this.zzg.length, 12);
        if (r42.doFinal(r11, 0, r11.length, r24, this.zzg.length + 12) != r122) goto L14;
        return r24;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r12.length == 0) goto L8;
        r42.updateAAD(r12);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }
}
