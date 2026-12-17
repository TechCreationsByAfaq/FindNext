package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzau extends zzah {
    private final /* synthetic */ zzar zza;

    public zzau(zzar r12) {
        Objects.requireNonNull(r12);
        this.zza = r12;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int r32) {
        zzu.zza(r32, zzar.zza(this.zza));
        int r33 = r32 * 2;
        Object r02 = zzar.zzb(this.zza)[r33];
        Objects.requireNonNull(r02);
        Object r34 = zzar.zzb(this.zza)[r33 + 1];
        Objects.requireNonNull(r34);
        return new AbstractMap.SimpleImmutableEntry(r02, r34);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzar.zza(this.zza);
    }
}
