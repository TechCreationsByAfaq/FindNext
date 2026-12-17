package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zzpa {
    private static zzpa zza;
    private final AtomicReference<zzpw> zzb;

    static {
        zza = new zzpa();
    }

    public zzpa() {
        this.zzb = new AtomicReference(zzpw.zza().zza());
    }

    public static zzpa zza() {
        return zza;
    }

    public final <KeyT extends zzbi, PrimitiveT> PrimitiveT zza(KeyT r22, Class<PrimitiveT> r32) {
        return (PrimitiveT) this.zzb.get().zza(r22, r32);
    }

    public final synchronized <KeyT extends zzbi, PrimitiveT> void zza(zzps<KeyT, PrimitiveT> r22) {
        monitor-enter(this);
        zzpw r23 = zzpw.zza(this.zzb.get()).zza(r22).zza();     // Catch: Throwable -> L6
        this.zzb.set(r23);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <InputPrimitiveT, WrapperPrimitiveT> void zza(zzpz<InputPrimitiveT, WrapperPrimitiveT> r22) {
        monitor-enter(this);
        zzpw r23 = zzpw.zza(this.zzb.get()).zza(r22).zza();     // Catch: Throwable -> L6
        this.zzb.set(r23);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
