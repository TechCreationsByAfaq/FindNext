package com.google.android.recaptcha.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzkh {
    private static final zzkh zza = null;
    private static final zzkh zzb = null;

    static {
        zza = new zzke("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        zzb = new zzke("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        new zzkg("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new zzkg("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zzkd r02 = new zzkd("base16()", "0123456789ABCDEF".toCharArray());
        new zzkg(r02, null);
        char[] r12 = new char[512];
        int r42 = 0;
        if (zzkd.zze(r02).length != 16) goto L5;
        boolean r22 = true;
    L6:
        zzjf.zza(r22);
    L8:
        if (r42 >= 256) goto L10;
        r12[r42] = r02.zza(r42 >>> 4);
        r12[r42 | 256] = r02.zza(r42 & 15);
        r42 = r42 + 1;
        goto L8
    L10:
        return;
    L5:
        r22 = false;
        goto L6
    }

    public zzkh() {
    }

    public static zzkh zzg() {
        return zza;
    }

    public static zzkh zzh() {
        return zzb;
    }

    public abstract int zza(byte[] r12, CharSequence r22);

    public abstract void zzb(Appendable r12, byte[] r22, int r32, int r42);

    public abstract int zzc(int r12);

    public abstract int zzd(int r12);

    public CharSequence zze(CharSequence r12) {
        throw null;
    }

    public final String zzi(byte[] r32, int r42, int r52) {
        zzjf.zzd(0, r52, r32.length);
        StringBuilder r43 = new StringBuilder(zzd(r52));
        zzb(r43, r32, 0, r52);     // Catch: IOException -> L6
        return r43.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final byte[] zzj(CharSequence r42) {
        CharSequence r43 = zze(r42);     // Catch: zzkf -> L8
        int r02 = zzc(r43.length());     // Catch: zzkf -> L8
        byte[] r12 = new byte[r02];     // Catch: zzkf -> L8
        int r44 = zza(r12, r43);     // Catch: zzkf -> L8
        if (r44 == r02) goto L13;
        byte[] r03 = new byte[r44];     // Catch: zzkf -> L8
        System.arraycopy(r12, 0, r03, 0, r44);     // Catch: zzkf -> L8
        return r03;
    L13:
        return r12;
    L8:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
