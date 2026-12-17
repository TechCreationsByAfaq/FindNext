package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class w implements aw {

    /* renamed from: a, reason: collision with root package name */
    private final w f10640a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.j f10641b;

    /* renamed from: c, reason: collision with root package name */
    private final V2.j f10642c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.j f10643d;

    /* renamed from: e, reason: collision with root package name */
    private final V2.j f10644e;

    /* renamed from: f, reason: collision with root package name */
    private final V2.j f10645f;
    private final V2.j g;

    public w(Context r42, v r52) {
        this.f10640a = this;
        if (r42 == null) goto L7;
        L3.c r53 = new L3.c(r42, 11);
        this.f10641b = r53;
        V2.h r43 = V2.h.b(bb.a());
        this.f10642c = r43;
        au r12 = new au(r53, n.a());
        this.f10643d = r12;
        V2.h r44 = V2.h.b(new bp(r53, r43, r12, n.a()));
        this.f10644e = r44;
        V2.h r54 = V2.h.b(new bu(r44));
        this.f10645f = r54;
        this.g = V2.h.b(new ba(r44, r54));
        return;
    L7:
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.g.a();
    }
}
