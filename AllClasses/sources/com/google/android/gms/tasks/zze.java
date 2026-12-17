package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zze implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzf zzb;

    public zze(zzf r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task r02 = (Task) zzf.zza(this.zzb).then(this.zza);     // Catch: Exception -> L8 RuntimeExecutionException -> L10
        if (r02 != null) goto L6;
        this.zzb.onFailure(new NullPointerException("Continuation returned null"));
        return;
    L6:
        zzf r12 = this.zzb;
        Executor r22 = TaskExecutors.zza;
        r02.addOnSuccessListener(r22, r12);
        r02.addOnFailureListener(r22, this.zzb);
        r02.addOnCanceledListener(r22, this.zzb);
        return;
    L10:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L18;
        zzf.zzb(this.zzb).zza((Exception) e.getCause());
        return;
    L18:
        zzf.zzb(this.zzb).zza(e);
        return;
    L8:
        e = move-exception;
        zzf.zzb(this.zzb).zza(e);
    }
}
