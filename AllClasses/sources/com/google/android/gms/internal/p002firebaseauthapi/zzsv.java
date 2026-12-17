package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzsv implements zzsq {
    private static final zziv.zza zza = null;
    private static final ThreadLocal<Cipher> zzb = null;
    private final SecretKey zzc;
    private byte[] zzd;
    private byte[] zze;

    static {
        zza = zziv.zza.zza;
        zzb = new zzsu();
    }

    private zzsv(byte[] r32) {
        zzaai.zza(r32.length);
        SecretKeySpec r02 = new SecretKeySpec(r32, "AES");
        this.zzc = r02;
        Cipher r33 = zza();
        r33.init(1, r02);
        byte[] r34 = zzsf.zzb(r33.doFinal(new byte[16]));
        this.zzd = r34;
        this.zze = zzsf.zzb(r34);
    }

    public static zzsq zza(zzso r22) {
        return new zzsv(r22.zzd().zza(zzbf.zza()));
    }

    private static Cipher zza() {
        if (zza.zza() == false) goto L7;
        return zzb.get();
    L7:
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    private static void zza(byte[] r32, byte[] r42, int r52, byte[] r6) {
        int r02 = 0;
    L4:
        if (r02 >= 16) goto L6;
        r6[r02] = (byte) (r32[r02] ^ r42[r02 + r52]);
        r02 = r02 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzsq
    public final byte[] zza(byte[] r12, int r13) {
        if (r13 > 16) goto L29;
        Cipher r14 = zza();
        r14.init(1, this.zzc);
        int r22 = r12.length;
        if (r22 != 0) goto L7;
        int r23 = 1;
    L9:
        if ((r23 << 4) != r12.length) goto L11;
        byte[] r42 = zzyz.zza(r12, (r23 - 1) << 4, this.zzd, 0, 16);
    L12:
        byte[] r52 = new byte[16];
        byte[] r7 = new byte[16];
        int r8 = 0;
    L14:
        if (r8 >= (r23 - 1)) goto L20;
        zza(r52, r12, r8 << 4, r7);
        if (r14.doFinal(r7, 0, 16, r52) != 16) goto L19;
        r8 = r8 + 1;
        goto L14
    L19:
        throw new IllegalStateException("Cipher didn't write full block");
    L20:
        zza(r52, r42, 0, r7);
        if (r14.doFinal(r7, 0, 16, r52) != 16) goto L27;
        if (16 != r13) goto L25;
        return r52;
    L25:
        return Arrays.copyOf(r52, r13);
    L27:
        throw new IllegalStateException("Cipher didn't write full block");
    L11:
        r42 = zzyz.zza(zzsf.zza(Arrays.copyOfRange(r12, (r23 - 1) << 4, r12.length)), this.zze);
        goto L12
    L7:
        r23 = ((r22 - 1) / 16) + 1;
        goto L9
    L29:
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
