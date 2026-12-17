package com.google.android.gms.internal.p002firebaseauthapi;

import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes.dex */
public abstract class zza {
    private static zza zza;

    static {
        zza = new zzc(null);
    }

    public zza() {
    }

    public static synchronized zza zza() {
        monitor-enter(zza.class);
        zza r12 = zza;     // Catch: Throwable -> L7
        monitor-exit(zza.class);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract URLConnection zza(URL r12, String r22);
}
