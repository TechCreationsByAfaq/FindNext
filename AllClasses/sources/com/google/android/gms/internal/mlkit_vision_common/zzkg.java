package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public final class zzkg {
    private static zzkg zza;

    private zzkg() {
    }

    public static synchronized zzkg zza() {
        monitor-enter(zzkg.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzkg();     // Catch: Throwable -> L7
    L9:
        zzkg r12 = zza;     // Catch: Throwable -> L7
        monitor-exit(zzkg.class);
        return r12;
    }

    public static final boolean zzb() {
        return zzkf.zza("mlkit-dev-profiling");
    }
}
