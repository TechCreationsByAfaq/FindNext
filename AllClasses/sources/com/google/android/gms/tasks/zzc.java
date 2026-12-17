package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzc implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzd zzb;

    public zzc(zzd r12, Task r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.isCanceled() == false) goto L21;
        zzd.zzb(this.zzb).zzc();
        return;
    L21:
        Object r02 = zzd.zza(this.zzb).then(this.zza);     // Catch: Exception -> L9 RuntimeExecutionException -> L11
        zzd.zzb(this.zzb).zzb(r02);
        return;
    L11:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L19;
        zzd.zzb(this.zzb).zza((Exception) e.getCause());
        return;
    L19:
        zzd.zzb(this.zzb).zza(e);
        return;
    L9:
        e = move-exception;
        zzd.zzb(this.zzb).zza(e);
    }
}
