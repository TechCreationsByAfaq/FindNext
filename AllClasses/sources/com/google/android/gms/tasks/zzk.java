package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
final class zzk implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzl zzb;

    public zzk(zzl r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r02 = zzl.zzb(this.zzb);
        monitor-enter(r02);
        zzl r12 = this.zzb;     // Catch: Throwable -> L7
        if (zzl.zza(r12) == null) goto L9;
        OnFailureListener r13 = zzl.zza(r12);     // Catch: Throwable -> L7
        Exception r22 = this.zza.getException();     // Catch: Throwable -> L7
        I.g(r22);     // Catch: Throwable -> L7
        r13.onFailure(r22);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
