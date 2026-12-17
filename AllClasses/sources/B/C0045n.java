package B;

import A.C0016j;
import A.x0;
import B0.C0062l;
import B0.InterfaceC0066p;
import B0.W;
import B0.X;
import C.C0102d;
import C.C0112n;
import C.U;
import D0.InterfaceC0119a;
import D0.d0;
import D1.Y;
import D1.b0;
import E0.ChoreographerFrameCallbackC0201m0;
import E0.D0;
import E0.I0;
import E0.J0;
import E0.L0;
import G.w0;
import K.InterfaceC0271l;
import L5.InterfaceC0302j0;
import S.C0459a0;
import S.C0494s0;
import S.C0495t;
import S.EnumC0483m0;
import S0.InterfaceC0512i;
import android.content.res.TypedArray;
import android.os.CancellationSignal;
import b0.C0719g;
import b0.InterfaceC0722j;
import c0.C0781f;
import com.mapbox.maps.ScreenCoordinate;
import d4.AbstractC0984a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import k0.C1243c;
import n0.InterfaceC1389d;
import o0.C1485b;
import o5.C1514n;
import p5.AbstractC1545k;
import u.AbstractC1756i;
import x.C1894n0;

/* renamed from: B.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045n extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f356b;

    public C0045n(U r12, C1894n0 r22) {
        this.f355a = 4;
        this.f356b = r12;
        super(1);
    }

    private final Object b(Object r8) {
        Throwable r82 = (Throwable) r8;
        CancellationException r12 = new CancellationException("Recomposer effect job completed");
        r12.initCause(r82);
        C0494s0 r02 = (C0494s0) this.f356b;
        Object r22 = r02.f6551b;
        monitor-enter(r22);
        InterfaceC0302j0 r32 = r02.f6552c;     // Catch: Throwable -> L7
        if (r32 == null) goto L9;
        O5.S r52 = r02.f6565r;     // Catch: Throwable -> L7
        EnumC0483m0 r6 = EnumC0483m0.f6465b;     // Catch: Throwable -> L7
        r52.getClass();     // Catch: Throwable -> L7
        r52.h(null, r6);     // Catch: Throwable -> L7
        O5.S r53 = C0494s0.f6548v;     // Catch: Throwable -> L7
        r32.cancel(r12);     // Catch: Throwable -> L7
        r02.f6562o = null;     // Catch: Throwable -> L7
        r32.invokeOnCompletion(new x0(25, r02, r82));     // Catch: Throwable -> L7
    L10:
        monitor-exit(r22);
        return C1514n.f14137a;
    L9:
        r02.f6553d = r12;     // Catch: Throwable -> L7
        O5.S r83 = r02.f6565r;     // Catch: Throwable -> L7
        EnumC0483m0 r03 = EnumC0483m0.f6464a;     // Catch: Throwable -> L7
        r83.getClass();     // Catch: Throwable -> L7
        r83.h(null, r03);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    private final Object c(Object r42) {
        c0.k r43 = (c0.k) r42;
        Object r02 = c0.m.f9689b;
        monitor-enter(r02);
        int r12 = c0.m.f9691d;     // Catch: Throwable -> L8
        c0.m.f9691d = r12 + 1;     // Catch: Throwable -> L8
        monitor-exit(r02);
        return new C0781f(r12, r43, (B5.c) this.f356b);
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v18, types: [B0.O, D0.a] */
    /* JADX WARN: Type inference failed for: r2v69, types: [java.lang.Object, java.util.List] */
    @Override // B5.c
    public final Object invoke(Object r17) {
        switch(this.f355a) {
            case 0: goto L225;
            case 1: goto L223;
            case 2: goto L214;
            case 3: goto L142;
            case 4: goto L136;
            case 5: goto L116;
            case 6: goto L108;
            case 7: goto L106;
            case 8: goto L102;
            case 9: goto L97;
            case 10: goto L77;
            case 11: goto L75;
            case 12: goto L73;
            case 13: goto L68;
            case 14: goto L60;
            case 15: goto L58;
            case 16: goto L54;
            case 17: goto L51;
            case 18: goto L49;
            case 19: goto L47;
            case 20: goto L39;
            case 21: goto L37;
            case 22: goto L35;
            case 23: goto L34;
            case 24: goto L31;
            case 25: goto L25;
            case 26: goto L23;
            case 27: goto L18;
            case 28: goto L17;
            default: goto L4;
        };
    L4:
        c0.v r22 = (c0.v) this.f356b;
        r22.getClass();
        U.d r32 = r22.f9726f;
        monitor-enter(r32);
        c0.u r23 = r22.f9727h;     // Catch: Throwable -> L13
        kotlin.jvm.internal.l.d(r23);     // Catch: Throwable -> L13
        Object r42 = r23.f9712b;     // Catch: Throwable -> L13
        kotlin.jvm.internal.l.d(r42);     // Catch: Throwable -> L13
        int r52 = r23.f9714d;     // Catch: Throwable -> L13
        r.w r6 = r23.f9713c;     // Catch: Throwable -> L13
        if (r6 != null) goto L9;
        r6 = new r.w();     // Catch: Throwable -> L13
        r23.f9713c = r6;     // Catch: Throwable -> L13
        r23.f9716f.i(r42, r6);     // Catch: Throwable -> L13
    L9:
        r23.c(r17, r52, r42, r6);     // Catch: Throwable -> L13
        monitor-exit(r32);
        return C1514n.f14137a;
    L13:
        th = move-exception;
        throw th;
    L18:
        ?? r24 = this.f356b;
        int r33 = r24.size();
        int r43 = 0;
    L19:
        if (r43 >= r33) goto L22;
        ((B5.c) r24.get(r43)).invoke(r17);
        r43 = r43 + 1;
        goto L19
    L22:
        return C1514n.f14137a;
    L23:
        ((D0.F) this.f356b).W((Y0.b) r17);
        return C1514n.f14137a;
    L25:
        InterfaceC0722j r25 = ((C0719g) this.f356b).f9454c;
        if (r25 == null) goto L28;
        boolean r02 = r25.b(r17);
    L30:
        return Boolean.valueOf(r02);
    L28:
        r02 = true;
        goto L30
    L31:
        ((C0495t) this.f356b).x(r17);
        return C1514n.f14137a;
    L35:
        Throwable r03 = (Throwable) r17;
        S.A.f6293b.removeFrameCallback((ChoreographerFrameCallbackC0201m0) this.f356b);
        return C1514n.f14137a;
    L37:
        R0.p r04 = (R0.p) r17;
        return ((R0.e) this.f356b).a(new R0.p(null, r04.f6256b, r04.f6257c, r04.f6258d, r04.f6259e)).f6260a;
    L39:
        O4.a r05 = (O4.a) r17;
        kotlin.jvm.internal.l.g(r05, "$this$GesturesSettings");
        TypedArray r26 = (TypedArray) this.f356b;
        r05.f4595a = r26.getBoolean(43, true);
        r05.f4596b = r26.getBoolean(39, true);
        r05.f4597c = r26.getBoolean(45, true);
        r05.f4598d = r26.getBoolean(47, true);
        r05.f4599e = r26.getBoolean(40, true);
        int r34 = AbstractC1756i.f(3)[r26.getInt(46, 2)];
        f5.f.x(r34, "<set-?>");
        r05.f4600f = r34;
        r05.g = r26.getBoolean(31, true);
        r05.f4601h = r26.getBoolean(32, true);
        r05.f4602i = r26.getBoolean(41, true);
        if (r26.hasValue(33) == true) goto L42;
    L44:
        ScreenCoordinate r62 = null;
    L45:
        r05.j = r62;
        r05.f4603k = r26.getBoolean(38, true);
        r05.f4604l = r26.getBoolean(42, true);
        r05.f4605m = r26.getBoolean(44, true);
        r05.f4606n = r26.getBoolean(36, true);
        r05.f4607o = r26.getBoolean(35, true);
        r05.f4608p = r26.getFloat(48, 1.0f);
        r05.f4609q = r26.getBoolean(37, true);
        return C1514n.f14137a;
    L42:
        if (r26.hasValue(34) == false) goto L44;
        r62 = new ScreenCoordinate(r26.getFloat(33, 0.0f), r26.getFloat(34, 0.0f));
        goto L45
    L47:
        ((List) r17).add((Float) ((B) this.f356b).invoke());
        return true;
    L49:
        K0.t.e((K0.j) r17, ((K0.g) this.f356b).f3338a);
        return C1514n.f14137a;
    L51:
        Y0.b r06 = (Y0.b) r17;
        return new C1243c(((C1243c) ((B5.a) this.f356b).invoke()).f12873a);
    L58:
        ((I.D) this.f356b).a((InterfaceC0512i) r17);
        return C1514n.f14137a;
    L60:
        float r07 = ((Number) r17).floatValue();
        w0 r27 = (w0) this.f356b;
        float r35 = r27.f2662a.f() + r07;
        C0459a0 r44 = r27.f2663b;
        float r53 = r44.f();
        C0459a0 r28 = r27.f2662a;
        if (r35 <= r53) goto L64;
        r07 = r44.f() - r28.f();
    L66:
        r28.g(r28.f() + r07);
        return Float.valueOf(r07);
    L64:
        if (r35 >= 0.0f) goto L66;
        r07 = -r28.f();
        goto L66
    L68:
        float[] r08 = ((l0.G) r17).f12992a;
        InterfaceC0066p r29 = (InterfaceC0066p) this.f356b;
        if (r29.E() == false) goto L72;
        W.g(r29).g(r29, r08);
    L72:
        return C1514n.f14137a;
    L73:
        ((K0.j) r17).k(K.A.f3159c, new K.z(G.L.f2356a, ((InterfaceC0271l) this.f356b).a(), 2, true));
        return C1514n.f14137a;
    L75:
        ((C0016j) this.f356b).invoke((l0.r) r17, null);
        return C1514n.f14137a;
    L77:
        S0.p r09 = (S0.p) r17;
        I.D r210 = r09.f6700b;
        if (r210 == null) goto L80;
        r09.a(r210);
        r09.f6700b = null;
    L80:
        L0 r211 = (L0) this.f356b;
        U.d r36 = r211.f1868d;
        int r45 = r36.f6956c;
        if (r45 <= 0) goto L88;
        Object[] r37 = r36.f6954a;
        int r54 = 0;
    L84:
        if (kotlin.jvm.internal.l.c((WeakReference) r37[r54], r09) == true) goto L89;
        r54 = r54 + 1;
        if (r54 < r45) goto L84;
    L89:
        U.d r010 = r211.f1868d;
        if (r54 < 0) goto L93;
        r010.o(r54);
    L93:
        if (r010.l() == false) goto L96;
        r211.f1866b.invoke();
    L96:
        return C1514n.f14137a;
    L88:
        r54 = -1;
        goto L89
    L97:
        InterfaceC1389d r011 = (InterfaceC1389d) r17;
        l0.r r212 = r011.w().o();
        C0016j r38 = ((J0) this.f356b).f1838d;
        if (r38 == null) goto L101;
        r38.invoke(r212, (C1485b) r011.w().f13046b);
    L101:
        return C1514n.f14137a;
    L102:
        boolean r012 = I0.f1828b.compareAndSet(false, true);
        C1514n r213 = C1514n.f14137a;
        if (r012 == false) goto L105;
        ((N5.c) this.f356b).g(r213);
    L105:
        return r213;
    L106:
        S.F r013 = (S.F) r17;
        return new C0044m((D0) this.f356b, 3);
    L108:
        Throwable r014 = (Throwable) r17;
        D1.Q r214 = (D1.Q) this.f356b;
        if (r014 == null) goto L112;
        r214.f1402h.w(new b0(r014));
    L112:
        if (r214.j.a() == false) goto L115;
        ((Y) r214.j.getValue()).close();
    L115:
        return C1514n.f14137a;
    L116:
        InterfaceC0119a r015 = (InterfaceC0119a) r17;
        if (r015.y() == false) goto L135;
        if (r015.p().f1084b == false) goto L122;
        r015.v();
    L122:
        Iterator r215 = r015.p().f1090i.entrySet().iterator();
    L123:
        boolean r39 = r215.hasNext();
        D0.G r46 = (D0.G) this.f356b;
        if (r39 == false) goto L126;
        Map.Entry r310 = (Map.Entry) r215.next();
        D0.G.a(r46, (C0062l) r310.getKey(), ((Number) r310.getValue()).intValue(), r015.l());
        goto L123
    L126:
        d0 r016 = r015.l().f1244s;
        kotlin.jvm.internal.l.d(r016);
    L128:
        if (r016.equals(r46.f1083a.l()) == true) goto L135;
        Iterator r216 = r46.b(r016).keySet().iterator();
    L131:
        if (r216.hasNext() == false) goto L133;
        C0062l r311 = (C0062l) r216.next();
        D0.G.a(r46, r311, r46.c(r016, r311), r016);
        goto L131
    L133:
        r016 = r016.f1244s;
        kotlin.jvm.internal.l.d(r016);
    L135:
        return C1514n.f14137a;
    L136:
        float r017 = ((Number) r17).floatValue();
        U r217 = (U) this.f356b;
        int r312 = r217.f790b.n();
        C0102d r218 = r217.f790b;
        if (r312 == 0) goto L139;
        float r018 = r017 / r218.n();
    L140:
        r218.f767r.g(r218.i(r218.j() + D5.b.M(r018)));
        return C1514n.f14137a;
    L139:
        r018 = 0.0f;
        goto L140
    L142:
        float r019 = ((Number) r17).floatValue();
        C.N r219 = (C.N) this.f356b;
        r219.getClass();
        C.G r55 = r219.f754c;
        long r63 = D5.b.N(((C0459a0) r55.f725e).f() * r219.n()) + (r219.j() * r219.n());
        float r313 = r219.f758h + r019;
        long r8 = D5.b.N(r313);
        r219.f758h = r313 - r8;
        if (Math.abs(r019) < 1.0E-4f) goto L213;
        long r82 = r8 + r63;
        long r314 = AbstractC0984a.x(r82, r219.g, r219.f757f);
        if (r82 == r314) goto L148;
        boolean r83 = true;
    L149:
        long r315 = r314 - r63;
        float r64 = r315;
        r219.f759i = r64;
        if (Math.abs(r315) != 0) goto L152;
    L160:
        C.E r65 = (C.E) r219.f764o.getValue();
        int r7 = (int) r315;
        int r12 = -r7;
        int r13 = r65.f706b + r65.f707c;
        if (r65.f716n == true) goto L202;
        ?? r14 = r65.f705a;
        if (r14.isEmpty() == true) goto L202;
        if (r65.f711h == null) goto L202;
        int r15 = r65.f713k - r12;
        if (r15 < 0) goto L202;
        if (r15 >= r13) goto L202;
        if (r13 == 0) goto L171;
        float r152 = r12 / r13;
    L172:
        float r10 = r65.j - r152;
        if (r65.f712i == null) goto L202;
        if (r10 >= 0.5f) goto L202;
        if (r10 <= (-0.5f)) goto L202;
        C0112n r102 = (C0112n) AbstractC1545k.u0(r14);
        C0112n r11 = (C0112n) AbstractC1545k.A0(r14);
        int r9 = r65.g;
        int r16 = r65.f710f;
        if (r12 >= 0) goto L185;
        if (Math.min((r102.f843l + r13) - r16, (r11.f843l + r13) - r9) <= (-r12)) goto L202;
    L186:
        r65.j -= r152;
        r65.f713k -= r12;
        int r18 = r14.size();
        int r56 = 0;
    L187:
        if (r56 >= r18) goto L189;
        ((C0112n) r14.get(r56)).a(r12);
        r56 = r56 + 1;
        goto L187
    L189:
        List r19 = r65.f717o;
        int r57 = r19.size();
        int r72 = 0;
    L190:
        if (r72 >= r57) goto L192;
        ((C0112n) r19.get(r72)).a(r12);
        r72 = r72 + 1;
        goto L190
    L192:
        List r110 = r65.f718p;
        int r58 = r110.size();
        int r103 = 0;
    L193:
        if (r103 >= r58) goto L196;
        ((C0112n) r110.get(r103)).a(r12);
        r103 = r103 + 1;
        goto L193
    L196:
        if (r65.f714l == true) goto L199;
        if (r12 <= 0) goto L199;
        boolean r111 = true;
        r65.f714l = true;
    L200:
        r219.h(r65, r111);
        r219.f746B.setValue(C1514n.f14137a);
    L208:
        if (r83 == false) goto L210;
        Number r020 = Long.valueOf(r315);
    L211:
        r019 = r020.floatValue();
        goto L213
    L210:
        r020 = Float.valueOf(r019);
    L199:
        r111 = true;
        goto L200
    L185:
        if (Math.min(r16 - r102.f843l, r9 - r11.f843l) <= r12) goto L202;
    L171:
        r152 = 0.0f;
    L202:
        if (((C.N) r55.f723c).n() != 0) goto L204;
        float r112 = 0.0f;
    L205:
        C0459a0 r113 = (C0459a0) r55.f725e;
        r113.g(r113.f() + r112);
        D0.F r114 = (D0.F) r219.f773x.getValue();
        if (r114 == null) goto L208;
        r114.k();
        goto L208
    L204:
        r112 = r7 / r1.n();
        goto L205
    L152:
        if (r64 <= 0.0f) goto L154;
        boolean r73 = true;
    L155:
        r219.f750F.setValue(Boolean.valueOf(r73));
        if (r64 >= 0.0f) goto L158;
        boolean r66 = true;
    L159:
        r219.f751G.setValue(Boolean.valueOf(r66));
        goto L160
    L158:
        r66 = false;
        goto L159
    L154:
        r73 = false;
        goto L155
    L148:
        r83 = false;
    L213:
        return Float.valueOf(r019);
    L214:
        Map.Entry r021 = (Map.Entry) r17;
        Object r115 = r021.getKey();
        X r022 = (X) r021.getValue();
        B0.B r316 = (B0.B) this.f356b;
        int r116 = r316.f408r.k(r115);
        if (r116 >= 0) goto L217;
    L220:
        r022.a();
        boolean r023 = true;
    L222:
        return Boolean.valueOf(r023);
    L217:
        if (r116 >= r316.f400e) goto L220;
        r023 = false;
        goto L222
    L223:
        S.F r024 = (S.F) r17;
        return new C0044m((w) this.f356b, 2);
    L225:
        S.F r025 = (S.F) r17;
        return new C0044m((C0046o) this.f356b, 0);
    L17:
        return c(r17);
    L34:
        return b(r17);
    L54:
        if (((Throwable) r17) == null) goto L57;
        ((CancellationSignal) this.f356b).cancel();
    L57:
        return C1514n.f14137a;
    }

    public /* synthetic */ C0045n(Object r12, int r22) {
        this.f355a = r22;
        this.f356b = r12;
        super(1);
    }
}
