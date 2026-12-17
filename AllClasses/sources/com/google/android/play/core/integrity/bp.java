package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
public final class bp implements V2.i {

    /* renamed from: a, reason: collision with root package name */
    private final V2.j f10610a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.j f10611b;

    /* renamed from: c, reason: collision with root package name */
    private final V2.j f10612c;

    /* renamed from: d, reason: collision with root package name */
    private final V2.j f10613d;

    public bp(V2.j r12, V2.j r22, V2.j r32, V2.j r42) {
        this.f10610a = r12;
        this.f10611b = r22;
        this.f10612c = r32;
        this.f10613d = r42;
    }

    @Override // V2.j
    public final /* bridge */ /* synthetic */ Object a() {
        Object r02 = this.f10610a.a();
        Context r03 = (Context) r02;
        return new bn(r03, (V2.z) this.f10611b.a(), ((au) this.f10612c).b(), new j());
    }
}
