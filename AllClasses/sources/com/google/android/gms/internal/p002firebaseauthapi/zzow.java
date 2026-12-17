package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zzow {
    private static final zzow zza = null;
    private static final zzov zzb = null;
    private final AtomicReference<zzol> zzc;

    static {
        zza = new zzow();
        zzb = new zzov(null);
    }

    public zzow() {
        this.zzc = new AtomicReference();
    }

    public static zzow zzb() {
        return zza;
    }

    public final zzol zza() {
        zzol r02 = this.zzc.get();
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzb;
    }
}
