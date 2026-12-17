package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public class TaskCompletionSource<TResult> {
    private final zzw zza;

    public TaskCompletionSource() {
        this.zza = new zzw();
    }

    public static /* bridge */ /* synthetic */ zzw zza(TaskCompletionSource r02) {
        return r02.zza;
    }

    public Task<TResult> getTask() {
        return this.zza;
    }

    public void setException(Exception r22) {
        this.zza.zza(r22);
    }

    public void setResult(TResult r22) {
        this.zza.zzb(r22);
    }

    public boolean trySetException(Exception r22) {
        return this.zza.zzd(r22);
    }

    public boolean trySetResult(TResult r22) {
        return this.zza.zze(r22);
    }

    public TaskCompletionSource(CancellationToken r22) {
        this.zza = new zzw();
        r22.onCanceledRequested(new zzs(this));
    }
}
