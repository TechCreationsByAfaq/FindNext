package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzm implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzn zzb;

    public zzm(zzn r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r02 = zzn.zzb(this.zzb);
        monitor-enter(r02);
        zzn r12 = this.zzb;     // Catch: Throwable -> L7
        if (zzn.zza(r12) == null) goto L9;
        zzn.zza(r12).onSuccess(this.zza.getResult());     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
