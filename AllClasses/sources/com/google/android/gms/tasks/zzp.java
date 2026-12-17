package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzp<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
    private final Executor zza;
    private final SuccessContinuation zzb;
    private final zzw zzc;

    public zzp(Executor r12, SuccessContinuation r22, zzw r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public static /* bridge */ /* synthetic */ SuccessContinuation zza(zzp r02) {
        return r02.zzb;
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.zzc.zzc();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception r22) {
        this.zzc.zza(r22);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(TContinuationResult r22) {
        this.zzc.zzb(r22);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(Task r22) {
        zzo r02 = new zzo(this, r22);
        this.zza.execute(r02);
    }
}
