package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzez {
    static final Charset zza = null;
    static final Charset zzb = null;
    static final Charset zzc = null;
    public static final byte[] zzd = null;
    public static final ByteBuffer zze = null;
    public static final zzei zzf = null;

    static {
        zza = Charset.forName("US-ASCII");
        zzb = Charset.forName("UTF-8");
        zzc = Charset.forName("ISO-8859-1");
        byte[] r22 = new byte[0];
        zzd = r22;
        zze = ByteBuffer.wrap(r22);
        zzeg r7 = new zzeg(r22, 0, 0, false, null);
        r7.zza(0);     // Catch: zzfa -> L6
        zzf = r7;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static int zza(boolean r02) {
        if (r02 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int zzb(byte[] r22) {
        int r02 = r22.length;
        int r23 = zzd(r02, r22, 0, r02);
        if (r23 != 0) goto L6;
        return 1;
    L6:
        return r23;
    }

    public static int zzc(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }

    public static int zzd(int r12, byte[] r22, int r32, int r42) {
        int r33 = 0;
    L3:
        if (r33 >= r42) goto L5;
        r12 = (r12 * 31) + r22[r33];
        r33 = r33 + 1;
        goto L3
    L5:
        return r12;
    }

    public static Object zze(Object r02) {
        r02.getClass();
        return r02;
    }

    public static Object zzf(Object r02, String r12) {
        if (r02 == null) goto L5;
        return r02;
    L5:
        throw new NullPointerException(r12);
    }

    public static Object zzg(Object r02, Object r12) {
        return ((zzfw) r02).zzd().zzc((zzfw) r12).zzg();
    }

    public static String zzh(byte[] r22) {
        return new String(r22, zzb);
    }

    public static boolean zzi(byte[] r02) {
        return zzhm.zzc(r02);
    }
}
