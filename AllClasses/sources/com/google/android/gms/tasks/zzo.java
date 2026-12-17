package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzo implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzp zzb;

    public zzo(zzp r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task r02 = zzp.zza(this.zzb).then(this.zza.getResult());     // Catch: Exception -> L8 RuntimeExecutionException -> L10 CancellationException -> L14
        if (r02 != null) goto L6;
        this.zzb.onFailure(new NullPointerException("Continuation returned null"));
        return;
    L6:
        zzp r12 = this.zzb;
        Executor r22 = TaskExecutors.zza;
        r02.addOnSuccessListener(r22, r12);
        r02.addOnFailureListener(r22, this.zzb);
        r02.addOnCanceledListener(r22, this.zzb);
        return;
    L10:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L20;
        this.zzb.onFailure((Exception) e.getCause());
        return;
    L20:
        this.zzb.onFailure(e);
        return;
    L14:
        this.zzb.onCanceled();
        return;
    L8:
        e = move-exception;
        this.zzb.onFailure(e);
    }
}
