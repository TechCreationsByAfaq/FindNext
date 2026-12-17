package com.google.android.gms.internal.common;

import java.util.List;

/* loaded from: classes.dex */
final class zzaf extends zzah {
    private final transient zzah zza;

    public zzaf(zzah r12) {
        this.zza = r12;
    }

    private final int zzs(int r22) {
        return (this.zza.size() - 1) - r22;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        return this.zza.contains(r22);
    }

    @Override // java.util.List
    public final Object get(int r42) {
        zzah r02 = this.zza;
        zzr.zzb(r42, r02.size(), "index");
        return r02.get(zzs(r42));
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int indexOf(Object r22) {
        int r23 = this.zza.lastIndexOf(r22);
        if (r23 >= 0) goto L5;
        return -1;
    L5:
        return zzs(r23);
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int lastIndexOf(Object r22) {
        int r23 = this.zza.indexOf(r22);
        if (r23 >= 0) goto L5;
        return -1;
    L5:
        return zzs(r23);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzi(r12, r22);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzi(int r32, int r42) {
        zzah r02 = this.zza;
        zzr.zzd(r32, r42, r02.size());
        return r02.zzi(r02.size() - r42, r02.size() - r32).zzh();
    }
}
