package G;

import P.v1;
import k0.C1243c;
import l0.C1278f;
import l0.C1279g;
import l0.C1284l;
import n0.C1387b;
import o5.C1514n;
import u.C1750c;
import u.C1761n;
import x.S0;

/* renamed from: G.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0232d extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f2432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2433c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2434d;

    public C0232d(float r22, C1279g r32, C1284l r42) {
        this.f2431a = 0;
        this.f2432b = r22;
        this.f2433c = r32;
        this.f2434d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r14) {
        switch(this.f2431a) {
            case 0: goto L21;
            case 1: goto L14;
            default: goto L4;
        };
    L4:
        long r02 = ((Number) r14).longValue();
        S0 r142 = (S0) this.f2433c;
        if (r142.f16496b != Long.MIN_VALUE) goto L7;
        r142.f16496b = r02;
    L7:
        float r32 = r142.f16499e;
        C1761n r22 = new C1761n(r32);
        float r52 = this.f2432b;
        C1761n r9 = S0.f16494f;
        if (r52 != 0.0f) goto L11;
        long r33 = r142.f16495a.m(new C1761n(r32), r9, r142.f16497c);
    L10:
        long r10 = r33;
        float r12 = ((C1761n) r142.f16495a.g(r10, r22, r9, r142.f16497c)).f15797a;
        r142.f16497c = (C1761n) r142.f16495a.p(r10, r22, r9, r142.f16497c);
        r142.f16496b = r02;
        float r03 = r142.f16499e - r12;
        r142.f16499e = r12;
        ((B5.c) this.f2434d).invoke(Float.valueOf(r03));
        return C1514n.f14137a;
    L11:
        r33 = D5.b.N((r02 - r142.f16496b) / r52);
        goto L10
    L14:
        B0.N r143 = (B0.N) r14;
        C1750c r04 = ((v1) this.f2434d).f5468v;
        if (r04 == null) goto L18;
        float r05 = ((Number) r04.c()).floatValue();
    L19:
        B0.N.f(r143, (B0.O) this.f2433c, (int) r05, 0);
        return C1514n.f14137a;
    L18:
        r05 = this.f2432b;
        goto L19
    L21:
        D0.H r144 = (D0.H) r14;
        r144.a();
        float r06 = this.f2432b;
        C1279g r13 = (C1279g) this.f2433c;
        C1284l r23 = (C1284l) this.f2434d;
        C1387b r145 = r144.f1091a;
        C1278f r34 = r145.f13598b;
        long r42 = r34.z();
        r34.o().p();
        C.y r6 = (C.y) r34.f13045a;     // Catch: Throwable -> L25
        r6.A(r06, 0.0f);     // Catch: Throwable -> L25
        l0.r r07 = ((C1278f) r6.f877b).o();     // Catch: Throwable -> L25
        r07.i(C1243c.d(0), C1243c.e(0));     // Catch: Throwable -> L25
        r07.k();     // Catch: Throwable -> L25
        r07.i(-C1243c.d(0), -C1243c.e(0));     // Catch: Throwable -> L25
        r145.d(r13, r23);     // Catch: Throwable -> L25
        f5.f.z(r34, r42);
        return C1514n.f14137a;
    L25:
        th = move-exception;
        f5.f.z(r34, r42);
        throw th;
    }

    public C0232d(B0.O r22, v1 r32, float r42) {
        this.f2431a = 1;
        this.f2433c = r22;
        this.f2434d = r32;
        this.f2432b = r42;
        super(1);
    }

    public C0232d(S0 r22, float r32, B5.c r42) {
        this.f2431a = 2;
        this.f2433c = r22;
        this.f2432b = r32;
        this.f2434d = r42;
        super(1);
    }
}
