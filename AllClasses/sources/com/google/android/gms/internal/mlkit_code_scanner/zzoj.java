package com.google.android.gms.internal.mlkit_code_scanner;

/* loaded from: classes.dex */
public final class zzoj {
    private static zzoi zza;

    public static synchronized zzny zza(zznt r32) {
        monitor-enter(zzoj.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = new zzoi(null);     // Catch: Throwable -> L7
    L9:
        zzny r33 = (zzny) zza.get(r32);     // Catch: Throwable -> L7
        monitor-exit(zzoj.class);
        return r33;
    }

    public static synchronized zzny zzb(String r12) {
        monitor-enter(zzoj.class);
        zzny r02 = zza(zznt.zzd("play-services-code-scanner").zzd());     // Catch: Throwable -> L7
        monitor-exit(zzoj.class);
        return r02;
    L7:
        th = move-exception;
        throw th;
    }
}
