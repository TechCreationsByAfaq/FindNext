package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0850j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzx extends AbstractBinderC0850j {
    final /* synthetic */ TaskCompletionSource zza;

    public zzx(zzab r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0851k
    public final void onResult(Status r32) {
        zzab.zzf(r32, null, this.zza);
    }
}
