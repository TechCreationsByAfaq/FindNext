package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class zzos {
    public static final /* synthetic */ int zza = 0;
    private static final zzos zzb = null;
    private final zzox zzc;
    private final ConcurrentMap zzd;

    static {
        zzb = new zzos();
    }

    private zzos() {
        this.zzd = new ConcurrentHashMap();
        this.zzc = new zzoa();
    }

    public static zzos zza() {
        return zzb;
    }

    public final zzow zzb(Class r32) {
        zznl.zzc(r32, "messageType");
        zzow r12 = (zzow) this.zzd.get(r32);
        if (r12 != null) goto L8;
        r12 = this.zzc.zza(r32);
        zznl.zzc(r32, "messageType");
        zzow r33 = (zzow) this.zzd.putIfAbsent(r32, r12);
        if (r33 == null) goto L8;
        return r33;
    L8:
        return r12;
    }
}
