package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzb extends CancellationToken {
    private final zzw zza;

    public zzb() {
        this.zza = new zzw();
    }

    @Override // com.google.android.gms.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.zza.isComplete();
    }

    @Override // com.google.android.gms.tasks.CancellationToken
    public final CancellationToken onCanceledRequested(OnTokenCanceledListener r32) {
        zza r02 = new zza(this, r32);
        this.zza.addOnSuccessListener(TaskExecutors.MAIN_THREAD, r02);
        return this;
    }

    public final void zza() {
        this.zza.zze(null);
    }
}
