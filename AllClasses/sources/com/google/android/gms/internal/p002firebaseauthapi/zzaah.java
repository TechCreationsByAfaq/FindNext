package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.InvalidKeyException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzaah {
    public static byte[] zza(byte[] r32, byte[] r42) {
        if (r32.length != 32) goto L7;
        long[] r02 = new long[11];
        byte[] r33 = Arrays.copyOf(r32, 32);
        r33[0] = (byte) (r33[0] & 248);
        byte r22 = (byte) (r33[31] & 127);
        r33[31] = r22;
        r33[31] = (byte) (r22 | 64);
        zzng.zza(r02, r33, r42);
        return zznm.zzc(r02);
    L7:
        throw new InvalidKeyException("Private key must have 32 bytes.");
    }

    public static byte[] zza() {
        byte[] r02 = zzqd.zza(32);
        r02[0] = (byte) (r02[0] | 7);
        byte r22 = (byte) (r02[31] & 63);
        r02[31] = r22;
        r02[31] = (byte) (r22 | 128);
        return r02;
    }

    public static byte[] zza(byte[] r32) {
        if (r32.length != 32) goto L7;
        byte[] r02 = new byte[32];
        r02[0] = 9;
        return zza(r32, r02);
    L7:
        throw new InvalidKeyException("Private key must have 32 bytes.");
    }
}
