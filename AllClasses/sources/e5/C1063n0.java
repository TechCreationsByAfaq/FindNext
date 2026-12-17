package e5;

import B3.C0092q;
import c5.C0828p;
import c5.InterfaceC0821i;
import d4.AbstractC0984a;
import j5.C1233a;

/* renamed from: e5.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1063n0 implements InterfaceC1079t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1079t f11739a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1066o0 f11740b;

    public C1063n0(C1066o0 r12, InterfaceC1079t r22) {
        this.f11740b = r12;
        this.f11739a = r22;
    }

    @Override // e5.d2
    public final void a(InterfaceC0821i r22) {
        this.f11739a.a(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void b(int r22) {
        this.f11739a.b(r22);
    }

    @Override // e5.d2
    public final void c(int r22) {
        this.f11739a.c(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void d(int r22) {
        this.f11739a.d(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void e(InterfaceC1085v r32) {
        C0092q r02 = this.f11740b.f11747b;
        ((B0) r02.f648b).m();
        ((e2) r02.f649c).e();
        g2 r03 = new g2(2, this, r32);
        this.f11739a.e(r03);
    }

    @Override // e5.InterfaceC1079t
    public final void f(c5.r r22) {
        this.f11739a.f(r22);
    }

    @Override // e5.d2
    public final void flush() {
        this.f11739a.flush();
    }

    @Override // e5.d2
    public final boolean g() {
        return this.f11739a.g();
    }

    @Override // e5.InterfaceC1079t
    public final void h(S.P0 r22) {
        this.f11739a.h(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void i(c5.j0 r22) {
        this.f11739a.i(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void j(C0828p r22) {
        this.f11739a.j(r22);
    }

    @Override // e5.d2
    public final void k() {
        this.f11739a.k();
    }

    @Override // e5.d2
    public final void l(C1233a r22) {
        this.f11739a.l(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void m() {
        this.f11739a.m();
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11739a, "delegate");
        return r02.toString();
    }
}
