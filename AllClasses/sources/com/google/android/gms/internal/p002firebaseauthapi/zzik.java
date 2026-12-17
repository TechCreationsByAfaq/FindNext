package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzik implements zzba {
    private static final zziv.zza zza = null;
    private final byte[] zzb;
    private final byte[] zzc;

    static {
        zza = zziv.zza.zza;
    }

    private zzik(byte[] r32, byte[] r42) {
        if (zza.zza() == false) goto L15;
        if (zza() == false) goto L13;
        if (r32.length != 32) goto L11;
        this.zzb = r32;
        this.zzc = r42;
        return;
    L11:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L13:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    L15:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static zzba zza(zzgb r32) {
        return new zzik(r32.zze().zza(zzbf.zza()), r32.zzd().zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r12, byte[] r13) {
        if (r12 == null) goto L18;
        byte[] r14 = zzqd.zza(24);
        SecretKeySpec r32 = new SecretKeySpec(zzhp.zza(this.zzb, r14), "ChaCha20");
        IvParameterSpec r22 = new IvParameterSpec(zza(r14));
        Cipher r52 = zzhh.zza();
        r52.init(1, r32, r22);
        if (r13 != null) goto L6;
    L8:
        int r132 = r52.getOutputSize(r12.length);
        byte[] r23 = this.zzc;
        if (r132 > (2147483623 - r23.length)) goto L16;
        byte[] r24 = Arrays.copyOf(r23, (r23.length + 24) + r132);
        System.arraycopy(r14, 0, r24, this.zzc.length, 24);
        if (r52.doFinal(r12, 0, r12.length, r24, this.zzc.length + 24) != r132) goto L14;
        return r24;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r13.length == 0) goto L8;
        r52.updateAAD(r13);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }

    public static boolean zza() {
        if (zzhh.zza() == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r02 = r6.length;
        byte[] r12 = this.zzc;
        if (r02 < (r12.length + 40)) goto L17;
        if (zzqn.zza(r12, r6) == false) goto L15;
        byte[] r13 = new byte[24];
        System.arraycopy(r6, this.zzc.length, r13, 0, 24);
        SecretKeySpec r32 = new SecretKeySpec(zzhp.zza(this.zzb, r13), "ChaCha20");
        IvParameterSpec r22 = new IvParameterSpec(zza(r13));
        Cipher r14 = zzhh.zza();
        r14.init(2, r32, r22);
        if (r7 != null) goto L10;
    L12:
        byte[] r72 = this.zzc;
        return r14.doFinal(r6, r72.length + 24, (r6.length - r72.length) - 24);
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

    private static byte[] zza(byte[] r42) {
        byte[] r02 = new byte[12];
        System.arraycopy(r42, 16, r02, 4, 8);
        return r02;
    }
}
