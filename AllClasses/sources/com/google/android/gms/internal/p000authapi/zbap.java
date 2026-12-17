package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import t2.C1710a;

/* loaded from: classes.dex */
final class zbap extends zby {
    final /* synthetic */ TaskCompletionSource zba;

    public zbap(zbaq r12, TaskCompletionSource r22) {
        this.zba = r22;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbz
    public final void zbb(Status r22, C1710a r32) {
        if (r22.b() == false) goto L6;
        this.zba.setResult(r32);
        return;
    L6:
        this.zba.setException(I.k(r22));
    }
}
