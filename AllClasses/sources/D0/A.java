package D0;

import B0.C0062l;
import e0.AbstractC1005p;
import l0.C1292u;
import o0.C1485b;

/* loaded from: classes.dex */
public final class A extends d0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final O5.K f1043Q = null;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC0142y f1044O;

    /* renamed from: P, reason: collision with root package name */
    public C0143z f1045P;

    static {
        O5.K r02 = l0.M.g();
        r02.h(C1292u.f13069e);
        r02.n(1.0f);
        r02.o(1);
        f1043Q = r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public A(F r22, InterfaceC0142y r32) {
        super(r22);
        this.f1044O = r32;
        C0143z r02 = null;
        if (r22.f1064c == null) goto L5;
        r02 = new C0143z(this);
    L5:
        this.f1045P = r02;
        if ((((AbstractC1005p) r32).f11168a.f11170c & 512) != 0) goto L9;
        return;
    L9:
        throw new ClassCastException();
    }

    @Override // D0.d0
    public final S B0() {
        return this.f1045P;
    }

    @Override // D0.d0
    public final AbstractC1005p D0() {
        return ((AbstractC1005p) this.f1044O).f11168a;
    }

    @Override // D0.d0
    public final void P0(l0.r r22, C1485b r32) {
        d0 r02 = this.f1243r;
        kotlin.jvm.internal.l.d(r02);
        r02.v0(r22, r32);
        if (((E0.B) I.a(this.f1242q)).getShowLayoutBounds() == false) goto L6;
        w0(r22, f1043Q);
        return;
    }

    @Override // B0.E
    public final int R(int r32) {
        InterfaceC0142y r02 = this.f1044O;
        d0 r12 = this.f1243r;
        kotlin.jvm.internal.l.d(r12);
        return r02.a(this, r12, r32);
    }

    @Override // B0.E
    public final int T(int r32) {
        InterfaceC0142y r02 = this.f1044O;
        d0 r12 = this.f1243r;
        kotlin.jvm.internal.l.d(r12);
        return r02.f(this, r12, r32);
    }

    @Override // B0.E
    public final int U(int r32) {
        InterfaceC0142y r02 = this.f1044O;
        d0 r12 = this.f1243r;
        kotlin.jvm.internal.l.d(r12);
        return r02.d(this, r12, r32);
    }

    @Override // B0.E
    public final B0.O a(long r32) {
        d0(r32);
        InterfaceC0142y r02 = this.f1044O;
        d0 r12 = this.f1243r;
        kotlin.jvm.internal.l.d(r12);
        S0(r02.g(this, r12, r32));
        N0();
        return this;
    }

    @Override // B0.O
    public final void a0(long r12, float r32, B5.c r42) {
        Q0(r12, r32, r42);
        if (this.f1172l == true) goto L7;
        O0();
        m0().q();
        kotlin.jvm.internal.l.d(this.f1243r);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(InterfaceC0142y r22) {
        if (r22.equals(this.f1044O) == false) goto L5;
    L9:
        this.f1044O = r22;
        return;
    L5:
        if ((((AbstractC1005p) r22).f11168a.f11170c & 512) == 0) goto L9;
        throw new ClassCastException();
    }

    @Override // B0.E
    public final int c(int r32) {
        InterfaceC0142y r02 = this.f1044O;
        d0 r12 = this.f1243r;
        kotlin.jvm.internal.l.d(r12);
        return r02.h(this, r12, r32);
    }

    @Override // D0.Q
    public final int e0(C0062l r22) {
        C0143z r02 = this.f1045P;
        if (r02 == null) goto L9;
        Integer r23 = (Integer) r02.f1182v.get(r22);
        if (r23 != null) goto L10;
        return Integer.MIN_VALUE;
    L10:
        return r23.intValue();
    L9:
        return AbstractC0124f.c(this, r22);
    }

    @Override // D0.d0
    public final void y0() {
        if (this.f1045P != null) goto L6;
        this.f1045P = new C0143z(this);
        return;
    }
}
