package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class zzge {
    private static final zzge zza = null;
    private final zzgi zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzge();
    }

    private zzge() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzfo();
    }

    public static zzge zza() {
        return zza;
    }

    public final zzgh zzb(Class r32) {
        zzez.zzf(r32, "messageType");
        zzgh r12 = (zzgh) this.zzc.get(r32);
        if (r12 != null) goto L8;
        r12 = this.zzb.zza(r32);
        zzez.zzf(r32, "messageType");
        zzez.zzf(r12, "schema");
        zzgh r33 = (zzgh) this.zzc.putIfAbsent(r32, r12);
        if (r33 == null) goto L8;
        return r33;
    L8:
        return r12;
    }
}
