package com.google.android.gms.internal.location;

import K2.h;
import Q2.L;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdo extends zzq {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ L zzb;

    public zzdo(TaskCompletionSource r12, L r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zzd(zzl r32) {
        h.Q(r32.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zze() {
        this.zzb.zze();
    }
}
