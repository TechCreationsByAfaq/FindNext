package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class zzamx {
    private static final zzamx zza = null;
    private final zzane zzb;
    private final ConcurrentMap<Class<?>, zzanb<?>> zzc;

    static {
        zza = new zzamx();
    }

    private zzamx() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzama();
    }

    public static zzamx zza() {
        return zza;
    }

    public final <T> zzanb<T> zza(Class<T> r32) {
        zzalh.zza(r32, "messageType");
        zzanb<T> r12 = (zzanb) this.zzc.get(r32);
        if (r12 != null) goto L8;
        zzanb<T> r13 = this.zzb.zza(r32);
        zzalh.zza(r32, "messageType");
        zzalh.zza(r13, "schema");
        zzanb<T> r33 = (zzanb) this.zzc.putIfAbsent(r32, r13);
        if (r33 != null) goto L7;
        return r13;
    L7:
        return r33;
    L8:
        return r12;
    }

    public final <T> zzanb<T> zza(T r12) {
        return zza(r12.getClass());
    }
}
