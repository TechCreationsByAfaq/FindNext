package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public final class zzkc {
    private static zzkb zza;

    public static synchronized zzjt zza(zzjn r32) {
        monitor-enter(zzkc.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzkb(null);     // Catch: Throwable -> L7
    L9:
        zzjt r33 = (zzjt) zza.get(r32);     // Catch: Throwable -> L7
        monitor-exit(zzkc.class);
        return r33;
    }

    public static synchronized zzjt zzb(String r12) {
        monitor-enter(zzkc.class);
        zzjt r02 = zza(zzjn.zzd("vision-common").zzd());     // Catch: Throwable -> L7
        monitor-exit(zzkc.class);
        return r02;
    L7:
        th = move-exception;
        throw th;
    }
}
