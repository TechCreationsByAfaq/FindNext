package com.google.android.gms.internal.location;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdm extends zzn {
    final /* synthetic */ TaskCompletionSource zza;

    public zzdm(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final void zzb(Status r22, boolean r32) {
        h.Q(r22, Boolean.valueOf(r32), this.zza);
    }
}
