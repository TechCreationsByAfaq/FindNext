package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzav extends zzan implements Set {
    private transient zzar zza;

    public zzav() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object r52) {
        if (r52 == this) goto L18;
        if (r52 != this) goto L7;
        return true;
    L7:
        if ((r52 instanceof Set) == false) goto L14;
        Set r53 = (Set) r52;
        if (size() != r53.size()) goto L14;
        if (containsAll(r53) == false) goto L14;
        return true;
    L14:
        return false;
    L18:
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzbd.zza(this);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public abstract zzbe zzd();

    public final zzar zzf() {
        zzar r02 = this.zza;
        if (r02 != null) goto L6;
        zzar r03 = zzg();
        this.zza = r03;
        return r03;
    L6:
        return r02;
    }

    public zzar zzg() {
        Object[] r02 = toArray();
        int r12 = zzar.zzd;
        return zzar.zzg(r02, r02.length);
    }
}
