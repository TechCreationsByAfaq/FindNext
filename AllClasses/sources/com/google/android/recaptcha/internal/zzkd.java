package com.google.android.recaptcha.internal;

import f5.f;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzkd {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    public zzkd(String r10, char[] r11) {
        byte[] r12 = new byte[128];
        Arrays.fill(r12, (byte) -1);
        int r42 = 0;
    L4:
        if (r42 >= r11.length) goto L14;
        char r52 = r11[r42];
        boolean r6 = true;
        if (r52 >= 128) goto L8;
        boolean r7 = true;
    L9:
        zzjf.zzc(r7, "Non-ASCII character: %s", r52);
        if (r12[r52] == (-1)) goto L13;
        r6 = false;
    L13:
        zzjf.zzc(r6, "Duplicate character: %s", r52);
        r12[r52] = (byte) r42;
        r42 = r42 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    L14:
        this(r10, r11, r12, false);
    }

    public static /* bridge */ /* synthetic */ char[] zze(zzkd r02) {
        return r02.zzf;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof zzkd) == false) goto L8;
        zzkd r33 = (zzkd) r32;
        boolean r02 = r33.zzi;
        if (Arrays.equals(this.zzf, r33.zzf) == false) goto L8;
        return true;
    L8:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + 1237;
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int r22) {
        return this.zzf[r22];
    }

    public final int zzb(char r52) {
        if (r52 > 127) goto L16;
        byte r22 = this.zzg[r52];
        if (r22 == (-1)) goto L7;
        return r22;
    L7:
        if (r52 <= ' ') goto L13;
        if (r52 == 127) goto L13;
        throw new zzkf("Unrecognized character: " + r52);
    L13:
        throw new zzkf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(r52))));
    L16:
        throw new zzkf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(r52))));
    }

    public final boolean zzc(int r32) {
        int r02 = this.zzc;
        return this.zzh[r32 % r02];
    }

    public final boolean zzd(char r22) {
        if (this.zzg[61] == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    private zzkd(String r42, char[] r52, byte[] r6, boolean r7) {
        this.zze = r42;
        r52.getClass();
        this.zzf = r52;
        int r43 = r52.length;     // Catch: ArithmeticException -> L10
        int r72 = zzkj.zzb(r43, RoundingMode.UNNECESSARY);     // Catch: ArithmeticException -> L10
        this.zzb = r72;     // Catch: ArithmeticException -> L10
        int r53 = Integer.numberOfTrailingZeros(r72);
        int r02 = 1 << (3 - r53);
        this.zzc = r02;
        this.zzd = r72 >> r53;
        this.zza = r43 - 1;
        this.zzg = r6;
        boolean[] r44 = new boolean[r02];
        int r62 = 0;
    L6:
        if (r62 >= this.zzd) goto L8;
        r44[zzkj.zza(r62 * 8, this.zzb, RoundingMode.CEILING)] = true;
        r62 = r62 + 1;
        goto L6
    L8:
        this.zzh = r44;
        this.zzi = false;
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException(f.q(r52.length, "Illegal alphabet length "), e);
    }
}
