package com.google.android.gms.internal.location;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.InterfaceC0846f;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzai implements InterfaceC0846f {
    private final TaskCompletionSource zza;

    public zzai(TaskCompletionSource r12) {
        I.g(r12);
        this.zza = r12;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0846f
    public final void setFailedResult(Status r32) {
        if (r32 != null) goto L4;
        return;
    L4:
        this.zza.setException(new j(r32));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* synthetic */ void setResult(Object r32) {
        Status r33 = (Status) r32;
        h.Q(r33, null, this.zza);
    }
}
