package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bl extends bi {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10600c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.z f10601d;

    public bl(bn r12, TaskCompletionSource r22) {
        this.f10600c = r12;
        super(r12, r22);
        this.f10601d = new V2.z("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bi, V2.r
    public final void e(Bundle r42) {
        super.e(r42);
        this.f10601d.b("onWarmUpExpressIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.j r02 = bn.g(this.f10600c).a(r42);
        if (r02 == null) goto L6;
        this.f10594a.trySetException(r02);
        return;
    L6:
        this.f10594a.trySetResult(Long.valueOf(r42.getLong("warm.up.sid")));
    }
}
