package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzaw extends zzah<Object> {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    public zzaw(Object[] r12, int r22, int r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzu.zza(r32, this.zzc);
        Object r33 = this.zza[(r32 * 2) + this.zzb];
        Objects.requireNonNull(r33);
        return r33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
