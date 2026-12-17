package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzqn {
    private static zzqn zza;

    private zzqn() {
    }

    public static synchronized zzqn zza() {
        monitor-enter(zzqn.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzqn();     // Catch: Throwable -> L7
    L9:
        zzqn r12 = zza;     // Catch: Throwable -> L7
        monitor-exit(zzqn.class);
        return r12;
    }

    public static void zzb() {
        zzqm.zza();
    }
}
