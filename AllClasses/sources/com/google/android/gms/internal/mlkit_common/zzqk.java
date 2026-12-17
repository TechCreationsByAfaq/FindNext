package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzqk {
    private static zzqj zza;

    public static synchronized zzpz zza(zzpt r32) {
        monitor-enter(zzqk.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzqj(null);     // Catch: Throwable -> L7
    L9:
        zzpz r33 = (zzpz) zza.get(r32);     // Catch: Throwable -> L7
        monitor-exit(zzqk.class);
        return r33;
    }

    public static synchronized zzpz zzb(String r12) {
        monitor-enter(zzqk.class);
        zzpz r02 = zza(zzpt.zzd("common").zzd());     // Catch: Throwable -> L7
        monitor-exit(zzqk.class);
        return r02;
    L7:
        th = move-exception;
        throw th;
    }
}
