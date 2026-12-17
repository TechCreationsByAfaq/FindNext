package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzou {
    private static final zzou zza = null;
    private final Map<Class<? extends zzcb>, zzot<? extends zzcb>> zzb;

    static {
        zza = new zzou();
    }

    public zzou() {
        this.zzb = new HashMap();
    }

    public static zzou zza() {
        return zza;
    }

    public final synchronized <ParametersT extends zzcb> void zza(zzot<ParametersT> r22, Class<ParametersT> r32) {
        monitor-enter(this);
        zzot<? extends zzcb> r02 = this.zzb.get(r32);     // Catch: Throwable -> L10
        if (r02 != null) goto L6;
    L12:
        this.zzb.put(r32, r22);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        if (r02.equals(r22) == true) goto L12;
        throw new GeneralSecurityException("Different key creator for parameters class already inserted");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
