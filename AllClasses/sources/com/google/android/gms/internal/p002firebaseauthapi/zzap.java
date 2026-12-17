package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzap<E> extends zzah<E> {
    static final zzah<Object> zza = null;
    private final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzap(new Object[0], 0);
    }

    public zzap(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // java.util.List
    public final E get(int r22) {
        zzu.zza(r22, this.zzc);
        E r23 = (E) this.zzb[r22];
        Objects.requireNonNull(r23);
        return r23;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzah, com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zza(Object[] r42, int r52) {
        System.arraycopy(this.zzb, 0, r42, r52, this.zzc);
        return r52 + this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zzb() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zza() {
        return this.zzc;
    }
}
