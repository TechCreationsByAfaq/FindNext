package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzx extends zzp {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    public zzx(Object[] r12, int r22, int r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzf.zza(r32, this.zzc, "index");
        Object r33 = this.zza[(r32 + r32) + this.zzb];
        r33.getClass();
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
