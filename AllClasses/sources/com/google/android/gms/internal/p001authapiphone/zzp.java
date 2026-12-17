package com.google.android.gms.internal.p001authapiphone;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzp extends zzd {
    final /* synthetic */ TaskCompletionSource zza;

    public zzp(zzr r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zze
    public final void zzb(Status r22, int r32) {
        h.Q(r22, Integer.valueOf(r32), this.zza);
    }
}
