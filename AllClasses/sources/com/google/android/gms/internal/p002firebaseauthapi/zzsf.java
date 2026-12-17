package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzsf {
    public static byte[] zza(byte[] r22) {
        if (r22.length >= 16) goto L7;
        byte[] r02 = Arrays.copyOf(r22, 16);
        r02[r22.length] = -128;
        return r02;
    L7:
        throw new IllegalArgumentException("x must be smaller than a block.");
    }

    public static byte[] zzb(byte[] r6) {
        if (r6.length != 16) goto L14;
        byte[] r02 = new byte[16];
        int r32 = 0;
    L6:
        if (r32 >= 16) goto L11;
        byte r52 = (byte) ((r6[r32] << 1) & 254);
        r02[r32] = r52;
        if (r32 >= 15) goto L10;
        r02[r32] = (byte) (((byte) ((r6[r32 + 1] >> 7) & 1)) | r52);
    L10:
        r32 = r32 + 1;
        goto L6
    L11:
        r02[15] = (byte) (((byte) ((r6[0] >> 7) & 135)) ^ r02[15]);
        return r02;
    L14:
        throw new IllegalArgumentException("value must be a block.");
    }
}
