package z3;

import T3.s0;
import T3.t0;
import c3.C0803o;
import y3.AbstractC1976o;

/* loaded from: classes.dex */
public final class k implements p {

    /* renamed from: a, reason: collision with root package name */
    public t0 f17152a;

    @Override // z3.p
    public final t0 a(t0 r42) {
        if (AbstractC1976o.h(r42) == false) goto L5;
        return r42;
    L5:
        if (AbstractC1976o.g(r42) == true) goto L10;
        s0 r43 = t0.T();
        r43.f();
        t0.E((t0) r43.f10708b, 0);
        return (t0) r43.b();
    L10:
        return r42;
    }

    @Override // z3.p
    public final t0 c(t0 r52, C0803o r6) {
        t0 r02 = a(r52);
        if (AbstractC1976o.h(r02) == false) goto L24;
        t0 r12 = this.f17152a;
        if (AbstractC1976o.h(r12) == false) goto L24;
        long r22 = r02.M();
        if (AbstractC1976o.g(r12) == false) goto L10;
        long r53 = (long) r12.K();
    L12:
        long r03 = r22 + r53;
        if (((r53 ^ r03) & (r22 ^ r03)) < 0) goto L16;
    L19:
        s0 r54 = t0.T();
        r54.f();
        t0.E((t0) r54.f10708b, r03);
        return (t0) r54.b();
    L16:
        if (r03 < 0) goto L18;
        r03 = Long.MIN_VALUE;
        goto L19
    L18:
        r03 = Long.MAX_VALUE;
        goto L19
    L10:
        if (AbstractC1976o.h(r12) == false) goto L21;
        r53 = r12.M();
        goto L12
    L21:
        D5.b.r("Expected 'operand' to be of Number type, but was " + r12.getClass().getCanonicalName(), new Object[0]);
        throw null;
    L24:
        if (AbstractC1976o.h(r02) == false) goto L27;
        double r04 = d() + r02.M();
        s0 r55 = t0.T();
        r55.i(r04);
        return (t0) r55.b();
    L27:
        D5.b.B(AbstractC1976o.g(r02), "Expected NumberValue to be of type DoubleValue, but was ", new Object[]{r52.getClass().getCanonicalName()});
        double r05 = d() + r02.K();
        s0 r56 = t0.T();
        r56.i(r05);
        return (t0) r56.b();
    }

    public final double d() {
        t0 r02 = this.f17152a;
        if (AbstractC1976o.g(r02) == false) goto L7;
        return r02.K();
    L7:
        if (AbstractC1976o.h(r02) == true) goto L9;
        D5.b.r("Expected 'operand' to be of Number type, but was " + r02.getClass().getCanonicalName(), new Object[0]);
        throw null;
    L9:
        return r02.M();
    }

    @Override // z3.p
    public final t0 b(t0 r12, t0 r22) {
        return r22;
    }
}
