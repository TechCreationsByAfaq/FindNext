package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzz implements Runnable {
    final /* synthetic */ zzw zza;
    final /* synthetic */ Callable zzb;

    public zzz(zzw r12, Callable r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb(this.zzb.call());     // Catch: Throwable -> L4 Exception -> L6
        return;
    L6:
        e = move-exception;
        this.zza.zza(e);
        return;
    L4:
        th = move-exception;
        this.zza.zza(new RuntimeException(th));
    }
}
