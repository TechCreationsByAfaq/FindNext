package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zzs implements OnTokenCanceledListener {
    final /* synthetic */ TaskCompletionSource zza;

    public zzs(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        TaskCompletionSource.zza(this.zza).zzc();
    }
}
