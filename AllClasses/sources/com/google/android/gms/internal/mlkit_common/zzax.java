package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
final class zzax extends zzar {
    static final zzar zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzax(new Object[0], 0);
    }

    public zzax(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzaf.zza(r32, this.zzc, "index");
        Object r33 = this.zzb[r32];
        r33.getClass();
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzar, com.google.android.gms.internal.mlkit_common.zzan
    public final int zza(Object[] r32, int r42) {
        System.arraycopy(this.zzb, 0, r32, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzan
    public final Object[] zze() {
        return this.zzb;
    }
}
