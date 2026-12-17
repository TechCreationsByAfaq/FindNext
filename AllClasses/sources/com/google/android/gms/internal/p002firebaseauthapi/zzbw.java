package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzxh;

/* loaded from: classes.dex */
public final class zzbw {
    private final zzxh.zza zza;

    private zzbw(zzxh.zza r12) {
        this.zza = r12;
    }

    public final synchronized zzbm zza() {
        monitor-enter(this);
        zzbm r02 = zzbm.zza((zzxh) ((zzalf) this.zza.zze()));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public static zzbw zza(zzbm r12) {
        return new zzbw(r12.zzd().zzn());
    }
}
