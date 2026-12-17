package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzmb {
    private static final byte[] zza = null;
    private final zzly zzb;
    private final BigInteger zzc;
    private final byte[] zzd;
    private final byte[] zze;
    private BigInteger zzf;

    static {
        zza = new byte[0];
    }

    private zzmb(byte[] r12, byte[] r22, byte[] r32, BigInteger r42, zzly r52) {
        this.zzd = r22;
        this.zze = r32;
        this.zzf = BigInteger.ZERO;
        this.zzc = r42;
        this.zzb = r52;
    }

    public static zzmb zza(byte[] r12, zzme r13, zzmf r14, zzmc r15, zzly r16, byte[] r17) {
        byte[] r02 = r14.zza(r12, r13);
        byte[] r8 = zzmk.zza(r14.zza(), r15.zzb(), r16.zzc());
        byte[] r18 = zzmk.zzl;
        byte[] r22 = zza;
        byte[] r9 = zzyz.zza(new byte[][]{zzmk.zza, r15.zza(r18, r22, "psk_id_hash", r8), r15.zza(r18, r17, "info_hash", r8)});
        byte[] r10 = r15.zza(r02, r22, "secret", r8);
        byte[] r11 = r15.zza(r10, r9, "key", r8, r16.zza());
        byte[] r32 = r15.zza(r10, r9, "base_nonce", r8, r16.zzb());
        r16.zzb();
        BigInteger r03 = BigInteger.ONE;
        return new zzmb(r12, r11, r32, r03.shiftLeft(96).subtract(r03), r16);
    }

    private final synchronized byte[] zza() {
        monitor-enter(this);
        byte[] r02 = zzyz.zza(this.zze, zzne.zza(this.zzf, this.zzb.zzb()));     // Catch: Throwable -> L8
        if (this.zzf.compareTo(this.zzc) >= 0) goto L11;
        this.zzf = this.zzf.add(BigInteger.ONE);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r02;
    L11:
        throw new GeneralSecurityException("message limit reached");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final byte[] zza(byte[] r7, int r8, byte[] r9) {
        byte[] r22 = zza();
        return this.zzb.zza(this.zzd, r22, r7, r8, r9);
    }
}
