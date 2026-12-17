package com.google.android.gms.internal.p001authapiphone;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzq extends zzf {
    final /* synthetic */ TaskCompletionSource zza;

    public zzq(zzr r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzg
    public final void zzb(Status r22, boolean r32) {
        h.Q(r22, Boolean.valueOf(r32), this.zza);
    }
}
