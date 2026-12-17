package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzhf extends zzhh {
    public zzhf(Unsafe r12) {
        super(r12);
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final double zza(Object r12, long r22) {
        return Double.longBitsToDouble(zzj(r12, r22));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final float zzb(Object r12, long r22) {
        return Float.intBitsToFloat(zzi(r12, r22));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zzc(Object r22, long r32, boolean r52) {
        if (zzhi.zza == false) goto L6;
        zzhi.zzi(r22, r32, r52);
        return;
    L6:
        zzhi.zzj(r22, r32, r52);
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zzd(Object r7, long r8, double r10) {
        zzn(r7, r8, Double.doubleToLongBits(r10));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zze(Object r12, long r22, float r42) {
        zzm(r12, r22, Float.floatToIntBits(r42));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final boolean zzf(Object r22, long r32) {
        if (zzhi.zza == false) goto L7;
        return zzhi.zzq(r22, r32);
    L7:
        return zzhi.zzr(r22, r32);
    }
}
