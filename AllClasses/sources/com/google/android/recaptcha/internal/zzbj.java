package com.google.android.recaptcha.internal;

import K2.h;
import K5.f;

/* loaded from: classes.dex */
public final class zzbj implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public zzbj() {
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r12) {
        return zza((zzbj) r12);
    }

    public final String toString() {
        return "avgExecutionTime: " + f.v0(10, String.valueOf(this.zzb / this.zza)) + " us| maxExecutionTime: " + f.v0(10, String.valueOf(this.zzc)) + " us| totalTime: " + f.v0(10, String.valueOf(this.zzb)) + " us| #Usages: " + f.v0(5, String.valueOf(this.zza));
    }

    public final int zza(zzbj r42) {
        return h.o(Long.valueOf(this.zzb), Long.valueOf(r42.zzb));
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long r12) {
        this.zzc = r12;
    }

    public final void zzf(long r12) {
        this.zzb = r12;
    }

    public final void zzg(int r12) {
        this.zza = r12;
    }
}
