package com.google.android.gms.internal.location;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzey extends zzex {
    static final zzex zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzey(new Object[0], 0);
    }

    public zzey(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzer.zzc(r32, this.zzc, "index");
        Object r33 = this.zzb[r32];
        Objects.requireNonNull(r33);
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.location.zzex, com.google.android.gms.internal.location.zzeu
    public final int zzg(Object[] r32, int r42) {
        System.arraycopy(this.zzb, 0, r32, 0, this.zzc);
        return this.zzc;
    }
}
