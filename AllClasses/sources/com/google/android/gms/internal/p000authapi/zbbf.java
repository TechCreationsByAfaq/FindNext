package com.google.android.gms.internal.p000authapi;

import K2.h;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zbbf extends zbae {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbf(zbbg r12, TaskCompletionSource r22) {
        this.zba = r22;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbaf
    public final void zbb(Status r22, PendingIntent r32) {
        h.Q(r22, r32, this.zba);
    }
}
