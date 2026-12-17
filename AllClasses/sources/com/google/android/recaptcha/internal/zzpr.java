package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
abstract class zzpr {
    final Unsafe zza;

    public zzpr(Unsafe r12) {
        this.zza = r12;
    }

    public abstract double zza(Object r12, long r22);

    public abstract float zzb(Object r12, long r22);

    public abstract void zzc(Object r12, long r22, boolean r42);

    public abstract void zzd(Object r12, long r22, byte r42);

    public abstract void zze(Object r12, long r22, double r42);

    public abstract void zzf(Object r12, long r22, float r42);

    public abstract boolean zzg(Object r12, long r22);
}
