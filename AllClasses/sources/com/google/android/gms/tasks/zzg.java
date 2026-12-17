package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzg implements Runnable {
    final /* synthetic */ zzh zza;

    public zzg(zzh r12) {
        this.zza = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r02 = zzh.zzb(this.zza);
        monitor-enter(r02);
        zzh r12 = this.zza;     // Catch: Throwable -> L7
        if (zzh.zza(r12) == null) goto L9;
        zzh.zza(r12).onCanceled();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
