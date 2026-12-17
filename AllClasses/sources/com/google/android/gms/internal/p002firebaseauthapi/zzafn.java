package com.google.android.gms.internal.p002firebaseauthapi;

import i3.t;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafn implements Runnable {
    private final /* synthetic */ zzafm zza;
    private final /* synthetic */ zzafh zzb;

    public zzafn(zzafh r12, zzafm r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
        this.zzb = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<t> r02 = this.zzb.zza.zzh;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb.zza.zzh.isEmpty() == true) goto L9;
        this.zza.zza(this.zzb.zza.zzh.get(0), new Object[0]);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
    }
}
