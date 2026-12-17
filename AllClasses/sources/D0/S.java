package D0;

import B0.InterfaceC0066p;
import java.util.LinkedHashMap;
import o5.C1514n;

/* loaded from: classes.dex */
public abstract class S extends Q implements B0.E {

    /* renamed from: q, reason: collision with root package name */
    public final d0 f1177q;

    /* renamed from: r, reason: collision with root package name */
    public long f1178r;

    /* renamed from: s, reason: collision with root package name */
    public LinkedHashMap f1179s;

    /* renamed from: t, reason: collision with root package name */
    public final B0.D f1180t;

    /* renamed from: u, reason: collision with root package name */
    public B0.G f1181u;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedHashMap f1182v;

    public S(d0 r32) {
        this.f1177q = r32;
        this.f1178r = 0;
        this.f1180t = new B0.D(this);
        this.f1182v = new LinkedHashMap();
    }

    public static final void r0(S r22, B0.G r32) {
        if (r32 == null) goto L4;
        r22.b0(I2.b.g(r32.o(), r32.g()));
        C1514n r02 = C1514n.f14137a;
    L5:
        if (r02 != null) goto L8;
        r22.b0(0);
    L8:
        if (kotlin.jvm.internal.l.c(r22.f1181u, r32) == true) goto L22;
        if (r32 == null) goto L22;
        LinkedHashMap r03 = r22.f1179s;
        if (r03 == null) goto L15;
        if (r03.isEmpty() == true) goto L15;
    L17:
        if (kotlin.jvm.internal.l.c(r32.p(), r22.f1179s) == true) goto L22;
        K r04 = r22.f1177q.f1242q.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r04);
        r04.f1111v.f();
        LinkedHashMap r05 = r22.f1179s;
        if (r05 != null) goto L21;
        r05 = new LinkedHashMap();
        r22.f1179s = r05;
    L21:
        r05.clear();
        r05.putAll(r32.p());
    L15:
        if (r32.p().isEmpty() == false) goto L17;
    L22:
        r22.f1181u = r32;
        return;
    L4:
        r02 = null;
        goto L5
    }

    @Override // B0.O
    public final void a0(long r12, float r32, B5.c r42) {
        t0(r12);
        if (this.f1172l == false) goto L5;
        return;
    L5:
        s0();
    }

    @Override // Y0.b
    public final float b() {
        return this.f1177q.b();
    }

    @Override // B0.InterfaceC0063m
    public final Y0.k getLayoutDirection() {
        return this.f1177q.f1242q.f1080x;
    }

    @Override // D0.Q
    public final Q i0() {
        d0 r02 = this.f1177q.f1243r;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.B0();
    }

    @Override // B0.O, B0.E
    public final Object j() {
        return this.f1177q.j();
    }

    @Override // D0.Q
    public final InterfaceC0066p j0() {
        return this.f1180t;
    }

    @Override // D0.Q
    public final boolean k0() {
        if (this.f1181u == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // D0.Q
    public final F l0() {
        return this.f1177q.f1242q;
    }

    @Override // D0.Q
    public final B0.G m0() {
        B0.G r02 = this.f1181u;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // Y0.b
    public final float n() {
        return this.f1177q.n();
    }

    @Override // D0.Q
    public final Q n0() {
        d0 r02 = this.f1177q.f1244s;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.B0();
    }

    @Override // D0.Q
    public final long o0() {
        return this.f1178r;
    }

    @Override // D0.Q, B0.InterfaceC0063m
    public final boolean q() {
        return true;
    }

    @Override // D0.Q
    public final void q0() {
        a0(this.f1178r, 0.0f, null);
    }

    public void s0() {
        m0().q();
    }

    public final void t0(long r32) {
        if (Y0.h.a(this.f1178r, r32) == true) goto L9;
        this.f1178r = r32;
        d0 r33 = this.f1177q;
        K r42 = r33.f1242q.f1053C.f1162s;
        if (r42 == null) goto L7;
        r42.i0();
    L7:
        Q.p0(r33);
    L9:
        if (this.f1173m == true) goto L12;
        g0(new n0(m0(), this));
        return;
    }

    public final long u0(S r6, boolean r7) {
        long r02 = 0;
        S r22 = this;
    L4:
        if (r22.equals(r6) == true) goto L10;
        if (r22.f1171f == false) goto L8;
        if (r7 == false) goto L8;
    L9:
        d0 r23 = r22.f1177q.f1244s;
        kotlin.jvm.internal.l.d(r23);
        r22 = r23.B0();
        kotlin.jvm.internal.l.d(r22);
    L8:
        r02 = Y0.h.c(r02, r22.f1178r);
        goto L9
    L10:
        return r02;
    }
}
