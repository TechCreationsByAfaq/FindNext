package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzne {
    public static BigInteger zza(byte[] r22) {
        return new BigInteger(1, r22);
    }

    public static byte[] zza(BigInteger r22) {
        if (r22.signum() == (-1)) goto L7;
        return r22.toByteArray();
    L7:
        throw new IllegalArgumentException("n must not be negative");
    }

    public static byte[] zza(BigInteger r42, int r52) {
        if (r42.signum() == (-1)) goto L22;
        byte[] r43 = r42.toByteArray();
        if (r43.length != r52) goto L7;
        return r43;
    L7:
        int r12 = r52 + 1;
        if (r43.length > r12) goto L20;
        if (r43.length == r12) goto L12;
        byte[] r02 = new byte[r52];
        System.arraycopy(r43, 0, r02, r52 - r43.length, r43.length);
        return r02;
    L12:
        if (r43[0] != 0) goto L16;
        return Arrays.copyOfRange(r43, 1, r43.length);
    L16:
        throw new GeneralSecurityException("integer too large");
    L20:
        throw new GeneralSecurityException("integer too large");
    L22:
        throw new IllegalArgumentException("integer must be nonnegative");
    }
}
