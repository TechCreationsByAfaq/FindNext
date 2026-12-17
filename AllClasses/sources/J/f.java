package J;

import D0.AbstractC0124f;
import M0.C0327f;
import M0.F;
import M0.G;
import M0.J;
import M0.n;
import T3.A;
import Y0.k;
import a.AbstractC0552a;
import java.util.List;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import l0.C1292u;
import o5.C1514n;
import p5.C1553s;

/* loaded from: classes.dex */
public final class f extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3054b;

    public /* synthetic */ f(g r12, int r22) {
        this.f3053a = r22;
        this.f3054b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r29) {
        switch(this.f3053a) {
            case 0: goto L20;
            case 1: goto L9;
            default: goto L4;
        };
    L4:
        boolean r12 = ((Boolean) r29).booleanValue();
        g r22 = this.f3054b;
        e r32 = r22.f3057C;
        if (r32 == null) goto L41;
        r32.f3051c = r12;
        AbstractC0124f.p(r22);
        AbstractC0124f.o(r22);
        AbstractC0124f.n(r22);
        return Boolean.TRUE;
    L41:
        return Boolean.FALSE;
    L9:
        String r33 = ((C0327f) r29).f3739a;
        g r13 = this.f3054b;
        e r23 = r13.f3057C;
        if (r23 != null) goto L12;
        e r10 = new e(r13.f3058s, r33);
        d r11 = new d(r33, r13.f3059t, r13.f3060u, r13.f3061v, r13.f3062w, r13.f3063x, r13.f3064y);
        r11.c(r13.u0().f3040i);
        r10.f3052d = r11;
        r13.f3057C = r10;
    L18:
        AbstractC0124f.p(r13);
        AbstractC0124f.o(r13);
        AbstractC0124f.n(r13);
        return Boolean.TRUE;
    L12:
        if (l.c(r33, r23.f3050b) == true) goto L18;
        r23.f3050b = r33;
        d r24 = r23.f3052d;
        if (r24 == null) goto L18;
        J r52 = r13.f3059t;
        R0.d r6 = r13.f3060u;
        int r7 = r13.f3061v;
        boolean r8 = r13.f3062w;
        int r9 = r13.f3063x;
        int r102 = r13.f3064y;
        r24.f3033a = r33;
        r24.f3034b = r52;
        r24.f3035c = r6;
        r24.f3036d = r7;
        r24.f3037e = r8;
        r24.f3038f = r9;
        r24.g = r102;
        r24.j = null;
        r24.f3044n = null;
        r24.f3045o = null;
        r24.f3047q = -1;
        r24.f3048r = -1;
        r24.f3046p = AbstractC0552a.E(0, 0, 0, 0);
        r24.f3042l = I2.b.g(0, 0);
        r24.f3041k = false;
        C1514n r42 = C1514n.f14137a;
        goto L18
    L20:
        List r14 = (List) r29;
        g r25 = this.f3054b;
        d r34 = r25.u0();
        J r26 = J.e(r25.f3059t, C1292u.g, 0, null, 0, 0, 0, 16777214);
        k r43 = r34.f3045o;
        if (r43 != null) goto L23;
    L22:
        G r103 = null;
    L33:
        if (r103 == null) goto L35;
        r14.add(r103);
        G r53 = r103;
    L36:
        if (r53 == null) goto L38;
        boolean r15 = true;
    L40:
        return Boolean.valueOf(r15);
    L38:
        r15 = false;
        goto L40
    L35:
        r53 = null;
        goto L36
    L23:
        Y0.b r62 = r34.f3040i;
        if (r62 == null) goto L22;
        C0327f r72 = new C0327f(6, r34.f3033a, null);
        if (r34.j == null) goto L22;
        if (r34.f3044n == null) goto L22;
        long r82 = Y0.a.a(r34.f3046p, 0, 0, 0, 0, 10);
        C1553s r122 = C1553s.f14914a;
        int r132 = r34.f3038f;
        boolean r142 = r34.f3037e;
        int r152 = r34.f3036d;
        R0.d r54 = r34.f3035c;
        r103 = new G(new F(r72, r26, r122, r132, r142, r152, r62, r43, r54, r82), new n(new B3.G(r72, r26, r122, r62, r54), r82, r34.f3038f, A.u(r34.f3036d, 2)), r34.f3042l);
        goto L33
    }
}
