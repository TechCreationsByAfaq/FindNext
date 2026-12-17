package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class zzaam {
    private final BigInteger zza;

    private zzaam(BigInteger r12) {
        this.zza = r12;
    }

    public static zzaam zza(BigInteger r02, zzch r12) {
        if (r12 == null) goto L6;
        return new zzaam(r02);
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }

    public final BigInteger zza(zzch r22) {
        if (r22 == null) goto L6;
        return this.zza;
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }
}
