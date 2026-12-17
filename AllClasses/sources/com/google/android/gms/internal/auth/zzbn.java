package com.google.android.gms.internal.auth;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzbn extends zzbd {
    final /* synthetic */ TaskCompletionSource zza;

    public zzbn(zzbo r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String r42) {
        if (r42 == null) goto L4;
        Status r02 = Status.f10158e;
    L5:
        h.Q(r02, r42, this.zza);
        return;
    L4:
        r02 = new Status(3006, null, null, null);
        goto L5
    }
}
