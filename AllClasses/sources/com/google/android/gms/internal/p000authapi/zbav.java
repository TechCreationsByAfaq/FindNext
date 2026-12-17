package com.google.android.gms.internal.p000authapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import t2.m;

/* loaded from: classes.dex */
final class zbav extends zbak {
    final /* synthetic */ TaskCompletionSource zba;

    public zbav(zbaw r12, TaskCompletionSource r22) {
        this.zba = r22;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbal
    public final void zbb(Status r22, m r32) {
        h.Q(r22, r32, this.zba);
    }
}
