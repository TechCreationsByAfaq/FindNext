package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzaz extends zzav {
    private final transient zzau zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public zzaz(zzau r12, Object[] r22, int r32, int r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
    }

    public static /* bridge */ /* synthetic */ int zzh(zzaz r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Object[] zzi(zzaz r02) {
        return r02.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r42) {
        if ((r42 instanceof Map.Entry) == false) goto L10;
        Map.Entry r43 = (Map.Entry) r42;
        Object r02 = r43.getKey();
        Object r44 = r43.getValue();
        if (r44 == null) goto L10;
        if (r44.equals(this.zza.get(r02)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzav, com.google.android.gms.internal.mlkit_common.zzan, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzf().zzj(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final int zza(Object[] r22, int r32) {
        return zzf().zza(r22, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzav, com.google.android.gms.internal.mlkit_common.zzan
    public final zzbe zzd() {
        return zzf().zzj(0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzav
    public final zzar zzg() {
        return new zzay(this);
    }
}
