package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
public final class al implements V2.i {

    /* renamed from: a, reason: collision with root package name */
    private final V2.j f10546a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.j f10547b;

    /* renamed from: c, reason: collision with root package name */
    private final V2.j f10548c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.j f10549d;

    public al(V2.j r12, V2.j r22, V2.j r32, V2.j r42) {
        this.f10546a = r12;
        this.f10547b = r22;
        this.f10548c = r32;
        this.f10549d = r42;
    }

    @Override // V2.j
    public final /* bridge */ /* synthetic */ Object a() {
        Object r02 = this.f10546a.a();
        Context r03 = (Context) r02;
        return new aj(r03, (V2.z) this.f10547b.a(), ((au) this.f10548c).b(), new i());
    }
}
