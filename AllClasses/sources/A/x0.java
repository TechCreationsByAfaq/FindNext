package A;

import B.C0045n;
import B3.C0092q;
import B3.C0098x;
import C.C0112n;
import E0.C0188g0;
import E0.C0190h;
import E0.C0199l0;
import E0.C0200m;
import E0.C0203n0;
import E0.C0213t;
import E0.ChoreographerFrameCallbackC0201m0;
import E0.ComponentCallbacks2C0176c0;
import E0.ComponentCallbacks2C0179d0;
import E0.D1;
import E0.E1;
import E0.InterfaceC0183e1;
import E0.InterfaceC0222x0;
import E0.L0;
import G.C0240l;
import L5.C0309n;
import P.AbstractC0426p0;
import P.AbstractC0428q0;
import P.o1;
import S.C0467e0;
import S.C0468f;
import S.C0470g;
import S.C0494s0;
import S.C0495t;
import S.EnumC0483m0;
import S.Q0;
import S0.C0504a;
import S0.C0509f;
import S0.C0510g;
import S0.C0511h;
import S0.C0514k;
import S0.InterfaceC0512i;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import d4.AbstractC0984a;
import e0.InterfaceC1006q;
import i0.C1180c;
import i0.C1181d;
import j0.InterfaceC1218g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import k0.C1246f;
import l0.C1278f;
import l0.C1292u;
import n0.C1387b;
import n0.C1392g;
import n0.C1393h;
import n0.InterfaceC1389d;
import o5.C1514n;
import r.C1585C;
import w.C1839g;
import x0.C1927p;

/* loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f220c;

    public /* synthetic */ x0(int r12, Object r22, Object r32) {
        this.f218a = r12;
        this.f219b = r22;
        this.f220c = r32;
        super(1);
    }

    private final Object b(Object r32) {
        Throwable r33 = (Throwable) r32;
        C0199l0 r34 = (C0199l0) this.f219b;
        ChoreographerFrameCallbackC0201m0 r02 = (ChoreographerFrameCallbackC0201m0) this.f220c;
        Object r12 = r34.f2062c;
        monitor-enter(r12);
        r34.f2064e.remove(r02);     // Catch: Throwable -> L8
        monitor-exit(r12);
        return C1514n.f14137a;
    L8:
        th = move-exception;
        throw th;
    }

    private final Object c(Object r52) {
        R0.q r53 = (R0.q) r52;
        I.v r02 = (I.v) this.f219b;
        D3.f r12 = (D3.f) r02.f2902b;
        R0.p r22 = (R0.p) this.f220c;
        monitor-enter(r12);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r53.f6261b == false) goto L9;
        ((I1.q) r02.f2903c).b(r22, r53);     // Catch: Throwable -> L7
    L10:
        monitor-exit(r12);
        return C1514n.f14137a;
    L9:
        ((I1.q) r02.f2903c).c(r22);     // Catch: Throwable -> L7
        goto L10
    }

    private final Object d(Object r42) {
        Throwable r43 = (Throwable) r42;
        C0470g r44 = (C0470g) this.f219b;
        Object r02 = r44.f6430b;
        C0468f r12 = (C0468f) this.f220c;
        monitor-enter(r02);
        r44.f6432d.remove(r12);     // Catch: Throwable -> L8
        if (r44.f6432d.isEmpty() == false) goto L10;
        r44.f6434f.set(0);     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);
        return C1514n.f14137a;
    L8:
        th = move-exception;
        throw th;
    }

    private final Object e(Object r32) {
        Throwable r33 = (Throwable) r32;
        S.N r34 = (S.N) this.f219b;
        Object r02 = r34.f6372c;
        C0309n r12 = (C0309n) this.f220c;
        monitor-enter(r02);
        ((ArrayList) r34.f6373d).remove(r12);     // Catch: Throwable -> L8
        monitor-exit(r02);
        return C1514n.f14137a;
    L8:
        th = move-exception;
        throw th;
    }

    private final Object f(Object r6) {
        Throwable r62 = (Throwable) r6;
        C0494s0 r02 = (C0494s0) this.f219b;
        Object r12 = r02.f6551b;
        Throwable r22 = (Throwable) this.f220c;
        monitor-enter(r12);
        if (r22 == null) goto L15;
        if (r62 != null) goto L22;
    L16:
        r02.f6553d = r22;     // Catch: Throwable -> L13
        O5.S r63 = r02.f6565r;     // Catch: Throwable -> L13
        EnumC0483m0 r03 = EnumC0483m0.f6464a;     // Catch: Throwable -> L13
        r63.getClass();     // Catch: Throwable -> L13
        r63.h(null, r03);     // Catch: Throwable -> L13
        monitor-exit(r12);
        return C1514n.f14137a;
    L13:
        th = move-exception;
        throw th;
    L22:
        if ((r62 instanceof CancellationException) == false) goto L11;
        r62 = null;
    L11:
        if (r62 == null) goto L16;
        D5.b.i(r22, r62);     // Catch: Throwable -> L13
        goto L16
    L15:
        r22 = null;
        goto L16
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        float r23 = 0.0f;
        int r32 = 19;
        int r42 = 4;
        int r52 = 3;
        R0.q r6 = null;
        int r7 = 2;
        int r8 = 0;
        boolean r82 = false;
        Object[] r83 = null;
        r83 = null;
        r83 = null;
        r83 = null;
        boolean r84 = false;
        r84 = false;
        r84 = false;
        r84 = false;
        r84 = false;
        r84 = false;
        boolean r85 = false;
        r85 = false;
        r85 = false;
        int r86 = 0;
        int r9 = 1;
        switch(this.f218a) {
            case 0: goto L281;
            case 1: goto L279;
            case 2: goto L238;
            case 3: goto L227;
            case 4: goto L225;
            case 5: goto L223;
            case 6: goto L221;
            case 7: goto L200;
            case 8: goto L199;
            case 9: goto L196;
            case 10: goto L186;
            case 11: goto L177;
            case 12: goto L142;
            case 13: goto L140;
            case 14: goto L135;
            case 15: goto L120;
            case 16: goto L98;
            case 17: goto L79;
            case 18: goto L74;
            case 19: goto L72;
            case 20: goto L70;
            case 21: goto L55;
            case 22: goto L54;
            case 23: goto L52;
            case 24: goto L50;
            case 25: goto L48;
            case 26: goto L42;
            case 27: goto L8;
            case 28: goto L6;
            default: goto L4;
        };
    L4:
        S.F r02 = (S.F) r22;
        c1.s r03 = (c1.s) this.f219b;
        r03.setPositionProvider((c1.v) this.f220c);
        r03.l();
        return new c1.f();
    L6:
        ((D0.F) this.f219b).Z(((InterfaceC1006q) r22).e((InterfaceC1006q) this.f220c));
        return C1514n.f14137a;
    L8:
        InterfaceC0512i r04 = (InterfaceC0512i) r22;
        if (((InterfaceC0512i) this.f219b) != r04) goto L11;
        String r24 = " > ";
    L12:
        StringBuilder r33 = new StringBuilder();
        r33.append(r24);
        ((I.v) this.f220c).getClass();
        if ((r04 instanceof C0504a) == false) goto L16;
        StringBuilder r25 = new StringBuilder("CommitTextCommand(text.length=");
        C0504a r05 = (C0504a) r04;
        r25.append(r05.f6657a.f3739a.length());
        r25.append(", newCursorPosition=");
        String r06 = S0.r.t(r25, r05.f6658b, ')');
    L40:
        r33.append(r06);
        return r33.toString();
    L16:
        if ((r04 instanceof S0.z) == false) goto L19;
        StringBuilder r26 = new StringBuilder("SetComposingTextCommand(text.length=");
        S0.z r07 = (S0.z) r04;
        r26.append(r07.f6711a.f3739a.length());
        r26.append(", newCursorPosition=");
        r06 = S0.r.t(r26, r07.f6712b, ')');
        goto L40
    L19:
        if ((r04 instanceof S0.y) == false) goto L22;
        r06 = r04.toString();
        goto L40
    L22:
        if ((r04 instanceof C0510g) == false) goto L25;
        r06 = r04.toString();
        goto L40
    L25:
        if ((r04 instanceof C0511h) == false) goto L28;
        r06 = r04.toString();
        goto L40
    L28:
        if ((r04 instanceof S0.A) == false) goto L31;
        r06 = r04.toString();
        goto L40
    L31:
        if ((r04 instanceof C0514k) == false) goto L34;
        ((C0514k) r04).getClass();
        r06 = "FinishComposingTextCommand()";
        goto L40
    L34:
        if ((r04 instanceof C0509f) == false) goto L36;
        ((C0509f) r04).getClass();
        r06 = "DeleteAllCommand()";
        goto L40
    L36:
        String r08 = kotlin.jvm.internal.y.a(r04.getClass()).b();
        if (r08 != null) goto L39;
        r08 = "{anonymous EditCommand}";
    L39:
        r06 = "Unknown EditCommand: ".concat(r08);
        goto L40
    L11:
        r24 = "   ";
        goto L12
    L42:
        ((C0495t) this.f219b).y(r22);
        C1585C r27 = (C1585C) this.f220c;
        if (r27 == null) goto L46;
        r27.a(r22);
    L46:
        return C1514n.f14137a;
    L55:
        B5.c r09 = (B5.c) r22;
        R0.e r010 = (R0.e) this.f219b;
        r010.f6238d.getClass();
        R0.p r28 = (R0.p) this.f220c;
        C2.f r011 = r010.f6239e;
        r011.getClass();
        R0.o r34 = r28.f6255a;
        if (r34 != null) goto L58;
        boolean r43 = true;
    L59:
        R0.n r012 = (R0.n) r011.f898b;
        int r53 = r28.f6257c;
        R0.k r29 = r28.f6256b;
        if (r43 == false) goto L63;
        Typeface r013 = r012.e(r29, r53);
    L65:
        r6 = new R0.q(r013, true);
    L66:
        if (r6 == null) goto L69;
        return r6;
    L69:
        throw new IllegalStateException("Could not load font");
    L63:
        if ((r34 instanceof R0.m) == false) goto L66;
        r013 = r012.h((R0.m) r34, r29, r53);
        goto L65
    L58:
        r43 = r34 instanceof R0.b;
        goto L59
    L70:
        C1181d r014 = (C1181d) r22;
        return r014.a(new C1180c(new x0(r32, ((l0.S) this.f219b).e(r014.f12479a.e(), r014.f12479a.getLayoutDirection(), r014), (o1) this.f220c), r8));
    L72:
        l0.M.m((InterfaceC1389d) r22, (l0.K) this.f219b, ((C1292u) ((o1) this.f220c).f5362a.get()).f13072a);
        return C1514n.f14137a;
    L74:
        InterfaceC1389d r210 = (InterfaceC1389d) r22;
        float r10 = r210.t(P.C0.f4796c);
        Q0 r015 = (Q0) this.f219b;
        long r35 = ((C1292u) r015.getValue()).f13072a;
        float r62 = 2;
        float r54 = r210.t(R.n.f6130a / r62);
        float r63 = r10 / r62;
        f5.f.f(r210, r35, r54 - r63, 0, new C1393h(r10, 0.0f, 0, 0, 30), 108);
        Q0 r36 = (Q0) this.f220c;
        if (Float.compare(((Y0.e) r36.getValue()).f7350a, 0) <= 0) goto L78;
        f5.f.f(r210, ((C1292u) r015.getValue()).f13072a, r210.t(((Y0.e) r36.getValue()).f7350a) - r63, 0, C1392g.f13602a, 108);
    L78:
        return C1514n.f14137a;
    L79:
        D0.H r016 = (D0.H) r22;
        long r37 = ((C1246f) ((C0213t) this.f219b).get()).f12886a;
        float r55 = C1246f.d(r37);
        if (r55 <= 0.0f) goto L95;
        float r64 = r016.t(AbstractC0428q0.f5369a);
        float r87 = r016.t(((h0) this.f220c).a(r016.getLayoutDirection())) - r64;
        float r72 = 2;
        float r65 = (r64 * r72) + (r55 + r87);
        Y0.k r56 = r016.getLayoutDirection();
        int[] r102 = AbstractC0426p0.f5365a;
        int r57 = r102[r56.ordinal()];
        C1387b r11 = r016.f1091a;
        if (r57 != 1) goto L85;
        float r58 = C1246f.d(r11.f13598b.z()) - r65;
    L84:
        float r13 = r58;
        if (r102[r016.getLayoutDirection().ordinal()] != 1) goto L89;
        r65 = C1246f.d(r11.f13598b.z()) - AbstractC0984a.p(r87, 0.0f);
    L89:
        float r15 = r65;
        float r211 = C1246f.b(r37);
        float r14 = (-r211) / r72;
        float r16 = r211 / r72;
        C1278f r212 = r11.f13598b;
        long r38 = r212.z();
        r212.o().p();
        ((C1278f) ((C.y) r212.f13045a).f877b).o().h(r13, r14, r15, r16, 0);     // Catch: Throwable -> L92
        r016.a();     // Catch: Throwable -> L92
        f5.f.z(r212, r38);
    L97:
        return C1514n.f14137a;
    L92:
        th = move-exception;
        f5.f.z(r212, r38);
        throw th;
    L85:
        r58 = AbstractC0984a.p(r87, 0.0f);
        goto L84
    L95:
        r016.a();
        goto L97
    L98:
        C1839g r017 = (C1839g) r22;
        K.O r213 = (K.O) this.f219b;
        boolean r39 = M0.I.b(r213.j().f6626b);
        C0467e0 r66 = r213.j;
        if (r39 == false) goto L101;
    L103:
        boolean r103 = false;
    L104:
        C0240l r112 = new C0240l(1);
        w.l r132 = (w.l) this.f220c;
        C1839g.b(r017, r112, r103, new K.T(r132, r213, r8));
        C1839g.b(r017, new C0240l(2), !r39, new K.T(r132, r213, r9));
        if (((Boolean) r66.getValue()).booleanValue() == false) goto L114;
        InterfaceC0222x0 r310 = r213.f3206f;
        if (r310 == null) goto L114;
        ClipDescription r311 = ((C0190h) r310).f2047a.getPrimaryClipDescription();
        if (r311 == null) goto L111;
        boolean r312 = r311.hasMimeType("text/*");
    L112:
        if (r312 != true) goto L114;
        boolean r313 = true;
    L115:
        C1839g.b(r017, new C0240l(3), r313, new K.T(r132, r213, r7));
        if (M0.I.c(r213.j().f6626b) == r213.j().f6625a.f3739a.length()) goto L118;
        r82 = true;
    L118:
        C1839g.b(r017, new C0240l(4), r82, new K.T(r132, r213, r52));
        return C1514n.f14137a;
    L111:
        r312 = false;
    L114:
        r313 = false;
        goto L115
    L101:
        if (((Boolean) r66.getValue()).booleanValue() == false) goto L103;
        r103 = true;
        goto L104
    L120:
        C1927p r018 = (C1927p) r22;
        long r44 = r018.f16750c;
        C0098x r73 = (C0098x) this.f220c;
        L3.c r214 = (L3.c) this.f219b;
        K.O r314 = (K.O) r214.f3528b;
        if (r314.h() == true) goto L123;
    L131:
        if (r83 == null) goto L134;
        r018.a();
    L134:
        return C1514n.f14137a;
    L123:
        if (r314.j().f6625a.f3739a.length() == 0) goto L131;
        G.W r67 = r314.f3204d;
        if (r67 == null) goto L131;
        if (r67.d() == null) goto L131;
        r214.u(r314.j(), r44, false, r73);
        r83 = 1;
        goto L131
    L135:
        K5.d r019 = (K5.d) r22;
        kotlin.jvm.internal.v r215 = (kotlin.jvm.internal.v) this.f219b;
        if (r215.f12979a != (-1)) goto L138;
        r215.f12979a = r019.a().f2831a;
    L138:
        ((kotlin.jvm.internal.v) this.f220c).f12979a = r019.a().f2832b + 1;
        return "";
    L140:
        S.F r020 = (S.F) r22;
        return new w0(r42, (S.X) this.f219b, (z.j) this.f220c);
    L142:
        KeyEvent r021 = ((v0.b) r22).f16122a;
        InputDevice r216 = r021.getDevice();
        if (r216 == null) goto L176;
        if (r216.supportsSource(513) == false) goto L176;
        if (r216.isVirtual() == true) goto L176;
        if (u4.c.o(v0.c.U(r021), 2) == false) goto L176;
        if (r021.getSource() == 257) goto L176;
        boolean r217 = G.T.i(19, r021);
        InterfaceC1218g r315 = (InterfaceC1218g) this.f219b;
        if (r217 == false) goto L161;
        r84 = ((androidx.compose.ui.focus.b) r315).d(5);
        goto L176
    L161:
        if (G.T.i(20, r021) == false) goto L164;
        r84 = ((androidx.compose.ui.focus.b) r315).d(6);
        goto L176
    L164:
        if (G.T.i(21, r021) == false) goto L167;
        r84 = ((androidx.compose.ui.focus.b) r315).d(3);
        goto L176
    L167:
        if (G.T.i(22, r021) == false) goto L170;
        r84 = ((androidx.compose.ui.focus.b) r315).d(4);
        goto L176
    L170:
        if (G.T.i(23, r021) == false) goto L176;
        InterfaceC0183e1 r022 = ((G.W) this.f220c).f2383c;
        if (r022 == null) goto L174;
        ((E0.B0) r022).b();
    L174:
        r84 = true;
    L176:
        return Boolean.valueOf(r84);
    L177:
        KeyEvent r023 = ((v0.b) r22).f16122a;
        if (((G.W) this.f219b).a() != G.M.f2361b) goto L185;
        if (r023.getKeyCode() != 4) goto L185;
        if (u4.c.o(v0.c.U(r023), 1) == false) goto L185;
        ((K.O) this.f220c).e(null);
        r85 = true;
    L185:
        return Boolean.valueOf(r85);
    L186:
        C0200m r024 = (C0200m) r22;
        E1 r218 = (E1) this.f219b;
        if (r218.f1809c == true) goto L195;
        C0705v r025 = r024.f2090a.h();
        a0.a r316 = (a0.a) this.f220c;
        r218.f1811e = r316;
        if (r218.f1810d != null) goto L192;
        r218.f1810d = r025;
        r025.a(r218);
        goto L195
    L192:
        if (r025.f9412c.compareTo(EnumC0699o.f9403c) < 0) goto L195;
        r218.f1808b.j(new a0.a(-2000640158, new D1(r218, r316, r9), true));
    L195:
        return C1514n.f14137a;
    L196:
        Throwable r026 = (Throwable) r22;
        ((Choreographer) ((C0203n0) this.f219b).f2099b).removeFrameCallback((ChoreographerFrameCallbackC0201m0) this.f220c);
        return C1514n.f14137a;
    L200:
        Throwable r027 = (Throwable) r22;
        L0 r028 = (L0) this.f219b;
        Object r219 = r028.f1867c;
        monitor-enter(r219);
        r028.f1869e = true;     // Catch: Throwable -> L213
        U.d r317 = r028.f1868d;     // Catch: Throwable -> L213
        int r45 = r317.f6956c;     // Catch: Throwable -> L213
        if (r45 <= 0) goto L215;
        Object[] r318 = r317.f6954a;     // Catch: Throwable -> L213
    L205:
        S0.p r59 = (S0.p) ((WeakReference) r318[r86]).get();     // Catch: Throwable -> L213
        if (r59 == null) goto L210;
        I.D r74 = r59.f6700b;     // Catch: Throwable -> L213
        if (r74 == null) goto L210;
        r59.a(r74);     // Catch: Throwable -> L213
        r59.f6700b = null;     // Catch: Throwable -> L213
    L210:
        r86 = r86 + 1;     // Catch: Throwable -> L213
        if (r86 < r45) goto L205;
    L215:
        r028.f1868d.h();     // Catch: Throwable -> L213
        monitor-exit(r219);
        ((C0188g0) this.f220c).f2043b.f6628a.h();
        return C1514n.f14137a;
    L213:
        th = move-exception;
        throw th;
    L221:
        L5.D r029 = (L5.D) r22;
        return new L0((I.B) this.f219b, new B.J((C0188g0) this.f220c, 14));
    L223:
        S.F r030 = (S.F) r22;
        Context r031 = (Context) this.f219b;
        Context r220 = r031.getApplicationContext();
        ComponentCallbacks2C0179d0 r319 = (ComponentCallbacks2C0179d0) this.f220c;
        r220.registerComponentCallbacks(r319);
        return new w0(r52, r031, r319);
    L225:
        S.F r032 = (S.F) r22;
        Context r033 = (Context) this.f219b;
        Context r221 = r033.getApplicationContext();
        ComponentCallbacks2C0176c0 r320 = (ComponentCallbacks2C0176c0) this.f220c;
        r221.registerComponentCallbacks(r320);
        return new w0(r7, r033, r320);
    L227:
        Throwable r321 = (Throwable) r22;
        ((C0045n) this.f219b).invoke(r321);
        C0092q r46 = (C0092q) this.f220c;
        ((N5.c) r46.f650d).j(r321, false);
    L228:
        Object r034 = ((N5.c) r46.f650d).e();
        if ((r034 instanceof N5.i) == false) goto L232;
        r034 = null;
    L232:
        C1514n r222 = C1514n.f14137a;
        if (r034 == null) goto L235;
        D1.M.f1381a.invoke(r034, r321);
        C1514n r035 = r222;
    L236:
        if (r035 != null) goto L228;
        return r222;
    L235:
        r035 = null;
        goto L236
    L238:
        B0.N r036 = (B0.N) r22;
        ArrayList r322 = (ArrayList) this.f219b;
        int r47 = r322.size();
        int r510 = 0;
    L239:
        if (r510 >= r47) goto L277;
        C0112n r68 = (C0112n) r322.get(r510);
        if (r68.f844m == Integer.MIN_VALUE) goto L276;
        List r104 = r68.f835b;
        int r113 = r104.size();
        int r12 = r8;
    L243:
        if (r12 >= r113) goto L274;
        B0.O r133 = (B0.O) r104.get(r12);
        int r142 = r12 * 2;
        int[] r152 = r68.f842k;
        long r143 = D5.b.a(r152[r142], r152[r142 + r9]);
        boolean r75 = r68.f840h;
        boolean r88 = r68.f841i;
        if (r75 == false) goto L261;
        if (r88 == false) goto L248;
        List r223 = r104;
        int r92 = (int) (r143 >> 32);
    L253:
        if (r88 == false) goto L259;
        int r144 = r68.f844m - ((int) (r143 & 4294967295L));
        if (r88 == false) goto L257;
        int r105 = r133.f424b;
    L258:
        int r145 = r144 - r105;
    L260:
        r143 = D5.b.a(r92, r145);
    L262:
        long r93 = Y0.h.c(r143, r68.f836c);
        B0.P r146 = B0.P.f428b;
        if (r88 == false) goto L266;
        int r89 = B0.Q.f432b;
        r036.getClass();
        B0.N.a(r036, r133);
        r133.a0(Y0.h.c(r93, r133.f427e), r23, r146);
        float r810 = r23;
        ArrayList r20 = r322;
    L273:
        r12 = r12 + 1;
        r104 = r223;
        r9 = 1;
        r23 = r810;
        r322 = r20;
        goto L243
    L266:
        int r76 = B0.Q.f432b;
        if (r036.b() != Y0.k.f7360a) goto L269;
    L270:
        r810 = r23;
        r20 = r322;
        B0.N.a(r036, r133);
        r133.a0(Y0.h.c(r93, r133.f427e), r810, r146);
        goto L273
    L269:
        if (r036.c() == 0) goto L270;
        r20 = r322;
        long r224 = D5.b.a((r036.c() - r133.f423a) - ((int) (r93 >> 32)), (int) (r93 & 4294967295L));
        B0.N.a(r036, r133);
        r810 = 0.0f;
        r133.a0(Y0.h.c(r224, r133.f427e), 0.0f, r146);
        goto L273
    L257:
        r105 = r133.f423a;
        goto L258
    L259:
        r145 = (int) (r143 & 4294967295L);
        goto L260
    L248:
        r223 = r104;
        int r106 = r68.f844m - ((int) (r143 >> 32));
        if (r88 == false) goto L251;
        int r94 = r133.f424b;
    L252:
        r92 = r106 - r94;
        goto L253
    L251:
        r94 = r133.f423a;
        goto L252
    L261:
        r223 = r104;
        goto L262
    L274:
        r510 = r510 + r9;
        r23 = r23;
        r8 = 0;
        goto L239
    L276:
        throw new IllegalArgumentException("position() should be called first");
    L277:
        ((S.X) this.f220c).getValue();
        return C1514n.f14137a;
    L279:
        S.F r037 = (S.F) r22;
        B.I r038 = (B.I) this.f219b;
        LinkedHashSet r225 = r038.f290c;
        Object r323 = this.f220c;
        r225.remove(r323);
        return new w0(1, r038, r323);
    L281:
        S.F r039 = (S.F) r22;
        y0 r040 = (y0) this.f219b;
        int r226 = r040.f240t;
        View r324 = (View) this.f220c;
        if (r226 != 0) goto L287;
        WeakHashMap r227 = r1.N.f15274a;
        W r228 = r040.f241u;
        r1.D.u(r324, r228);
        if (r324.isAttachedToWindow() == false) goto L286;
        r324.requestApplyInsets();
    L286:
        r324.addOnAttachStateChangeListener(r228);
        r1.N.j(r324, r228);
    L287:
        r040.f240t++;
        return new w0(0, r040, r324);
    L48:
        return f(r22);
    L50:
        return e(r22);
    L52:
        return d(r22);
    L54:
        return c(r22);
    L199:
        return b(r22);
    }
}
