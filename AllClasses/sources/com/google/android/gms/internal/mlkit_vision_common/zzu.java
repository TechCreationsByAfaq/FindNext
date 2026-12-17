package com.google.android.gms.internal.mlkit_vision_common;

import java.util.AbstractMap;

/* loaded from: classes.dex */
final class zzu extends zzp {
    final /* synthetic */ zzv zza;

    public zzu(zzv r12) {
        this.zza = r12;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r32) {
        zzf.zza(r32, zzv.zzh(this.zza), "index");
        zzv r02 = this.zza;
        int r33 = r32 + r32;
        Object r12 = zzv.zzi(r02)[r33];
        r12.getClass();
        Object r34 = zzv.zzi(r02)[r33 + 1];
        r34.getClass();
        return new AbstractMap.SimpleImmutableEntry(r12, r34);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzv.zzh(this.zza);
    }
}
