package B;

import A.e0;
import B0.Z;
import G.C0244p;
import G.W;
import S.Q0;
import S.X;
import c5.p0;
import o5.C1514n;
import u.AbstractC1751d;
import u.AbstractC1756i;
import u.C1758k;
import u.a0;
import x.C1894n0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f369b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f370c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f372e;

    public /* synthetic */ r(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f368a = r52;
        this.f369b = r12;
        this.f370c = r22;
        this.f371d = r32;
        this.f372e = r42;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r14v24, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r14) {
        switch(this.f368a) {
            case 0: goto L56;
            case 1: goto L51;
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        C1758k r142 = (C1758k) r14;
        float r02 = ((Number) r142.f15781e.getValue()).floatValue();
        kotlin.jvm.internal.u r12 = (kotlin.jvm.internal.u) this.f369b;
        float r03 = r02 - r12.f12978a;
        float r22 = ((C1894n0) this.f370c).a(r03);
        r12.f12978a = ((Number) r142.f15781e.getValue()).floatValue();
        ((kotlin.jvm.internal.u) this.f371d).f12978a = ((Number) r142.f15777a.f15796b.invoke(r142.f15782f)).floatValue();
        if (Math.abs(r03 - r22) <= 0.5f) goto L7;
        r142.f15784i.setValue(Boolean.FALSE);
        r142.f15780d.invoke();
    L7:
        ((p0) this.f372e).getClass();
        return C1514n.f14137a;
    L9:
        long r04 = ((Number) r14).longValue();
        Q0 r143 = (Q0) ((X) this.f369b).getValue();
        if (r143 == null) goto L12;
        long r23 = ((Number) r143.getValue()).longValue();
    L13:
        u.J r144 = (u.J) this.f370c;
        long r42 = r144.f15626c;
        U.d r52 = r144.f15624a;
        L5.D r7 = (L5.D) this.f372e;
        int r8 = 0;
        kotlin.jvm.internal.u r9 = (kotlin.jvm.internal.u) this.f371d;
        if (r42 != Long.MIN_VALUE) goto L16;
    L18:
        r144.f15626c = r04;
        int r05 = r52.f6956c;
        if (r05 <= 0) goto L23;
        Object[] r13 = r52.f6954a;
        int r43 = 0;
    L21:
        ((u.G) r13[r43]).f15615l = true;
        r43 = r43 + 1;
        if (r43 < r05) goto L21;
    L23:
        r9.f12978a = AbstractC1751d.k(r7.d());
    L24:
        float r06 = r9.f12978a;
        if (r06 != 0.0f) goto L32;
        int r145 = r52.f6956c;
        if (r145 <= 0) goto L50;
        Object[] r07 = r52.f6954a;
    L29:
        u.G r15 = (u.G) r07[r8];
        r15.f15612d.setValue(r15.f15613e.f15686c);
        r15.f15615l = true;
        r8 = r8 + 1;
        if (r8 < r145) goto L29;
    L50:
        return C1514n.f14137a;
    L32:
        long r08 = (long) ((r23 - r144.f15626c) / r06);
        int r24 = r52.f6956c;
        if (r24 <= 0) goto L47;
        Object[] r32 = r52.f6954a;
        boolean r53 = true;
        int r44 = 0;
    L35:
        u.G r72 = (u.G) r32[r44];
        if (r72.f15614f == true) goto L42;
        u.J r92 = r72.f15617n;
        r92.f15625b.setValue(Boolean.FALSE);
        if (r72.f15615l == false) goto L40;
        r72.f15615l = false;
        r72.f15616m = r08;
    L40:
        long r93 = r08 - r72.f15616m;
        r72.f15612d.setValue(r72.f15613e.c(r93));
        a0 r11 = r72.f15613e;
        r11.getClass();
        r72.f15614f = AbstractC1756i.a(r11, r93);
    L42:
        if (r72.f15614f == true) goto L44;
        r53 = false;
    L44:
        r44 = r44 + 1;
        if (r44 < r24) goto L35;
    L48:
        r144.f15627d.setValue(Boolean.valueOf(!r53));
        goto L50
    L47:
        r53 = true;
        goto L48
    L16:
        if (r9.f12978a != AbstractC1751d.k(r7.d())) goto L18;
    L12:
        r23 = r04;
        goto L13
    L51:
        S.F r146 = (S.F) r14;
        W r147 = (W) this.f369b;
        if (r147.b() == false) goto L55;
        kotlin.jvm.internal.x r09 = new kotlin.jvm.internal.x();
        e0 r16 = new e0(r147.f2384d, r147.f2398t, r09, 5);
        S0.C r25 = (S0.C) this.f370c;
        S0.w r33 = r25.f6628a;
        r33.a((S0.B) this.f371d, (S0.m) this.f372e, r16, r147.f2399u);
        S0.I r17 = new S0.I(r25, r33);
        r25.f6629b.set(r17);
        r09.f12981a = r17;
        r147.f2385e = r17;
    L55:
        return new C0244p();
    L56:
        S.F r148 = (S.F) r14;
        O r149 = new O((C0047p) this.f370c, (Z) this.f371d, (Q) this.f372e, 0);
        z r010 = (z) this.f369b;
        r010.f393b = r149;
        return new C0044m(r010, 1);
    }
}
