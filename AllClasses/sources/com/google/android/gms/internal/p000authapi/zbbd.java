package com.google.android.gms.internal.p000authapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0850j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zbbd extends AbstractBinderC0850j {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbd(zbbg r12, TaskCompletionSource r22) {
        this.zba = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0851k
    public final void onResult(Status r32) {
        h.Q(r32, null, this.zba);
    }
}
