package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;

/* loaded from: classes.dex */
final class zzni {
    static final zzni zza = null;
    BigInteger zzb;
    BigInteger zzc;
    BigInteger zzd;

    static {
        BigInteger r12 = BigInteger.ONE;
        zza = new zzni(r12, r12, BigInteger.ZERO);
    }

    public zzni(BigInteger r12, BigInteger r22, BigInteger r32) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
    }

    public final boolean zza() {
        return this.zzd.equals(BigInteger.ZERO);
    }
}
