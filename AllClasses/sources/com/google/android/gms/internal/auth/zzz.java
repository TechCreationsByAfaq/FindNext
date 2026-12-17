package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import o2.C1497c;

/* loaded from: classes.dex */
final class zzz extends zzl {
    final /* synthetic */ TaskCompletionSource zza;

    public zzz(zzab r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzm
    public final void zzb(Status r22, C1497c r32) {
        zzab.zzf(r22, r32, this.zza);
    }
}
