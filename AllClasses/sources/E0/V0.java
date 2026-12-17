package E0;

import B.C0045n;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import l0.AbstractC1273a;
import l0.C1275c;
import l0.C1290s;

/* loaded from: classes.dex */
public final class V0 implements C0 {

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f1946a;

    public V0() {
        this.f1946a = Q.d();
    }

    @Override // E0.C0
    public final void A() {
        RenderNode r02 = this.f1946a;
        if (l0.M.o(1) == false) goto L6;
        AbstractC1273a.s(r02);
        o0.f.e(r02);
        return;
    L6:
        if (l0.M.o(2) == false) goto L8;
        o0.f.n(r02);
        o0.f.r(r02);
        return;
    L8:
        o0.f.n(r02);
        o0.f.e(r02);
    }

    @Override // E0.C0
    public final void B(int r22) {
        o0.f.g(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void C(float r22) {
        o0.f.s(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void D(float r22) {
        o0.f.f(this.f1946a, r22);
    }

    @Override // E0.C0
    public final boolean E() {
        return Q.A(this.f1946a);
    }

    @Override // E0.C0
    public final void F(int r22) {
        Q.n(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void G(boolean r22) {
        AbstractC1273a.n(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void H(Outline r22) {
        AbstractC1273a.m(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void I(int r22) {
        o0.f.p(this.f1946a, r22);
    }

    @Override // E0.C0
    public final boolean J() {
        return Q.s(this.f1946a);
    }

    @Override // E0.C0
    public final void K(Matrix r22) {
        o0.f.i(this.f1946a, r22);
    }

    @Override // E0.C0
    public final float L() {
        return Q.u(this.f1946a);
    }

    @Override // E0.C0
    public final float a() {
        return Q.a(this.f1946a);
    }

    @Override // E0.C0
    public final void b() {
        o0.f.u(this.f1946a);
    }

    @Override // E0.C0
    public final void c(float r22) {
        AbstractC1273a.t(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void d() {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        W0.f1948a.a(this.f1946a, null);
        return;
    }

    @Override // E0.C0
    public final int e() {
        return Q.D(this.f1946a);
    }

    @Override // E0.C0
    public final void f() {
        o0.f.D(this.f1946a);
    }

    @Override // E0.C0
    public final int g() {
        return Q.C(this.f1946a);
    }

    @Override // E0.C0
    public final void h() {
        o0.f.B(this.f1946a);
    }

    @Override // E0.C0
    public final void i(float r22) {
        AbstractC1273a.w(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void j() {
        AbstractC1273a.k(this.f1946a);
    }

    @Override // E0.C0
    public final void k() {
        o0.f.A(this.f1946a);
    }

    @Override // E0.C0
    public final void l() {
        o0.f.C(this.f1946a);
    }

    @Override // E0.C0
    public final void m(float r22) {
        AbstractC1273a.l(this.f1946a, r22);
    }

    @Override // E0.C0
    public final int n() {
        return Q.v(this.f1946a);
    }

    @Override // E0.C0
    public final int o() {
        return Q.B(this.f1946a);
    }

    @Override // E0.C0
    public final void p(float r22) {
        o0.f.v(this.f1946a, r22);
    }

    @Override // E0.C0
    public final boolean q() {
        return o0.f.m(this.f1946a);
    }

    @Override // E0.C0
    public final void r(int r22) {
        Q.x(this.f1946a, r22);
    }

    @Override // E0.C0
    public final int s() {
        return Q.z(this.f1946a);
    }

    @Override // E0.C0
    public final boolean t() {
        return Q.y(this.f1946a);
    }

    @Override // E0.C0
    public final void u(Canvas r22) {
        r1.i0.h(r22, this.f1946a);
    }

    @Override // E0.C0
    public final int v() {
        return Q.b(this.f1946a);
    }

    @Override // E0.C0
    public final void w(C1290s r42, l0.L r52, C0045n r6) {
        RecordingCanvas r02 = r1.i0.c(this.f1946a);
        C1275c r12 = r42.f13064a;
        Canvas r22 = r12.f13040a;
        r12.f13040a = r02;
        if (r52 == null) goto L5;
        r12.p();
        r12.s(r52);
    L5:
        r6.invoke(r12);
        if (r52 == null) goto L8;
        r12.m();
    L8:
        r42.f13064a.f13040a = r22;
        r1.i0.i(this.f1946a);
    }

    @Override // E0.C0
    public final void x(float r22) {
        o0.f.o(this.f1946a, r22);
    }

    @Override // E0.C0
    public final void y(boolean r22) {
        o0.f.j(this.f1946a, r22);
    }

    @Override // E0.C0
    public final boolean z(int r22, int r32, int r42, int r52) {
        return Q.t(this.f1946a, r22, r32, r42, r52);
    }
}
