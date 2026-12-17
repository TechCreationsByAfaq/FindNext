package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
class bi extends V2.q {

    /* renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f10594a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f10595b;

    public bi(bn r12, TaskCompletionSource r22) {
        this.f10595b = r12;
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f10594a = r22;
    }

    @Override // V2.r
    public final void b(Bundle r22) {
        this.f10595b.f10603a.d(this.f10594a);
    }

    @Override // V2.r
    public void c(Bundle r22) {
        this.f10595b.f10603a.d(this.f10594a);
    }

    @Override // V2.r
    public final void d(Bundle r22) {
        this.f10595b.f10603a.d(this.f10594a);
    }

    @Override // V2.r
    public void e(Bundle r22) {
        this.f10595b.f10603a.d(this.f10594a);
    }
}
