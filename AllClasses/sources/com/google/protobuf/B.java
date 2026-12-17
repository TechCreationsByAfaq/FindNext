package com.google.protobuf;

/* loaded from: classes.dex */
public abstract class B implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final D f10707a;

    /* renamed from: b, reason: collision with root package name */
    public D f10708b;

    public B(D r22) {
        this.f10707a = r22;
        if (r22.n() == true) goto L7;
        this.f10708b = r22.q();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void g(Object r22, Object r32) {
        C0916m0 r02 = C0916m0.f10840c;
        r02.getClass();
        r02.a(r22.getClass()).a(r22, r32);
    }

    public final D b() {
        D r02 = d();
        r02.getClass();
        if (D.m(r02, true) == false) goto L6;
        return r02;
    L6:
        throw new B0();
    }

    public final Object clone() {
        B r02 = (B) this.f10707a.j(5);
        r02.f10708b = d();
        return r02;
    }

    public final D d() {
        if (this.f10708b.n() == false) goto L5;
        D r02 = this.f10708b;
        r02.getClass();
        C0916m0 r12 = C0916m0.f10840c;
        r12.getClass();
        r12.a(r02.getClass()).b(r02);
        r02.o();
        return this.f10708b;
    L5:
        return this.f10708b;
    }

    public final void f() {
        if (this.f10708b.n() == true) goto L6;
        D r02 = this.f10707a.q();
        g(r02, this.f10708b);
        this.f10708b = r02;
        return;
    }
}
