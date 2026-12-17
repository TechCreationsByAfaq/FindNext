package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import f5.f;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: classes.dex */
public final class zzyy implements zzba {
    private static final zziv.zza zza = null;
    private final SecretKey zzb;
    private final byte[] zzc;

    static {
        zza = zziv.zza.zzb;
    }

    private zzyy(byte[] r22, zzaaj r32) {
        if (zza.zza() == false) goto L7;
        this.zzb = zzgr.zzb(r22);
        this.zzc = r32.zzb();
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static zzba zza(zzds r32) {
        if (((zzdx) ((zzcy) r32.zza())).zzb() != 12) goto L11;
        if (((zzdx) ((zzcy) r32.zza())).zzd() != 16) goto L9;
        return new zzyy(r32.zzf().zza(zzbf.zza()), r32.zzd());
    L9:
        throw new GeneralSecurityException(f.q(((zzdx) ((zzcy) r32.zza())).zzd(), "Expected tag Size 16, got "));
    L11:
        throw new GeneralSecurityException(f.q(((zzdx) ((zzcy) r32.zza())).zzb(), "Expected IV Size 12, got "));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r10, byte[] r11) {
        if (r10 == null) goto L18;
        byte[] r12 = zzqd.zza(12);
        AlgorithmParameterSpec r22 = zzgr.zza(r12);
        Cipher r32 = zzgr.zza();
        r32.init(1, this.zzb, r22);
        if (r11 != null) goto L6;
    L8:
        int r112 = r32.getOutputSize(r10.length);
        byte[] r23 = this.zzc;
        if (r112 > (2147483635 - r23.length)) goto L16;
        byte[] r24 = Arrays.copyOf(r23, (r23.length + 12) + r112);
        System.arraycopy(r12, 0, r24, this.zzc.length, 12);
        if (r32.doFinal(r10, 0, r10.length, r24, this.zzc.length + 12) != r112) goto L14;
        return r24;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r11.length == 0) goto L8;
        r32.updateAAD(r11);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r02 = r6.length;
        byte[] r12 = this.zzc;
        if (r02 < (r12.length + 28)) goto L17;
        if (zzqn.zza(r12, r6) == false) goto L15;
        AlgorithmParameterSpec r03 = zzgr.zza(r6, this.zzc.length, 12);
        Cipher r22 = zzgr.zza();
        r22.init(2, this.zzb, r03);
        if (r7 != null) goto L10;
    L12:
        byte[] r72 = this.zzc;
        return r22.doFinal(r6, r72.length + 12, (r6.length - r72.length) - 12);
    L10:
        if (r7.length == 0) goto L12;
        r22.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
