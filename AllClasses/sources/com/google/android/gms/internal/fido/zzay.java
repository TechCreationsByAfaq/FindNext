package com.google.android.gms.internal.fido;

import java.util.List;

/* loaded from: classes.dex */
final class zzay extends zzaz {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzaz zzc;

    public zzay(zzaz r12, int r22, int r32) {
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzap.zza(r32, this.zzb, "index");
        return this.zzc.get(r32 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzaz, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzg(r12, r22);
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.fido.zzaz
    public final zzaz zzg(int r32, int r42) {
        zzap.zze(r32, r42, this.zzb);
        zzaz r02 = this.zzc;
        int r12 = this.zza;
        return r02.zzg(r32 + r12, r42 + r12);
    }
}
