package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class zzhv {
    private static final zzhu zza = null;
    private final zzhu zzb;
    private long zzc;

    static {
        long r02 = (long) Math.pow(2.0d, 32.0d);
        long r32 = r02 ^ 20919936621L;
        zza = new zzhu(11, r32, (long) Math.pow(2.0d, 48.0d));
    }

    public zzhv(long r12, long r32, zzhu r52) {
        this.zzb = r52;
        this.zzc = Math.abs(r12);
    }

    public static final /* synthetic */ zzhu zzb() {
        return zza;
    }

    public final long zza() {
        zzhu r02 = this.zzb;
        long r12 = r02.zzb();
        long r32 = this.zzc;
        long r52 = r02.zza();
        long r03 = (BigInteger.valueOf(r12).multiply(BigInteger.valueOf(r32)).mod(BigInteger.valueOf(r52)).longValue() + 11) % this.zzb.zza();
        this.zzc = r03;
        return r03 % 255;
    }
}
