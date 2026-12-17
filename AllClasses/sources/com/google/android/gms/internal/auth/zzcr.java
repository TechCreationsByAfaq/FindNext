package com.google.android.gms.internal.auth;

import android.net.Uri;
import r.C1596e;

/* loaded from: classes.dex */
public final class zzcr {
    private static final C1596e zza = null;

    static {
        zza = new C1596e(0);
    }

    public static synchronized Uri zza(String r42) {
        monitor-enter(zzcr.class);
        C1596e r12 = zza;     // Catch: Throwable -> L9
        Uri r22 = (Uri) r12.get("com.google.android.gms.auth_account");     // Catch: Throwable -> L9
        if (r22 != null) goto L11;
        Uri r23 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));     // Catch: Throwable -> L9
        r12.put("com.google.android.gms.auth_account", r23);     // Catch: Throwable -> L9
        monitor-exit(zzcr.class);
        return r23;
    L11:
        monitor-exit(zzcr.class);
        return r22;
    L9:
        th = move-exception;
        throw th;
    }
}
