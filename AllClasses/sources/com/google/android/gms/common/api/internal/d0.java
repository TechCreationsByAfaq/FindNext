package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class d0 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0845e f10246b;

    public d0(int r12, AbstractC0845e r22) {
        super(r12);
        com.google.android.gms.common.internal.I.h(r22, "Null methods are not runnable.");
        this.f10246b = r22;
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void a(Status r32) {
        this.f10246b.setFailedResult(r32);     // Catch: IllegalStateException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("ApiCallRunner", "Exception reporting failure", e);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(RuntimeException r42) {
        Status r02 = new Status(10, S0.r.r(r42.getClass().getSimpleName(), ": ", r42.getLocalizedMessage()), null, null);
        this.f10246b.setFailedResult(r02);     // Catch: IllegalStateException -> L5
        return;
    L5:
        e = move-exception;
        Log.w("ApiCallRunner", "Exception reporting failure", e);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(I r22) {
        this.f10246b.run(r22.f10189b);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        b(e);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void d(E r32, boolean r42) {
        Boolean r43 = Boolean.valueOf(r42);
        Map r02 = (Map) r32.f10180a;
        AbstractC0845e r12 = this.f10246b;
        r02.put(r12, r43);
        r12.addStatusListener(new D(r32, r12));
    }
}
