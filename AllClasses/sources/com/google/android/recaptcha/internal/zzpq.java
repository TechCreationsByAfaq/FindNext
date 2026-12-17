package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzpq extends zzpr {
    public zzpq(Unsafe r12) {
        super(r12);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final double zza(Object r22, long r32) {
        return Double.longBitsToDouble(this.zza.getLong(r22, r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final float zzb(Object r22, long r32) {
        return Float.intBitsToFloat(this.zza.getInt(r22, r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzc(Object r22, long r32, boolean r52) {
        if (zzps.zzb == false) goto L6;
        zzps.zzi(r22, r32, r52);
        return;
    L6:
        zzps.zzj(r22, r32, r52);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzd(Object r22, long r32, byte r52) {
        if (zzps.zzb == false) goto L6;
        zzps.zzk(r22, r32, r52);
        return;
    L6:
        zzps.zzl(r22, r32, r52);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zze(Object r7, long r8, double r10) {
        long r42 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzf(Object r22, long r32, float r52) {
        int r53 = Float.floatToIntBits(r52);
        this.zza.putInt(r22, r32, r53);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final boolean zzg(Object r22, long r32) {
        if (zzps.zzb == false) goto L7;
        return zzps.zzt(r22, r32);
    L7:
        return zzps.zzu(r22, r32);
    }
}
