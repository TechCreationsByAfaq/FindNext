package com.google.android.gms.internal.auth;

import android.os.Binder;

/* loaded from: classes.dex */
public final /* synthetic */ class zzcj {
    public static Object zza(zzck r22) {
        return r22.zza();
    L4:
        long r02 = Binder.clearCallingIdentity();
        Object r23 = r22.zza();     // Catch: Throwable -> L8
        Binder.restoreCallingIdentity(r02);
        return r23;
    L8:
        th = move-exception;
        Binder.restoreCallingIdentity(r02);
        throw th;
    }
}
