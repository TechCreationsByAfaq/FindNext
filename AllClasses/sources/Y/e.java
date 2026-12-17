package y;

import B3.C0092q;
import C.C0102d;
import C.C0112n;
import C.r;
import L5.D;
import d4.AbstractC0984a;
import java.util.List;
import kotlin.jvm.internal.u;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1760m;
import u.C1761n;
import u.C1770x;
import u.U;
import u.m0;
import u.n0;
import u5.AbstractC1789i;
import x.C1894n0;
import x.EnumC1865P;
import x3.E;

/* loaded from: classes.dex */
public final class e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public u f17000a;

    /* renamed from: b, reason: collision with root package name */
    public int f17001b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f17002c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f17003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f17004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1894n0 f17005f;

    /* JADX WARN: Multi-variable type inference failed */
    public e(h r12, float r22, B5.c r32, C1894n0 r42, InterfaceC1690d r52) {
        this.f17002c = r12;
        this.f17003d = r22;
        this.f17004e = (kotlin.jvm.internal.m) r32;
        this.f17005f = r42;
        super(2, r52);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        ?? r32 = this.f17004e;
        return new e(this.f17002c, this.f17003d, r32, this.f17005f, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((e) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, java.util.List] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r21) {
        e r7 = this;
        EnumC1740a r9 = EnumC1740a.f15587a;
        int r02 = r7.f17001b;
        ?? r10 = r7.f17004e;
        h r13 = r7.f17002c;
        if (r02 == 0) goto L10;
        if (r02 == 1) goto L9;
        if (r02 != 2) goto L8;
        K2.h.R(r21);
        return r21;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        u r03 = r7.f17000a;
        K2.h.R(r21);
        u r6 = r03;
        EnumC1740a r8 = r9;
        Object r04 = r21;
    L28:
        C1760m r05 = (C1760m) r04;
        E r12 = r13.f17012a;
        float r22 = ((Number) r05.b()).floatValue();
        C0102d r32 = (C0102d) r12.f16866a;
        m r42 = r32.k().f715m;
        ?? r52 = r32.k().f705a;
        int r92 = r52.size();
        int r14 = 0;
        float r15 = Float.NEGATIVE_INFINITY;
        float r16 = Float.POSITIVE_INFINITY;
        List r53 = r52;
    L29:
        if (r14 >= r92) goto L41;
        C0112n r11 = (C0112n) r53.get(r14);
        C.E r122 = r32.k();
        List r18 = r53;
        EnumC1865P r54 = r122.f709e;
        int r19 = r92;
        EnumC1865P r93 = EnumC1865P.f16471a;
        r122.a();
        int r55 = r32.k().f710f;
        int r56 = r32.k().f708d;
        int r57 = r32.k().f706b;
        int r58 = r11.f843l;
        r32.l();
        r42.getClass();
        float r59 = r58 - 0;
        if (r59 > 0.0f) goto L36;
        if (r59 <= r15) goto L36;
        r15 = r59;
    L36:
        if (r59 < 0.0f) goto L40;
        if (r59 >= r16) goto L40;
        r16 = r59;
    L40:
        r14 = r14 + 1;
        r53 = r18;
        r92 = r19;
        goto L29
    L41:
        boolean r510 = true;
        if (r15 != Float.NEGATIVE_INFINITY) goto L45;
        r15 = r16;
    L45:
        if (r16 != Float.POSITIVE_INFINITY) goto L48;
        r16 = r15;
    L48:
        if (w3.b.b(r32) == 0.0f) goto L52;
        r510 = false;
    L52:
        if (r32.c() == true) goto L59;
        if (r510 == false) goto L55;
    L57:
        r16 = 0.0f;
        goto L59
    L55:
        if (w3.b.c(r32) == false) goto L57;
        r15 = 0.0f;
    L59:
        if (r32.a() == true) goto L66;
        if (r510 == false) goto L62;
    L65:
        float r33 = r16;
    L64:
        float r94 = 0.0f;
    L67:
        float r17 = ((Number) ((r) r12.f16867b).invoke(Float.valueOf(r22), Float.valueOf(r94), Float.valueOf(r33))).floatValue();
        if (r17 != r94) goto L71;
    L77:
        if (r17 != Float.POSITIVE_INFINITY) goto L80;
    L81:
        float r23 = 0.0f;
    L84:
        if (Float.isNaN(r23) == true) goto L90;
        r6.f12978a = r23;
        C1760m r34 = AbstractC1751d.i(r05, 0.0f, 30);
        U r43 = r13.f17014c;
        d r511 = new d(r6, r10, 0);
        r7.f17000a = null;
        r7.f17001b = 2;
        Object r06 = l.b(r7.f17005f, r23, r23, r34, r43, r511, this);
        if (r06 != r8) goto L99;
        return r8;
    L99:
        return r06;
    L90:
        throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
    L80:
        if (r17 == Float.NEGATIVE_INFINITY) goto L81;
        r23 = r17;
        goto L84
    L71:
        if (r17 == r33) goto L77;
        if (r17 == 0.0f) goto L77;
        throw new IllegalStateException(("Final Snapping Offset Should Be one of " + r94 + ", " + r33 + " or 0.0").toString());
    L62:
        if (w3.b.c(r32) == true) goto L65;
        r33 = 0.0f;
        goto L64
    L66:
        r94 = r15;
        r33 = r16;
        goto L67
    L10:
        K2.h.R(r21);
        C1770x r07 = r13.f17013b;
        m0 r110 = n0.f15798a;
        C0092q r111 = new C0092q(r07.f15863a, 16);
        C1761n r08 = new C1761n(0.0f);
        float r35 = r7.f17003d;
        float r09 = ((C1761n) r111.D(r08, new C1761n(r35))).f15797a;
        C0102d r112 = (C0102d) r13.f17012a.f16866a;
        int r44 = ((C.E) r112.f764o.getValue()).f707c + r112.m();
        if (r44 != 0) goto L14;
        EnumC1740a r162 = r9;
        float r010 = 0.0f;
    L24:
        if (Float.isNaN(r010) == true) goto L94;
        r6 = new u();
        float r113 = Math.signum(r35) * Math.abs(r010);
        r6.f12978a = r113;
        r10.invoke(new Float(r113));
        float r24 = r6.f12978a;
        d r45 = new d(r6, r10, 1);
        r7 = this;
        r7.f17000a = r6;
        r7.f17001b = 1;
        r04 = h.b(r7.f17002c, r7.f17005f, r24, r7.f17003d, r45, this);
        r8 = r162;
        if (r04 != r8) goto L28;
        return r8;
    L94:
        throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
    L14:
        if (r35 >= 0.0f) goto L16;
        int r25 = r112.f755d + 1;
    L17:
        int r011 = AbstractC0984a.w(((int) (r09 / r44)) + r25, 0, r112.l());
        r112.m();
        int r512 = ((C.E) r112.f764o.getValue()).f707c;
        long r142 = r25;
        long r114 = 1;
        r162 = r9;
        int r012 = Math.abs((AbstractC0984a.w(AbstractC0984a.w(r011, (int) AbstractC0984a.q(r142 - r114, 0), (int) AbstractC0984a.t(r142 + r114, 2147483647L)), 0, r112.l()) - r25) * r44) - r44;
        if (r012 >= 0) goto L20;
        r012 = 0;
    L20:
        if (r012 != 0) goto L22;
        r010 = r012;
        goto L24
    L22:
        r010 = Math.signum(r35) * r012;
        goto L24
    L16:
        r25 = r112.f755d;
        goto L17
    }
}
