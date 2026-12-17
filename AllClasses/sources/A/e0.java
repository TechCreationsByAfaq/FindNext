package A;

import B.C0044m;
import D0.AbstractC0124f;
import E0.F0;
import G.C0248u;
import L5.InterfaceC0302j0;
import M0.C0327f;
import S.C0467e0;
import a.AbstractC0552a;
import android.graphics.Canvas;
import android.view.DragEvent;
import androidx.lifecycle.InterfaceC0703t;
import b0.C0718f;
import b0.C0719g;
import c.C0741G;
import d.C0962d;
import h0.C1138e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import k0.C1244d;
import l0.AbstractC1276d;
import l0.AbstractC1288p;
import l0.C1292u;
import n0.AbstractC1390e;
import n0.C1392g;
import n0.InterfaceC1389d;
import o5.C1514n;
import u.AbstractC1751d;
import u.C1750c;
import u.C1758k;
import u.C1760m;
import x.C1887k;
import x.C1898p0;
import x.C1903s0;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f119b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f120c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f121d;

    public e0(B0.O r22, B0.H r32, i0 r42) {
        this.f118a = 2;
        this.f119b = r22;
        this.f120c = r32;
        this.f121d = r42;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r0v97, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v75, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r19) {
        switch(this.f118a) {
            case 0: goto L148;
            case 1: goto L142;
            case 2: goto L140;
            case 3: goto L135;
            case 4: goto L61;
            case 5: goto L56;
            case 6: goto L54;
            case 7: goto L48;
            case 8: goto L37;
            case 9: goto L35;
            case 10: goto L28;
            case 11: goto L18;
            case 12: goto L13;
            default: goto L4;
        };
    L4:
        float r02 = ((Number) r19).floatValue();
        C1887k r22 = (C1887k) this.f121d;
        if (r22.f16572u == false) goto L7;
        float r32 = 1.0f;
    L8:
        C1903s0 r23 = r22.f16571t;
        long r42 = r23.d(r23.g(r32 * r02));
        C1903s0 r6 = ((C1898p0) this.f120c).f16630a;
        float r24 = r23.f(r23.d(C1903s0.a(r6, r6.f16648h, r42, 1))) * r32;
        if (Math.abs(r24) >= Math.abs(r02)) goto L12;
        String r03 = "Scroll animation cancelled because scroll was not consumed (" + r24 + " < " + r02 + ')';
        InterfaceC0302j0 r25 = (InterfaceC0302j0) this.f119b;
        CancellationException r33 = new CancellationException(r03);
        r33.initCause(null);
        r25.cancel(r33);
    L12:
        return C1514n.f14137a;
    L7:
        r32 = -1.0f;
        goto L8
    L13:
        C1758k r04 = (C1758k) r19;
        C1750c r26 = (C1750c) this.f121d;
        AbstractC1751d.p(r04, r26.f15698c);
        C0467e0 r34 = r04.f15781e;
        Object r43 = C1750c.a(r26, r34.getValue());
        if (kotlin.jvm.internal.l.c(r43, r34.getValue()) == true) goto L17;
        r26.f15698c.f15790b.setValue(r43);
        ((C1760m) this.f119b).f15790b.setValue(r43);
        r04.f15784i.setValue(Boolean.FALSE);
        r04.f15780d.invoke();
        ((kotlin.jvm.internal.t) this.f120c).f12977a = true;
    L17:
        return C1514n.f14137a;
    L18:
        j0.r r05 = (j0.r) r19;
        if (kotlin.jvm.internal.l.c(r05, (j0.r) this.f121d) == false) goto L22;
        boolean r06 = false;
    L25:
        return Boolean.valueOf(r06);
    L22:
        if (kotlin.jvm.internal.l.c(r05, ((androidx.compose.ui.focus.b) this.f119b).f9067f) == true) goto L27;
        r06 = ((Boolean) ((kotlin.jvm.internal.m) this.f120c).invoke(r05)).booleanValue();
        goto L25
    L27:
        throw new IllegalStateException("Focus search landed at the root.");
    L28:
        D0.t0 r07 = (D0.t0) r19;
        C1138e r27 = (C1138e) r07;
        if (((F0) ((E0.B) AbstractC0124f.w((C1138e) this.f119b)).getDragAndDropManager()).f1813b.contains(r27) == false) goto L34;
        DragEvent r35 = (DragEvent) ((x2.i) this.f120c).f16851b;
        if (D5.b.f(r27, I2.b.j(r35.getX(), r35.getY())) == false) goto L34;
        ((kotlin.jvm.internal.x) this.f121d).f12981a = r07;
        return D0.s0.f1315c;
    L34:
        return D0.s0.f1313a;
    L35:
        S.F r08 = (S.F) r19;
        C0741G r09 = (C0741G) this.f121d;
        InterfaceC0703t r28 = (InterfaceC0703t) this.f119b;
        C0962d r36 = (C0962d) this.f120c;
        r09.a(r28, r36);
        return new C0044m(r36, 9);
    L37:
        l0.r r010 = ((InterfaceC1389d) r19).w().o();
        b1.o r29 = (b1.o) this.f121d;
        if (r29.getView().getVisibility() == 8) goto L47;
        r29.f9510z = true;
        E0.B r37 = ((D0.F) this.f119b).f1070n;
        if ((r37 instanceof E0.B) == true) goto L43;
        r37 = null;
    L43:
        if (r37 == null) goto L45;
        Canvas r011 = AbstractC1276d.a(r010);
        r37.getAndroidViewsHandler$ui_release().getClass();
        ((b1.o) this.f120c).draw(r011);
    L45:
        r29.f9510z = false;
    L47:
        return C1514n.f14137a;
    L48:
        S.F r012 = (S.F) r19;
        C0719g r013 = (C0719g) this.f121d;
        LinkedHashMap r210 = r013.f9453b;
        Object r38 = this.f119b;
        if (r210.containsKey(r38) == true) goto L53;
        r013.f9452a.remove(r38);
        LinkedHashMap r211 = r013.f9453b;
        C0718f r44 = (C0718f) this.f120c;
        r211.put(r38, r44);
        return new O1.c(r44, r013, r38, 1);
    L53:
        throw new IllegalArgumentException(("Key " + r38 + " was used multiple times ").toString());
    L54:
        S.F r014 = (S.F) r19;
        final kotlin.jvm.internal.x r015 = new kotlin.jvm.internal.x();
        final O1.d r39 = (O1.d) this.f119b;
        final B5.c r45 = (B5.c) this.f120c;
        androidx.lifecycle.r r212 = new O1.a(r39, r015, r45);
        InterfaceC0703t r310 = (InterfaceC0703t) this.f121d;
        r310.h().a(r212);
        return new O1.c(r310, r212, r015, 0);
    L56:
        S0.I r213 = (S0.I) ((kotlin.jvm.internal.x) this.f120c).f12981a;
        S0.B r016 = ((I.v) this.f121d).q((List) r19);
        if (r213 == null) goto L59;
        r213.a(null, r016);
    L59:
        ((C0248u) this.f119b).invoke(r016);
        return C1514n.f14137a;
    L61:
        InterfaceC1389d r017 = (InterfaceC1389d) r19;
        G.W r214 = (G.W) this.f121d;
        G.y0 r311 = r214.d();
        if (r311 == null) goto L134;
        l0.r r11 = r017.w().o();
        long r46 = ((M0.I) r214.f2402x.getValue()).f3714a;
        long r62 = ((M0.I) r214.f2403y.getValue()).f3714a;
        long r8 = r214.f2401w;
        boolean r018 = M0.I.b(r46);
        S0.v r10 = (S0.v) this.f120c;
        M0.G r312 = r311.f2685a;
        O5.K r215 = r214.f2400v;
        M0.F r12 = r312.f3702a;
        if (r018 == true) goto L69;
        r215.h(r8);
        int r019 = r10.b(M0.I.e(r46));
        int r47 = r10.b(M0.I.d(r46));
        if (r019 == r47) goto L84;
        r11.d(r312.j(r019, r47), r215);
    L84:
        float r216 = (int) (r312.f3704c >> 32);
        M0.n r313 = r312.f3703b;
        if (r216 >= r313.f3764d) goto L88;
    L93:
        boolean r217 = true;
    L94:
        if (r217 == true) goto L96;
    L98:
        boolean r218 = false;
    L99:
        if (r218 == false) goto L101;
        C1244d r020 = K2.h.c(0, AbstractC0552a.r((int) (r4 >> 32), (int) (r4 & 4294967295L)));
        r11.p();
        r11.j(r020);
    L101:
        M0.B r021 = r12.f3695b.f3716a;
        X0.j r48 = r021.f3683m;
        X0.n r52 = r021.f3673a;
        if (r48 != null) goto L104;
        r48 = X0.j.f7273b;
    L104:
        X0.j r122 = r48;
        l0.Q r49 = r021.f3684n;
        if (r49 != null) goto L107;
        r49 = l0.Q.f13018d;
    L107:
        l0.Q r13 = r49;
        AbstractC1390e r022 = r021.f3686p;
        if (r022 != null) goto L154;
        r022 = C1392g.f13602a;
    L154:
        AbstractC1288p r63 = r52.d();     // Catch: Throwable -> L116
        X0.l r410 = X0.l.f7278a;
        if (r63 == null) goto L120;
        if (r52 == r410) goto L118;
        float r411 = r52.a();     // Catch: Throwable -> L116
    L119:
        M0.n.g(r313, r11, r63, r411, r13, r122, r022);     // Catch: Throwable -> L116
    L128:
        if (r218 == false) goto L134;
        r11.m();
        goto L134
    L118:
        r411 = 1.0f;
        goto L119
    L120:
        if (r52 == r410) goto L123;
        long r412 = r52.b();     // Catch: Throwable -> L116
    L122:
        long r14 = r412;
        r11.p();     // Catch: Throwable -> L116
        ArrayList r314 = r313.f3767h;     // Catch: Throwable -> L116
        int r102 = r314.size();     // Catch: Throwable -> L116
        int r9 = 0;
    L125:
        if (r9 >= r102) goto L127;
        M0.p r82 = (M0.p) r314.get(r9);     // Catch: Throwable -> L116
        r82.f3770a.f(r11, r14, r13, r122, r022);     // Catch: Throwable -> L116
        r11.i(0.0f, r82.f3770a.b());     // Catch: Throwable -> L116
        r9 = r9 + 1;     // Catch: Throwable -> L116
        r314 = r314;
        r102 = r102;
        goto L125
    L127:
        r11.m();     // Catch: Throwable -> L116
        goto L128
    L123:
        r412 = C1292u.f13066b;     // Catch: Throwable -> L116
    L116:
        th = move-exception;
        if (r218 == false) goto L132;
        r11.m();
    L132:
        throw th;
    L96:
        if (T3.A.u(r12.f3699f, 3) == true) goto L98;
        r218 = true;
        goto L99
    L88:
        if (r313.f3763c == true) goto L93;
        if (((int) (r4 & 4294967295L)) < r313.f3765e) goto L93;
        r217 = false;
        goto L94
    L69:
        if (M0.I.b(r62) == true) goto L79;
        long r413 = r12.f3695b.b();
        C1292u r023 = new C1292u(r413);
        if (r413 != 16) goto L73;
        r023 = null;
    L73:
        if (r023 == null) goto L75;
        long r414 = r023.f13072a;
    L76:
        r215.h(C1292u.b(C1292u.d(r414) * 0.2f, r414));
        int r024 = r10.b(M0.I.e(r62));
        int r415 = r10.b(M0.I.d(r62));
        if (r024 == r415) goto L84;
        r11.d(r312.j(r024, r415), r215);
        goto L84
    L75:
        r414 = C1292u.f13066b;
        goto L76
    L79:
        long r416 = ((S0.B) this.f119b).f6626b;
        if (M0.I.b(r416) == true) goto L84;
        r215.h(r8);
        int r025 = r10.b(M0.I.e(r416));
        int r417 = r10.b(M0.I.d(r416));
        if (r025 == r417) goto L84;
        r11.d(r312.j(r025, r417), r215);
    L134:
        return C1514n.f14137a;
    L135:
        S0.B r026 = (S0.B) r19;
        ((S.X) this.f119b).setValue(r026);
        S.X r219 = (S.X) this.f120c;
        boolean r315 = kotlin.jvm.internal.l.c((String) r219.getValue(), r026.f6625a.f3739a);
        C0327f r027 = r026.f6625a;
        r219.setValue(r027.f3739a);
        if (r315 == true) goto L139;
        ((B5.c) this.f121d).invoke(r027.f3739a);
    L139:
        return C1514n.f14137a;
    L140:
        i0 r220 = (i0) this.f121d;
        h0 r316 = r220.f142s;
        B0.H r418 = (B0.H) this.f120c;
        B0.N.d((B0.N) r19, (B0.O) this.f119b, r418.G(r316.a(r418.getLayoutDirection())), r418.G(r220.f142s.f137b));
        return C1514n.f14137a;
    L142:
        B0.N r028 = (B0.N) r19;
        g0 r221 = (g0) this.f121d;
        boolean r317 = r221.f130w;
        B0.H r419 = (B0.H) this.f120c;
        B0.O r53 = (B0.O) this.f119b;
        if (r317 == false) goto L145;
        B0.N.f(r028, r53, r419.G(r221.f126s), r419.G(r221.f127t));
    L147:
        return C1514n.f14137a;
    L145:
        B0.N.d(r028, r53, r419.G(r221.f126s), r419.G(r221.f127t));
        goto L147
    L148:
        B0.N r029 = (B0.N) r19;
        f0 r222 = (f0) this.f121d;
        boolean r318 = r222.f124u;
        B0.H r420 = (B0.H) this.f120c;
        B0.O r54 = (B0.O) this.f119b;
        if (r318 == false) goto L151;
        B0.N.f(r029, r54, r420.G(r222.f122s), r420.G(r222.f123t));
    L153:
        return C1514n.f14137a;
    L151:
        B0.N.d(r029, r54, r420.G(r222.f122s), r420.G(r222.f123t));
        goto L153
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e0(j0.r r22, androidx.compose.ui.focus.b r32, B5.c r42) {
        this.f118a = 11;
        this.f121d = r22;
        this.f119b = r32;
        this.f120c = (kotlin.jvm.internal.m) r42;
        super(1);
    }

    public /* synthetic */ e0(Object r12, Object r22, Object r32, int r42) {
        this.f118a = r42;
        this.f121d = r12;
        this.f119b = r22;
        this.f120c = r32;
        super(1);
    }
}
