package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzyz {
    public static final void zza(ByteBuffer r32, ByteBuffer r42, ByteBuffer r52, int r6) {
        if (r6 < 0) goto L14;
        if (r42.remaining() < r6) goto L14;
        if (r52.remaining() < r6) goto L14;
        if (r32.remaining() < r6) goto L14;
        int r02 = 0;
    L10:
        if (r02 >= r6) goto L12;
        r32.put((byte) (r42.get() ^ r52.get()));
        r02 = r02 + 1;
        goto L10
    L12:
        return;
    L14:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static byte[] zza(byte[]... r7) {
        int r02 = r7.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L9;
        byte[] r42 = r7[r22];
        if (r32 > (f.API_PRIORITY_OTHER - r42.length)) goto L8;
        r32 = r32 + r42.length;
        r22 = r22 + 1;
        goto L3
    L8:
        throw new GeneralSecurityException("exceeded size limit");
    L9:
        byte[] r03 = new byte[r32];
        int r23 = r7.length;
        int r33 = 0;
        int r43 = 0;
    L10:
        if (r33 >= r23) goto L12;
        byte[] r52 = r7[r33];
        System.arraycopy(r52, 0, r03, r43, r52.length);
        r43 = r43 + r52.length;
        r33 = r33 + 1;
        goto L10
    L12:
        return r03;
    }

    public static final byte[] zza(byte[] r22, byte[] r32) {
        if (r22.length != r32.length) goto L7;
        return zza(r22, 0, r32, 0, r22.length);
    L7:
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final byte[] zza(byte[] r32, int r42, byte[] r52, int r6, int r7) {
        if (r7 < 0) goto L12;
        if ((r32.length - r7) < r42) goto L12;
        if ((r52.length - r7) < 0) goto L12;
        byte[] r62 = new byte[r7];
        int r02 = 0;
    L8:
        if (r02 >= r7) goto L10;
        r62[r02] = (byte) (r32[r02 + r42] ^ r52[r02]);
        r02 = r02 + 1;
        goto L8
    L10:
        return r62;
    L12:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }
}
