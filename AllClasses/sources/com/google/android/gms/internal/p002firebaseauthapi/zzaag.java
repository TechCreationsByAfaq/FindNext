package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzqu;
import com.google.android.gms.internal.p002firebaseauthapi.zzrh;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzaag implements zzcc {
    private static final byte[] zza = null;
    private final zzsq zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    static {
        zza = new byte[]{0};
    }

    private zzaag(zzqp r32) {
        this.zzb = zzzz.zza(zzso.zza(zzsr.zza(((zzqu) ((zzrn) r32.zza())).zzc()), r32.zzf()));
        this.zzc = ((zzqu) ((zzrn) r32.zza())).zzb();
        this.zzd = r32.zze().zzb();
        if (((zzqu) ((zzrn) r32.zza())).zze().equals(zzqu.zza.zzc) == false) goto L6;
        byte[] r33 = zza;
        this.zze = Arrays.copyOf(r33, r33.length);
        return;
    L6:
        this.zze = new byte[0];
    }

    public static zzcc zza(zzqp r12) {
        return new zzaag(r12);
    }

    public static zzcc zza(zzra r12) {
        return new zzaag(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final void zza(byte[] r12, byte[] r22) {
        if (MessageDigest.isEqual(zza(r22), r12) == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final byte[] zza(byte[] r8) {
        byte[] r32 = this.zze;
        if (r32.length <= 0) goto L7;
        return zzyz.zza(new byte[][]{this.zzd, this.zzb.zza(zzyz.zza(new byte[][]{r8, r32}), this.zzc)});
    L7:
        return zzyz.zza(new byte[][]{this.zzd, this.zzb.zza(r8, this.zzc)});
    }

    private zzaag(zzra r7) {
        this.zzb = new zzaae("HMAC".concat(String.valueOf(((zzrh) ((zzrn) r7.zza())).zze())), new SecretKeySpec(r7.zzf().zza(zzbf.zza()), "HMAC"));
        this.zzc = ((zzrh) ((zzrn) r7.zza())).zzb();
        this.zzd = r7.zze().zzb();
        if (((zzrh) ((zzrn) r7.zza())).zzf().equals(zzrh.zzc.zzc) == false) goto L6;
        byte[] r72 = zza;
        this.zze = Arrays.copyOf(r72, r72.length);
        return;
    L6:
        this.zze = new byte[0];
    }

    public zzaag(zzsq r32, int r42) {
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        if (r42 < 10) goto L7;
        r32.zza(new byte[0], r42);
        return;
    L7:
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }
}
