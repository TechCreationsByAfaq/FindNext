package com.google.android.gms.internal.fido;

import java.util.List;

/* loaded from: classes.dex */
final class zzax extends zzaz {
    private final transient zzaz zza;

    public zzax(zzaz r12) {
        this.zza = r12;
    }

    private final int zzl(int r22) {
        return (this.zza.size() - 1) - r22;
    }

    @Override // com.google.android.gms.internal.fido.zzaz, com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r22) {
        return this.zza.contains(r22);
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzap.zza(r32, this.zza.size(), "index");
        return this.zza.get(zzl(r32));
    }

    @Override // com.google.android.gms.internal.fido.zzaz, java.util.List
    public final int indexOf(Object r22) {
        int r23 = this.zza.lastIndexOf(r22);
        if (r23 >= 0) goto L5;
        return -1;
    L5:
        return zzl(r23);
    }

    @Override // com.google.android.gms.internal.fido.zzaz, java.util.List
    public final int lastIndexOf(Object r22) {
        int r23 = this.zza.indexOf(r22);
        if (r23 >= 0) goto L5;
        return -1;
    L5:
        return zzl(r23);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.fido.zzaz, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzg(r12, r22);
    }

    @Override // com.google.android.gms.internal.fido.zzaz
    public final zzaz zzf() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.fido.zzaz
    public final zzaz zzg(int r32, int r42) {
        zzap.zze(r32, r42, this.zza.size());
        zzaz r02 = this.zza;
        return r02.zzg(r02.size() - r42, this.zza.size() - r32).zzf();
    }
}
