package com.google.android.gms.internal.mlkit_common;

import java.util.AbstractMap;

/* loaded from: classes.dex */
final class zzay extends zzar {
    final /* synthetic */ zzaz zza;

    public zzay(zzaz r12) {
        this.zza = r12;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r32) {
        zzaf.zza(r32, zzaz.zzh(this.zza), "index");
        zzaz r02 = this.zza;
        int r33 = r32 + r32;
        Object r12 = zzaz.zzi(r02)[r33];
        r12.getClass();
        Object r34 = zzaz.zzi(r02)[r33 + 1];
        r34.getClass();
        return new AbstractMap.SimpleImmutableEntry(r12, r34);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzaz.zzh(this.zza);
    }
}
