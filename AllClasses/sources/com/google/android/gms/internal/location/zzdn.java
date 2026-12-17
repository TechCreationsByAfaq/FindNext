package com.google.android.gms.internal.location;

import K2.h;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdn extends zzq {
    final /* synthetic */ Object zza;
    final /* synthetic */ TaskCompletionSource zzb;

    public zzdn(Object r12, TaskCompletionSource r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zzd(zzl r32) {
        h.Q(r32.getStatus(), this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.location.zzr
    public final void zze() {
    }
}
