package com.google.android.gms.internal.mlkit_common;

import java.util.List;

/* loaded from: classes.dex */
final class zzaq extends zzar {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzar zzc;

    public zzaq(zzar r12, int r22, int r32) {
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzaf.zza(r32, this.zzb, "index");
        return this.zzc.get(r32 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzar, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzf(r12, r22);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzar
    public final zzar zzf(int r32, int r42) {
        zzaf.zzd(r32, r42, this.zzb);
        zzar r02 = this.zzc;
        int r12 = this.zza;
        return r02.zzf(r32 + r12, r42 + r12);
    }
}
