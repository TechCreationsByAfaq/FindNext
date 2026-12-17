package K;

import B3.C0098x;
import G.f0;
import G.y0;
import S.C0467e0;
import k0.C1243c;
import t0.C1708b;
import t0.InterfaceC1707a;

/* loaded from: classes.dex */
public final class M implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f3198b;

    public /* synthetic */ M(O r12, int r22) {
        this.f3197a = r22;
        this.f3198b = r12;
    }

    @Override // G.f0
    public final void a() {
        switch(this.f3197a) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        O r02 = this.f3198b;
        r02.f3213o.setValue(null);
        r02.f3214p.setValue(null);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // G.f0
    public final void b(long r14) {
        switch(this.f3197a) {
            case 0: goto L29;
            default: goto L4;
        };
    L4:
        O r42 = this.f3198b;
        if (r42.h() == false) goto L36;
        C0467e0 r52 = r42.f3213o;
        if (((G.L) r52.getValue()) != null) goto L37;
        r52.setValue(G.L.f2358c);
        r42.f3215q = -1;
        r42.k();
        G.W r53 = r42.f3204d;
        if (r53 == null) goto L19;
        y0 r54 = r53.d();
        if (r54 == null) goto L19;
        if (r54.c(r14) != true) goto L19;
        if (r42.j().f6625a.f3739a.length() == 0) goto L38;
        r42.f(false);
        r42.f3211m = Integer.valueOf((int) (O.a(r42, S0.B.a(r42.j(), null, M0.I.f3712b, 5), r14, true, false, C0275p.f3289e, true) >> 32));
    L27:
        r42.n(G.M.f2360a);
        r42.f3210l = r14;
        C1243c r22 = new C1243c(r14);
        r42.f3214p.setValue(r22);
        r42.f3212n = 0;
        return;
    L38:
        return;
    L19:
        G.W r55 = r42.f3204d;
        if (r55 == null) goto L27;
        y0 r56 = r55.d();
        if (r56 == null) goto L27;
        int r32 = r56.b(r14, true);
        int r33 = r42.f3202b.a(r32);
        S0.B r34 = O.c(r42.j().f6625a, I2.b.p(r33, r33));
        r42.f(false);
        InterfaceC1707a r23 = r42.f3207h;
        if (r23 == null) goto L26;
        ((C1708b) r23).a();
    L26:
        r42.f3203c.invoke(r34);
        goto L27
    L37:
        return;
    L36:
        return;
    L29:
        O r142 = this.f3198b;
        long r35 = r142.i(true);
        float r15 = A.f3157a;
        long r36 = I2.b.j(C1243c.d(r35), C1243c.e(r35) - 1.0f);
        G.W r152 = r142.f3204d;
        if (r152 == null) goto L39;
        y0 r153 = r152.d();
        if (r153 == null) goto L40;
        long r37 = r153.e(r36);
        r142.f3210l = r37;
        C1243c r154 = new C1243c(r37);
        r142.f3214p.setValue(r154);
        r142.f3212n = 0;
        G.L r155 = G.L.f2356a;
        r142.f3213o.setValue(r155);
        r142.p(false);
        return;
    L40:
        return;
    }

    @Override // G.f0
    public final void c() {
        int r02 = this.f3197a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // G.f0
    public final void d(long r11) {
        switch(this.f3197a) {
            case 0: goto L33;
            default: goto L4;
        };
    L4:
        O r12 = this.f3198b;
        if (r12.h() == true) goto L7;
        return;
    L7:
        if (r12.j().f6625a.f3739a.length() == 0) goto L51;
        r12.f3212n = C1243c.i(r12.f3212n, r11);
        G.W r112 = r12.f3204d;
        if (r112 == null) goto L31;
        y0 r113 = r112.d();
        if (r113 == null) goto L31;
        C1243c r42 = new C1243c(C1243c.i(r12.f3210l, r12.f3212n));
        r12.f3214p.setValue(r42);
        Integer r22 = r12.f3211m;
        C0098x r8 = C0275p.f3289e;
        if (r22 != null) goto L21;
        C1243c r23 = r12.g();
        kotlin.jvm.internal.l.d(r23);
        if (r113.c(r23.f12873a) == true) goto L21;
        int r24 = r12.f3202b.a(r113.b(r12.f3210l, true));
        S0.v r32 = r12.f3202b;
        C1243c r43 = r12.g();
        kotlin.jvm.internal.l.d(r43);
        if (r24 != r32.a(r113.b(r43.f12873a, true))) goto L20;
        r8 = C0275p.f3288d;
    L20:
        S0.B r33 = r12.j();
        C1243c r114 = r12.g();
        kotlin.jvm.internal.l.d(r114);
        O.a(r12, r33, r114.f12873a, false, false, r8, true);
    L30:
        int r115 = M0.I.f3713c;
    L21:
        Integer r02 = r12.f3211m;
        if (r02 == null) goto L24;
        int r03 = r02.intValue();
    L25:
        C1243c r25 = r12.g();
        kotlin.jvm.internal.l.d(r25);
        int r116 = r113.b(r25.f12873a, false);
        if (r12.f3211m != null) goto L29;
        if (r03 != r116) goto L29;
        return;
    L29:
        S0.B r34 = r12.j();
        C1243c r117 = r12.g();
        kotlin.jvm.internal.l.d(r117);
        O.a(r12, r34, r117.f12873a, false, false, r8, true);
        goto L30
    L24:
        r03 = r113.b(r12.f3210l, false);
    L31:
        r12.p(false);
        return;
    L51:
        return;
    L33:
        O r13 = this.f3198b;
        r13.f3212n = C1243c.i(r13.f3212n, r11);
        G.W r118 = r13.f3204d;
        if (r118 == null) goto L53;
        y0 r119 = r118.d();
        if (r119 == null) goto L54;
        C1243c r122 = new C1243c(C1243c.i(r13.f3210l, r13.f3212n));
        r13.f3214p.setValue(r122);
        S0.v r123 = r13.f3202b;
        C1243c r26 = r13.g();
        kotlin.jvm.internal.l.d(r26);
        int r1110 = r123.a(r119.b(r26.f12873a, true));
        long r1111 = I2.b.p(r1110, r1110);
        if (M0.I.a(r1111, r13.j().f6626b) == true) goto L55;
        G.W r04 = r13.f3204d;
        if (r04 != null) goto L43;
    L45:
        InterfaceC1707a r05 = r13.f3207h;
        if (r05 == null) goto L48;
        ((C1708b) r05).a();
    L48:
        r13.f3203c.invoke(O.c(r13.j().f6625a, r1111));
        return;
    L43:
        if (((Boolean) r04.f2395q.getValue()).booleanValue() == true) goto L45;
    L55:
        return;
    L54:
        return;
    }

    public void h() {
        O r02 = this.f3198b;
        r02.f3213o.setValue(null);
        r02.f3214p.setValue(null);
        boolean r22 = true;
        r02.p(true);
        r02.f3211m = null;
        boolean r12 = M0.I.b(r02.j().f6626b);
        if (r12 == false) goto L5;
        G.M r32 = G.M.f2362c;
    L6:
        r02.n(r32);
        G.W r33 = r02.f3204d;
        if (r33 == null) goto L15;
        if (r12 == false) goto L11;
    L13:
        boolean r52 = false;
    L14:
        r33.f2391m.setValue(Boolean.valueOf(r52));
        goto L15
    L11:
        if (K2.h.F(r02, true) == false) goto L13;
        r52 = true;
    L15:
        G.W r34 = r02.f3204d;
        if (r34 == null) goto L24;
        if (r12 == false) goto L20;
    L22:
        boolean r53 = false;
    L23:
        r34.f2392n.setValue(Boolean.valueOf(r53));
        goto L24
    L20:
        if (K2.h.F(r02, false) == false) goto L22;
        r53 = true;
    L24:
        G.W r35 = r02.f3204d;
        if (r35 == null) goto L34;
        if (r12 == true) goto L29;
    L31:
        r22 = false;
    L32:
        r35.f2393o.setValue(Boolean.valueOf(r22));
        return;
    L29:
        if (K2.h.F(r02, true) == false) goto L31;
    L34:
        return;
    L5:
        r32 = G.M.f2361b;
        goto L6
    }

    @Override // G.f0
    public final void onCancel() {
        switch(this.f3197a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        h();
        return;
    }

    @Override // G.f0
    public final void onStop() {
        switch(this.f3197a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        h();
        return;
    L6:
        O r02 = this.f3198b;
        r02.f3213o.setValue(null);
        r02.f3214p.setValue(null);
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void i() {
    }
}
