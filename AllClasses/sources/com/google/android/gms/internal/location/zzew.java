package com.google.android.gms.internal.location;

import java.util.List;

/* loaded from: classes.dex */
final class zzew extends zzex {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzex zzc;

    public zzew(zzex r12, int r22, int r32) {
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzer.zzc(r32, this.zzb, "index");
        return this.zzc.get(r32 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzex, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzh(r12, r22);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int zzd() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzex
    public final zzex zzh(int r32, int r42) {
        zzer.zze(r32, r42, this.zzb);
        int r02 = this.zza;
        return this.zzc.zzh(r32 + r02, r42 + r02);
    }
}
