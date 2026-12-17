package com.google.android.recaptcha.internal;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zznl {
    static final Charset zza = null;
    public static final byte[] zzb = null;

    static {
        Charset.forName("US-ASCII");
        zza = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r12 = new byte[0];
        zzb = r12;
        ByteBuffer.wrap(r12);
        zzli.zzH(r12, 0, 0, false);
    }

    public static int zza(boolean r02) {
        if (r02 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int zzb(int r12, byte[] r22, int r32, int r42) {
        int r33 = 0;
    L3:
        if (r33 >= r42) goto L5;
        r12 = (r12 * 31) + r22[r33];
        r33 = r33 + 1;
        goto L3
    L5:
        return r12;
    }

    public static Object zzc(Object r02, String r12) {
        if (r02 == null) goto L5;
        return r02;
    L5:
        throw new NullPointerException("messageType");
    }
}
