package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzam extends zzah {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzah zzc;

    public zzam(zzah r12, int r22, int r32) {
        Objects.requireNonNull(r12);
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        zzu.zza(r32, this.zzb);
        return this.zzc.get(r32 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzah, java.util.List
    public final /* synthetic */ List subList(int r12, int r22) {
        return zza(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zza() {
        return (this.zzc.zzb() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zzb() {
        return this.zzc.zzb() + this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzah
    public final zzah zza(int r32, int r42) {
        zzu.zza(r32, r42, this.zzb);
        zzah r02 = this.zzc;
        int r12 = this.zza;
        return (zzah) r02.subList(r32 + r12, r42 + r12);
    }
}
