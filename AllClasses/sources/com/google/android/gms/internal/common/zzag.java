package com.google.android.gms.internal.common;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzag extends zzah {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzah zzc;

    public zzag(zzah r12, int r22, int r32) {
        Objects.requireNonNull(r12);
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzr.zzb(r32, this.zzb, "index");
        return this.zzc.get(r32 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzi(r12, r22);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzd() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzi(int r32, int r42) {
        zzr.zzd(r32, r42, this.zzb);
        int r02 = this.zza;
        return this.zzc.zzi(r32 + r02, r42 + r02);
    }
}
