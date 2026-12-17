package com.google.android.gms.internal.common;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzaj extends zzah {
    static final zzah zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzaj(new Object[0], 0);
    }

    public zzaj(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzr.zzb(r32, this.zzc, "index");
        Object r33 = this.zzb[r32];
        Objects.requireNonNull(r33);
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzah, com.google.android.gms.internal.common.zzac
    public final int zzg(Object[] r32, int r42) {
        Object[] r43 = this.zzb;
        int r02 = this.zzc;
        System.arraycopy(r43, 0, r32, 0, r02);
        return r02;
    }
}
