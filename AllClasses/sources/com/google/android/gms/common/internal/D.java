package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
import m5.C1380c;

/* loaded from: classes.dex */
public final class D implements com.google.android.gms.common.api.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f10336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f10337b;

    public D(BasePendingResult r12, TaskCompletionSource r22, C1380c r32) {
        this.f10336a = r12;
        this.f10337b = r22;
    }

    @Override // com.google.android.gms.common.api.s
    public final void a(Status r52) {
        boolean r02 = r52.b();
        TaskCompletionSource r12 = this.f10337b;
        if (r02 == false) goto L6;
        TimeUnit r53 = TimeUnit.MILLISECONDS;
        this.f10336a.await(0, r53);
        r12.setResult(null);
        return;
    L6:
        r12.setException(I.k(r52));
    }
}
