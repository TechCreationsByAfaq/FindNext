package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzmk {
    public static final byte[] zza = null;
    public static final byte[] zzb = null;
    public static final byte[] zzc = null;
    public static final byte[] zzd = null;
    public static final byte[] zze = null;
    public static final byte[] zzf = null;
    public static final byte[] zzg = null;
    public static final byte[] zzh = null;
    public static final byte[] zzi = null;
    public static final byte[] zzj = null;
    public static final byte[] zzk = null;
    public static final byte[] zzl = null;
    private static final byte[] zzm = null;
    private static final byte[] zzn = null;
    private static final byte[] zzo = null;

    static {
        zza = zza(1, 0);
        zza(1, 2);
        zzb = zza(2, 32);
        zzc = zza(2, 16);
        zzd = zza(2, 17);
        zze = zza(2, 18);
        zzf = zza(2, 1);
        zzg = zza(2, 2);
        zzh = zza(2, 3);
        zzi = zza(2, 1);
        zzj = zza(2, 2);
        zzk = zza(2, 3);
        zzl = new byte[0];
        Charset r02 = zzqn.zza;
        zzm = "KEM".getBytes(r02);
        zzn = "HPKE".getBytes(r02);
        zzo = "HPKE-v1".getBytes(r02);
    }

    public static int zza(zzkg.zzf r22) {
        if (r22 != zzkg.zzf.zzd) goto L6;
        return 32;
    L6:
        if (r22 != zzkg.zzf.zza) goto L9;
        return 32;
    L9:
        if (r22 != zzkg.zzf.zzb) goto L13;
        return 48;
    L13:
        if (r22 != zzkg.zzf.zzc) goto L17;
        return 66;
    L17:
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    public static int zzb(zzkg.zzf r12) {
        if (r12 != zzkg.zzf.zzd) goto L7;
        return 32;
    L7:
        if (r12 != zzkg.zzf.zza) goto L11;
        return 65;
    L11:
        if (r12 != zzkg.zzf.zzb) goto L15;
        return 97;
    L15:
        if (r12 != zzkg.zzf.zzc) goto L19;
        return 133;
    L19:
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    public static zzzi zzc(zzkg.zzf r12) {
        if (r12 != zzkg.zzf.zza) goto L7;
        return zzzi.zza;
    L7:
        if (r12 != zzkg.zzf.zzb) goto L11;
        return zzzi.zzb;
    L11:
        if (r12 != zzkg.zzf.zzc) goto L15;
        return zzzi.zzc;
    L15:
        throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
    }

    public static byte[] zza(byte[] r32, byte[] r42, byte[] r52) {
        return zzyz.zza(new byte[][]{zzn, r32, r42, r52});
    }

    private static byte[] zza(int r42, int r52) {
        if (r42 > 4) goto L17;
        if (r42 < 0) goto L17;
        if (r52 < 0) goto L15;
        if (r42 < 4) goto L9;
    L10:
        byte[] r02 = new byte[r42];
        int r22 = 0;
    L11:
        if (r22 >= r42) goto L13;
        r02[r22] = (byte) (r52 >> (((r42 - r22) - 1) * 8));
        r22 = r22 + 1;
        goto L11
    L13:
        return r02;
    L9:
        if (r52 < (1 << (r42 << 3))) goto L10;
    L15:
        throw new IllegalArgumentException("value too large");
    L17:
        throw new IllegalArgumentException("capacity must be between 0 and 4");
    }

    public static byte[] zza(byte[] r32) {
        return zzyz.zza(new byte[][]{zzm, r32});
    }

    public static byte[] zza(String r32, byte[] r42, byte[] r52) {
        return zzyz.zza(new byte[][]{zzo, r52, r32.getBytes(zzqn.zza), r42});
    }

    public static byte[] zza(String r32, byte[] r42, byte[] r52, int r6) {
        return zzyz.zza(new byte[][]{zza(2, r6), zzo, r52, r32.getBytes(zzqn.zza), r42});
    }
}
