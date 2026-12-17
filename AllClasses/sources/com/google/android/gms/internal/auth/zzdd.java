package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;
import r.C1596e;

/* loaded from: classes.dex */
public final class zzdd implements zzcl {
    private static final Map zza = null;
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    static {
        zza = new C1596e(0);
    }

    public static zzdd zza(Context r02, String r12, Runnable r22) {
        if (zzcc.zzb() == false) goto L5;
        throw null;
    L5:
        monitor-enter(zzdd.class);
        zzdd r23 = (zzdd) zza.get(null);     // Catch: Throwable -> L10
        if (r23 == null) goto L12;
        monitor-exit(zzdd.class);     // Catch: Throwable -> L10
        return r23;
    L12:
        StrictMode.ThreadPolicy r24 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L10
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        StrictMode.setThreadPolicy(r24);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static synchronized void zzc() {
        monitor-enter(zzdd.class);
        Map r12 = zza;     // Catch: Throwable -> L9
        Iterator r22 = r12.values().iterator();     // Catch: Throwable -> L9
        if (r22.hasNext() == true) goto L11;
        r12.clear();     // Catch: Throwable -> L9
        monitor-exit(zzdd.class);
        return;
    L11:
        SharedPreferences r13 = ((zzdd) r22.next()).zzb;     // Catch: Throwable -> L9
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    public final Object zzb(String r12) {
        throw null;
    }
}
