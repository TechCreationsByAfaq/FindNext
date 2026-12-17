package com.google.protobuf;

import A.AbstractC0028w;
import K.C0272m;
import u.AbstractC1756i;

/* renamed from: com.google.protobuf.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0904g0 implements InterfaceC0927s0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0891a f10811a;

    /* renamed from: b, reason: collision with root package name */
    public final D0 f10812b;

    /* renamed from: c, reason: collision with root package name */
    public final C0932v f10813c;

    public C0904g0(D0 r12, C0932v r22, AbstractC0891a r32) {
        this.f10812b = r12;
        r22.getClass();
        this.f10813c = r22;
        this.f10811a = r32;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void a(Object r22, Object r32) {
        AbstractC0929t0.A(this.f10812b, r22, r32);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void b(Object r22) {
        this.f10812b.getClass();
        D0.b(r22);
        this.f10813c.getClass();
        AbstractC0028w.s(r22);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final boolean c(Object r22) {
        this.f10813c.getClass();
        AbstractC0028w.s(r22);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final D d() {
        AbstractC0891a r02 = this.f10811a;
        if ((r02 instanceof D) == false) goto L7;
        return ((D) r02).q();
    L7:
        return ((B) ((D) r02).j(5)).d();
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final int e(D r8) {
        this.f10812b.getClass();
        C0 r82 = r8.unknownFields;
        int r02 = r82.f10714d;
        if (r02 != (-1)) goto L12;
        int r03 = 0;
        int r12 = 0;
    L7:
        if (r03 >= r82.f10711a) goto L9;
        int r22 = r82.f10712b[r03] >>> 3;
        AbstractC0911k r42 = (AbstractC0911k) r82.f10713c[r03];
        r12 = r12 + (r.Y(3, r42) + (r.q0(2, r22) + (r.p0(1) * 2)));
        r03 = r03 + 1;
        goto L7
    L9:
        r82.f10714d = r12;
        return r12;
    L12:
        return r02;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void f(Object r12, byte[] r22, int r32, int r42, A.G r52) {
        D r23 = (D) r12;
        if (r23.unknownFields != C0.f10710f) goto L6;
        r23.unknownFields = C0.c();
    L6:
        throw AbstractC1756i.d(r12);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void g(Object r12, X r22) {
        this.f10813c.getClass();
        AbstractC0028w.s(r12);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final boolean h(D r22, D r32) {
        this.f10812b.getClass();
        if (r22.unknownFields.equals(r32.unknownFields) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void i(Object r12, C0272m r22, C0930u r32) {
        this.f10812b.getClass();
        D0.a(r12);
        this.f10813c.getClass();
        r12.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final int j(D r22) {
        this.f10812b.getClass();
        return r22.unknownFields.hashCode();
    }
}
