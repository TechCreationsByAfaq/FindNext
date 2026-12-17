package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
abstract class zzhh {
    final Unsafe zza;

    public zzhh(Unsafe r12) {
        this.zza = r12;
    }

    public abstract double zza(Object r12, long r22);

    public abstract float zzb(Object r12, long r22);

    public abstract void zzc(Object r12, long r22, boolean r42);

    public abstract void zzd(Object r12, long r22, double r42);

    public abstract void zze(Object r12, long r22, float r42);

    public abstract boolean zzf(Object r12, long r22);

    public final int zzg(Class r22) {
        return this.zza.arrayBaseOffset(r22);
    }

    public final int zzh(Class r22) {
        return this.zza.arrayIndexScale(r22);
    }

    public final int zzi(Object r22, long r32) {
        return this.zza.getInt(r22, r32);
    }

    public final long zzj(Object r22, long r32) {
        return this.zza.getLong(r22, r32);
    }

    public final long zzk(Field r32) {
        return this.zza.objectFieldOffset(r32);
    }

    public final Object zzl(Object r22, long r32) {
        return this.zza.getObject(r22, r32);
    }

    public final void zzm(Object r22, long r32, int r52) {
        this.zza.putInt(r22, r32, r52);
    }

    public final void zzn(Object r7, long r8, long r10) {
        this.zza.putLong(r7, r8, r10);
    }

    public final void zzo(Object r22, long r32, Object r52) {
        this.zza.putObject(r22, r32, r52);
    }
}
