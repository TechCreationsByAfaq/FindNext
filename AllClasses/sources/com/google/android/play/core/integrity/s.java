package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    private final s f10633a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.j f10634b;

    /* renamed from: c, reason: collision with root package name */
    private final V2.j f10635c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.j f10636d;

    /* renamed from: e, reason: collision with root package name */
    private final V2.j f10637e;

    /* renamed from: f, reason: collision with root package name */
    private final V2.j f10638f;

    public s(Context r42, r r52) {
        this.f10633a = this;
        if (r42 == null) goto L7;
        L3.c r53 = new L3.c(r42, 11);
        this.f10634b = r53;
        V2.h r43 = V2.h.b(ac.a());
        this.f10635c = r43;
        au r12 = new au(r53, l.a());
        this.f10636d = r12;
        V2.h r44 = V2.h.b(new al(r53, r43, r12, l.a()));
        this.f10637e = r44;
        this.f10638f = V2.h.b(new ab(r44));
        return;
    L7:
        throw new NullPointerException("instance cannot be null");
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f10638f.a();
    }
}
