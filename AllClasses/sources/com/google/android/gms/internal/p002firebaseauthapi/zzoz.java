package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zzoz {
    private static final zzoz zza = null;
    private final AtomicReference<zzqi> zzb;

    static {
        zza = (zzoz) zzql.zza(new zzpc());
    }

    public zzoz() {
        this.zzb = new AtomicReference(new zzqh().zza());
    }

    public final <SerializationT extends zzqf> zzbi zza(SerializationT r22, zzch r32) {
        return this.zzb.get().zza(r22, r32);
    }

    public final <SerializationT extends zzqf> boolean zzb(SerializationT r22) {
        return this.zzb.get().zzb(r22);
    }

    public final <SerializationT extends zzqf> boolean zzc(SerializationT r22) {
        return this.zzb.get().zzc(r22);
    }

    public final <SerializationT extends zzqf> zzcb zza(SerializationT r22) {
        return this.zzb.get().zza(r22);
    }

    public static zzoz zza() {
        return zza;
    }

    public final <KeyT extends zzbi, SerializationT extends zzqf> SerializationT zza(KeyT r22, Class<SerializationT> r32, zzch r42) {
        return (SerializationT) this.zzb.get().zza(r22, r32, r42);
    }

    public final <ParametersT extends zzcb, SerializationT extends zzqf> SerializationT zza(ParametersT r22, Class<SerializationT> r32) {
        return (SerializationT) this.zzb.get().zza(r22, r32);
    }

    public final synchronized <SerializationT extends zzqf> void zza(zznt<SerializationT> r32) {
        monitor-enter(this);
        zzqi r33 = new zzqh(this.zzb.get()).zza(r32).zza();     // Catch: Throwable -> L6
        this.zzb.set(r33);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <KeyT extends zzbi, SerializationT extends zzqf> void zza(zznx<KeyT, SerializationT> r32) {
        monitor-enter(this);
        zzqi r33 = new zzqh(this.zzb.get()).zza(r32).zza();     // Catch: Throwable -> L6
        this.zzb.set(r33);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <SerializationT extends zzqf> void zza(zzpd<SerializationT> r32) {
        monitor-enter(this);
        zzqi r33 = new zzqh(this.zzb.get()).zza(r32).zza();     // Catch: Throwable -> L6
        this.zzb.set(r33);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <ParametersT extends zzcb, SerializationT extends zzqf> void zza(zzph<ParametersT, SerializationT> r32) {
        monitor-enter(this);
        zzqi r33 = new zzqh(this.zzb.get()).zza(r32).zza();     // Catch: Throwable -> L6
        this.zzb.set(r33);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
