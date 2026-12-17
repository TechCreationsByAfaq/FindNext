package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzi implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzj zzb;

    public zzi(zzj r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r02 = zzj.zzb(this.zzb);
        monitor-enter(r02);
        zzj r12 = this.zzb;     // Catch: Throwable -> L7
        if (zzj.zza(r12) == null) goto L9;
        zzj.zza(r12).onComplete(this.zza);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
