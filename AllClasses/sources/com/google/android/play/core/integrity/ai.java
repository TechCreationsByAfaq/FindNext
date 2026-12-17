package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class ai extends V2.v {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aj f10537a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.z f10538b;

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f10539c;

    public ai(aj r22, TaskCompletionSource r32) {
        this.f10537a = r22;
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f10538b = new V2.z("OnRequestIntegrityTokenCallback");
        this.f10539c = r32;
    }

    @Override // V2.w
    public final void b(Bundle r52) {
        this.f10537a.f10540a.d(this.f10539c);
        this.f10538b.b("onRequestIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.j r02 = aj.d(this.f10537a).a(r52);
        if (r02 == null) goto L6;
        this.f10539c.trySetException(r02);
        return;
    L6:
        String r03 = r52.getString("token");
        if (r03 != null) goto L10;
        this.f10539c.trySetException(new IntegrityServiceException(-100, null));
        return;
    L10:
        long r12 = r52.getLong("request.token.sid");
        ah r32 = new ah(this, aj.g(this.f10537a), r12);
        TaskCompletionSource r53 = this.f10539c;
        a r13 = new a();
        r13.b(r03);
        r13.a(r32);
        r53.trySetResult(r13.c());
    }
}
