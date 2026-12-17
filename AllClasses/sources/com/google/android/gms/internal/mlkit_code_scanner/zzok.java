package com.google.android.gms.internal.mlkit_code_scanner;

/* loaded from: classes.dex */
public final class zzok {
    private static zzok zza;

    private zzok() {
    }

    public static synchronized zzok zza() {
        monitor-enter(zzok.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzok();     // Catch: Throwable -> L7
    L9:
        zzok r12 = zza;     // Catch: Throwable -> L7
        monitor-exit(zzok.class);
        return r12;
    }
}
