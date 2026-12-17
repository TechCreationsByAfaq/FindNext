package com.google.android.gms.internal.location;

import K2.h;
import Q2.I;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdd extends zzq {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ I zzb;

    public zzdd(TaskCompletionSource r12, I r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zzd(zzl r32) {
        h.Q(r32.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zze() {
        this.zzb.zzf();
    }
}
