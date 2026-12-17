package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzalh {
    static final Charset zza = null;
    public static final byte[] zzb = null;

    static {
        Charset.forName("US-ASCII");
        zza = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r12 = new byte[0];
        zzb = r12;
        ByteBuffer.wrap(r12);
        zzakh.zza(r12, 0, r12.length, false);
    }

    public static int zza(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }

    public static int zza(boolean r02) {
        if (r02 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int zza(byte[] r22) {
        int r02 = r22.length;
        int r23 = zza(r02, r22, 0, r02);
        if (r23 != 0) goto L6;
        return 1;
    L6:
        return r23;
    }

    public static int zza(int r22, byte[] r32, int r42, int r52) {
        int r02 = r42;
    L4:
        if (r02 >= (r42 + r52)) goto L6;
        r22 = (r22 * 31) + r32[r02];
        r02 = r02 + 1;
        goto L4
    L6:
        return r22;
    }

    public static <T> T zza(T r02) {
        r02.getClass();
        return r02;
    }

    public static <T> T zza(T r02, String r12) {
        if (r02 == null) goto L5;
        return r02;
    L5:
        throw new NullPointerException(r12);
    }

    public static boolean zza(zzamm r02) {
        boolean r03 = r02 instanceof zzajn;
        return false;
    }
}
