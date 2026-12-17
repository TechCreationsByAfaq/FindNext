package com.google.android.gms.internal.p000authapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import t2.g;

/* loaded from: classes.dex */
final class zbbc extends zbab {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbc(zbbg r12, TaskCompletionSource r22) {
        this.zba = r22;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbac
    public final void zbb(Status r22, g r32) {
        h.Q(r22, r32, this.zba);
    }
}
