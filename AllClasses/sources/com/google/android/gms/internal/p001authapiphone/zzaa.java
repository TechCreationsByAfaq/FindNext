package com.google.android.gms.internal.p001authapiphone;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzaa extends zzi {
    final /* synthetic */ TaskCompletionSource zza;

    public zzaa(zzab r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzj
    public final void zzb(Status r32) {
        h.Q(r32, null, this.zza);
    }
}
