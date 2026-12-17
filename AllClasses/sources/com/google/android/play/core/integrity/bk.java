package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bk extends bi {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10597c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.z f10598d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10599e;

    public bk(bn r12, TaskCompletionSource r22, long r32) {
        this.f10597c = r12;
        super(r12, r22);
        this.f10598d = new V2.z("OnRequestIntegrityTokenCallback");
        this.f10599e = r32;
    }

    public static /* bridge */ /* synthetic */ long f(bk r22) {
        return r22.f10599e;
    }

    @Override // com.google.android.play.core.integrity.bi, V2.r
    public final void c(Bundle r52) {
        super.c(r52);
        this.f10598d.b("onRequestExpressIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.j r02 = bn.g(this.f10597c).a(r52);
        if (r02 == null) goto L6;
        this.f10594a.trySetException(r02);
        return;
    L6:
        long r03 = r52.getLong("request.token.sid");
        bj r32 = new bj(this, bn.j(this.f10597c), r03);
        TaskCompletionSource r04 = this.f10594a;
        b r12 = new b();
        r12.b(r52.getString("token"));
        r12.a(r32);
        r04.trySetResult(r12.c());
    }
}
