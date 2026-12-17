package l0;

import android.graphics.ColorSpace;
import m0.AbstractC1336c;
import m0.C1337d;
import m0.C1349p;
import m0.C1350q;
import m0.C1351r;
import m0.C1352s;
import m0.InterfaceC1342i;

/* renamed from: l0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1272A {
    /* JADX WARN: Type inference failed for: r6v0, types: [l0.y] */
    /* JADX WARN: Type inference failed for: r7v0, types: [l0.y] */
    public static final ColorSpace a(AbstractC1336c r20) {
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13332c) == false) goto L6;
        return AbstractC1294w.l(com.mapbox.common.location.e.d());
    L6:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13342o) == false) goto L9;
        return AbstractC1294w.l(AbstractC1294w.f());
    L9:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13343p) == false) goto L12;
        return AbstractC1294w.l(AbstractC1294w.v());
    L12:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13340m) == false) goto L15;
        return AbstractC1294w.l(AbstractC1294w.y());
    L15:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13336h) == false) goto L18;
        return AbstractC1294w.l(AbstractC1294w.A());
    L18:
        if (kotlin.jvm.internal.l.c(r20, C1337d.g) == false) goto L21;
        return AbstractC1294w.l(AbstractC1294w.C());
    L21:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13345r) == false) goto L24;
        return AbstractC1294w.l(AbstractC1295x.b());
    L24:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13344q) == false) goto L27;
        return AbstractC1294w.l(AbstractC1295x.i());
    L27:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13337i) == false) goto L30;
        return AbstractC1294w.l(AbstractC1295x.l());
    L30:
        if (kotlin.jvm.internal.l.c(r20, C1337d.j) == false) goto L33;
        return AbstractC1294w.l(AbstractC1295x.m());
    L33:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13334e) == false) goto L36;
        return AbstractC1294w.l(AbstractC1295x.n());
    L36:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13335f) == false) goto L39;
        return AbstractC1294w.l(AbstractC1295x.o());
    L39:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13333d) == false) goto L42;
        return AbstractC1294w.l(AbstractC1295x.p());
    L42:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13338k) == false) goto L45;
        return AbstractC1294w.l(com.mapbox.common.location.e.v());
    L45:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13341n) == false) goto L48;
        return AbstractC1294w.l(com.mapbox.common.location.e.A());
    L48:
        if (kotlin.jvm.internal.l.c(r20, C1337d.f13339l) == false) goto L51;
        return AbstractC1294w.l(AbstractC1294w.s());
    L51:
        if ((r20 instanceof C1350q) == false) goto L61;
        C1350q r12 = (C1350q) r20;
        float[] r52 = r12.f13374d.a();
        C1351r r22 = r12.g;
        if (r22 == null) goto L55;
        AbstractC1295x.f();
        double r32 = r22.g;
        double r14 = r22.f13386a;
        ColorSpace.Rgb.TransferParameters r23 = AbstractC1294w.g(r22.f13387b, r22.f13388c, r22.f13389d, r22.f13390e, r22.f13391f, r32, r14);
    L56:
        if (r23 == null) goto L58;
        AbstractC1295x.k();
        ColorSpace.Rgb r02 = AbstractC1294w.j(r20.f13327a, r12.f13377h, r52, r23);
    L78:
        return AbstractC1294w.m(r02);
    L58:
        AbstractC1295x.k();
        String r33 = r20.f13327a;
        final C1349p r24 = r12.f13380l;
        final int r42 = 0;
        ?? r6 = new y(r24, r42);
        final C1349p r25 = r12.f13383o;
        final int r43 = 1;
        ?? r7 = new y(r25, r43);
        C1350q r03 = (C1350q) r20;
        float r8 = r03.f13375e;
        float r9 = r03.f13376f;
        r02 = AbstractC1294w.k(r33, r12.f13377h, r52, r6, r7, r8, r9);
        goto L78
    L55:
        r23 = null;
        goto L56
    L61:
        return AbstractC1294w.l(com.mapbox.common.location.e.d());
    }

    public static final AbstractC1336c b(final ColorSpace r24) {
        int r12 = AbstractC1294w.e(r24);
        if (r12 != AbstractC1294w.c(com.mapbox.common.location.e.d())) goto L6;
        return C1337d.f13332c;
    L6:
        if (r12 != AbstractC1294w.c(AbstractC1294w.f())) goto L9;
        return C1337d.f13342o;
    L9:
        if (r12 != AbstractC1294w.c(AbstractC1294w.v())) goto L12;
        return C1337d.f13343p;
    L12:
        if (r12 != AbstractC1294w.c(AbstractC1294w.y())) goto L15;
        return C1337d.f13340m;
    L15:
        if (r12 != AbstractC1294w.c(AbstractC1294w.A())) goto L18;
        return C1337d.f13336h;
    L18:
        if (r12 != AbstractC1294w.c(AbstractC1294w.C())) goto L21;
        return C1337d.g;
    L21:
        if (r12 != AbstractC1294w.c(AbstractC1295x.b())) goto L24;
        return C1337d.f13345r;
    L24:
        if (r12 != AbstractC1294w.c(AbstractC1295x.i())) goto L27;
        return C1337d.f13344q;
    L27:
        if (r12 != AbstractC1294w.c(AbstractC1295x.l())) goto L30;
        return C1337d.f13337i;
    L30:
        if (r12 != AbstractC1294w.c(AbstractC1295x.m())) goto L33;
        return C1337d.j;
    L33:
        if (r12 != AbstractC1294w.c(AbstractC1295x.n())) goto L36;
        return C1337d.f13334e;
    L36:
        if (r12 != AbstractC1294w.c(AbstractC1295x.o())) goto L39;
        return C1337d.f13335f;
    L39:
        if (r12 != AbstractC1294w.c(AbstractC1295x.p())) goto L42;
        return C1337d.f13333d;
    L42:
        if (r12 != AbstractC1294w.c(com.mapbox.common.location.e.v())) goto L45;
        return C1337d.f13338k;
    L45:
        if (r12 != AbstractC1294w.c(com.mapbox.common.location.e.A())) goto L48;
        return C1337d.f13341n;
    L48:
        if (r12 != AbstractC1294w.c(AbstractC1294w.s())) goto L51;
        return C1337d.f13339l;
    L51:
        if (AbstractC1294w.o(r24) == false) goto L62;
        ColorSpace.Rgb.TransferParameters r13 = AbstractC1294w.h(AbstractC1294w.i(r24));
        if (AbstractC1294w.p(AbstractC1294w.i(r24)).length != 3) goto L56;
        float r32 = AbstractC1294w.p(AbstractC1294w.i(r24))[0];
        float r42 = AbstractC1294w.p(AbstractC1294w.i(r24))[1];
        float r6 = (r32 + r42) + AbstractC1294w.p(AbstractC1294w.i(r24))[2];
        C1352s r22 = new C1352s(r32 / r6, r42 / r6);
    L55:
        C1352s r8 = r22;
        if (r13 == null) goto L59;
        C1351r r14 = new C1351r(AbstractC1294w.a(r13), AbstractC1294w.q(r13), AbstractC1294w.u(r13), AbstractC1294w.x(r13), AbstractC1294w.z(r13), AbstractC1294w.B(r13), AbstractC1294w.D(r13));
    L60:
        String r62 = AbstractC1294w.n(AbstractC1294w.i(r24));
        float[] r7 = AbstractC1294w.t(AbstractC1294w.i(r24));
        float[] r9 = AbstractC1294w.w(AbstractC1294w.i(r24));
        final int r23 = 0;
        InterfaceC1342i r10 = new z(r24, r23);
        final int r25 = 1;
        return new C1350q(r62, r7, r8, r9, r10, new z(r24, r25), AbstractC1294w.b(r24), AbstractC1294w.r(r24), r14, AbstractC1294w.d(AbstractC1294w.i(r24)));
    L59:
        r14 = null;
        goto L60
    L56:
        r22 = new C1352s(AbstractC1294w.p(AbstractC1294w.i(r24))[0], AbstractC1294w.p(AbstractC1294w.i(r24))[1]);
        goto L55
    L62:
        return C1337d.f13332c;
    }
}
