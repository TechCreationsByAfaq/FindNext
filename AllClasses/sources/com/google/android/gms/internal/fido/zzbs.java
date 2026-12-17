package com.google.android.gms.internal.fido;

/* loaded from: classes.dex */
final class zzbs extends zzaz {
    static final zzaz zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzbs(new Object[0], 0);
    }

    public zzbs(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzap.zza(r32, this.zzc, "index");
        Object r33 = this.zzb[r32];
        r33.getClass();
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzaz, com.google.android.gms.internal.fido.zzav
    public final int zza(Object[] r32, int r42) {
        System.arraycopy(this.zzb, 0, r32, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final Object[] zze() {
        return this.zzb;
    }
}
