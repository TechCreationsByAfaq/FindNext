package com.google.android.recaptcha.internal;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class zzqc {
    protected static final Charset zza = null;
    protected int[] zzb;
    protected int[] zzc;
    private final int[] zzd;
    private byte[] zze;
    private byte[] zzf;
    private int zzg;

    static {
        zza = StandardCharsets.UTF_16;
    }

    public zzqc() {
        this.zzd = new int[]{511133343, 1277647508, 107287496, 338123662};
    }

    public static int zza(int r12, int r22) {
        if ((r12 % 2) != 0) goto L7;
        int r02 = (~r22) & r12;
        return ((~r12) & r22) | r02;
    L7:
        return (r12 | r22) - (r12 & r22);
    }

    public static String zze(String r42, byte[] r52, zzqd r6) {
        byte[] r43 = Base64.decode(r42, 0);
        byte[] r12 = new byte[12];
        int r22 = r43.length - 12;
        byte[] r32 = new byte[r22];
        System.arraycopy(r43, 0, r12, 0, 12);
        System.arraycopy(r43, 12, r32, 0, r22);
        return new String(new zzqc(r52, r12).zzd(r32), zza);
    }

    public static String zzf(String r32, byte[] r42, zzqd r52) {
        byte[] r02 = new byte[12];
        new SecureRandom().nextBytes(r02);
        byte[] r33 = new zzqc(r42, r02).zzd(r32.getBytes(zza));
        int r43 = r33.length;
        byte[] r12 = new byte[r43 + 12];
        System.arraycopy(r02, 0, r12, 0, 12);
        System.arraycopy(r33, 0, r12, 12, r43);
        return Base64.encodeToString(r12, 2);
    }

    private static final int zzg(byte[] r32, int r42) {
        int r02 = r32[r42] & 255;
        int r12 = r32[r42 + 1] & 255;
        int r22 = r32[r42 + 2] & 255;
        int r33 = r32[r42 + 3] & 255;
        int r34 = r33 << 24;
        return r34 | (((r12 << 8) | r02) | (r22 << 16));
    }

    public final void zzb(int r22, int r32, int r42, int r52) {
        zzc(r22, r32, r52, 16);
        zzc(r42, r52, r32, 12);
        zzc(r22, r32, r52, 8);
        zzc(r42, r52, r32, 7);
    }

    public final void zzc(int r32, int r42, int r52, int r6) {
        int[] r02 = this.zzb;
        int r12 = r02[r32] + r02[r42];
        r02[r32] = r12;
        int r33 = zza(r02[r52], r12);
        r02[r52] = r33;
        int r43 = r33 >>> (32 - r6);
        r02[r52] = (r33 << r6) | r43;
    }

    public final byte[] zzd(byte[] r17) {
        if (this.zzg != 1) goto L20;
        int r22 = r17.length;
        byte[] r42 = new byte[r22];
        int r6 = 0;
    L5:
        if (r22 <= 0) goto L18;
        int[] r7 = this.zzc;
        int[] r8 = this.zzb;
        int r9 = r7.length;
        System.arraycopy(r7, 0, r8, 0, 16);
        this.zzb[12] = this.zzg;
        int r72 = 0;
    L8:
        if (r72 >= 10) goto L10;
        zzb(0, 4, 8, 12);
        zzb(1, 5, 9, 13);
        zzb(2, 6, 10, 14);
        zzb(3, 7, 11, 15);
        zzb(0, 5, 10, 15);
        zzb(1, 6, 11, 12);
        zzb(2, 7, 8, 13);
        zzb(3, 4, 9, 14);
        r72 = r72 + 1;
        goto L8
    L10:
        byte[] r92 = new byte[64];
        int r11 = 0;
    L11:
        if (r11 >= 16) goto L13;
        int r12 = this.zzb[r11];
        int r13 = r11 * 4;
        r92[r13] = (byte) (r12 & 255);
        r92[r13 + 1] = (byte) ((r12 >> 8) & 255);
        r92[r13 + 2] = (byte) ((r12 >> 16) & 255);
        r92[r13 + 3] = (byte) ((r12 >> 24) & 255);
        r11 = r11 + 1;
        goto L11
    L13:
        int r82 = 0;
    L15:
        if (r82 >= Math.min(64, r22)) goto L17;
        int r10 = r6 + r82;
        r42[r10] = (byte) zza(r92[r82], r17[r10]);
        r82 = r82 + 1;
        goto L15
    L17:
        this.zzg++;
        r22 = r22 - 64;
        r6 = r6 + 64;
        goto L5
    L18:
        return r42;
    L20:
        throw new IllegalStateException();
    }

    public zzqc(byte[] r6, byte[] r7) {
        this.zzd = new int[]{511133343, 1277647508, 107287496, 338123662};
        if (r6.length != 32) goto L18;
        this.zze = r6;
        this.zzg = 1;
        this.zzf = r7;
        this.zzb = new int[16];
        int r02 = 0;
    L6:
        if (r02 >= 4) goto L8;
        this.zzb[r02] = zza(this.zzd[r02], 2131181306);
        r02 = r02 + 1;
        goto L6
    L8:
        int r03 = 4;
    L10:
        if (r03 >= 12) goto L12;
        this.zzb[r03] = zzg(this.zze, (r03 - 4) * 4);
        r03 = r03 + 1;
        goto L10
    L12:
        this.zzb[12] = this.zzg;
        int r04 = 13;
    L13:
        if (r04 >= 16) goto L15;
        this.zzb[r04] = zzg(this.zzf, (r04 - 13) * 4);
        r04 = r04 + 1;
        goto L13
    L15:
        int[] r05 = new int[16];
        this.zzc = r05;
        int[] r12 = this.zzb;
        int r22 = r12.length;
        System.arraycopy(r12, 0, r05, 0, 16);
        return;
    L18:
        throw new IllegalArgumentException();
    }
}
