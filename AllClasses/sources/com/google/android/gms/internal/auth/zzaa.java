package com.google.android.gms.internal.auth;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzaa extends zzj {
    final /* synthetic */ TaskCompletionSource zza;

    public zzaa(zzab r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzk
    public final void zzb(Status r22, Bundle r32) {
        zzab.zzf(r22, r32, this.zza);
    }
}
