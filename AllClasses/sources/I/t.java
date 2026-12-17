package I;

import A.x0;
import B0.InterfaceC0066p;
import E0.AbstractC0209q0;
import E0.i1;
import G.W;
import G.y0;
import K.O;
import M0.C0327f;
import M0.G;
import M0.I;
import S0.C0504a;
import S0.C0510g;
import S0.InterfaceC0512i;
import android.graphics.PointF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.C1243c;
import k0.C1244d;
import l0.M;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f2899a = null;

    static {
        f2899a = new t();
    }

    private final void C(W r42, SelectGesture r52, O r6) {
        if (r6 == null) goto L15;
        long r43 = AbstractC1693g.E(r42, M.F(AbstractC0209q0.e(r52)), G(AbstractC0209q0.c(r52)));
        W r02 = r6.f3204d;
        if (r02 == null) goto L7;
        r02.f(r43);
    L7:
        W r03 = r6.f3204d;
        if (r03 == null) goto L12;
        r03.e(I.f3712b);
    L12:
        if (I.b(r43) == true) goto L16;
        r6.p(false);
        r6.n(G.M.f2360a);
        return;
    L16:
        return;
    }

    private final void D(F r12, SelectGesture r22, E r32) {
        M.F(AbstractC0209q0.e(r22));
        G(AbstractC0209q0.c(r22));
        throw null;
    }

    private final void E(W r42, SelectRangeGesture r52, O r6) {
        if (r6 == null) goto L15;
        long r43 = AbstractC1693g.i(r42, M.F(AbstractC0209q0.f(r52)), M.F(AbstractC0209q0.s(r52)), G(q.b(r52)));
        W r02 = r6.f3204d;
        if (r02 == null) goto L7;
        r02.f(r43);
    L7:
        W r03 = r6.f3204d;
        if (r03 == null) goto L12;
        r03.e(I.f3712b);
    L12:
        if (I.b(r43) == true) goto L16;
        r6.p(false);
        r6.n(G.M.f2360a);
        return;
    L16:
        return;
    }

    private final void F(F r12, SelectRangeGesture r22, E r32) {
        M.F(AbstractC0209q0.f(r22));
        M.F(AbstractC0209q0.s(r22));
        G(q.b(r22));
        throw null;
    }

    private final int G(int r22) {
        if (r22 == 1) goto L6;
        return 0;
    L6:
        return 1;
    }

    private final int a(F r12, HandwritingGesture r22) {
        throw null;
    }

    private final int b(HandwritingGesture r32, B5.c r42) {
        String r33 = q.k(r32);
        if (r33 != null) goto L6;
        return 3;
    L6:
        r42.invoke(new C0504a(r33, 1));
        return 5;
    }

    private final int c(W r9, DeleteGesture r10, C0327f r11, B5.c r12) {
        int r02 = G(AbstractC0209q0.b(r10));
        long r32 = AbstractC1693g.E(r9, M.F(AbstractC0209q0.d(r10)), r02);
        if (I.b(r32) == false) goto L7;
        return f2899a.b(q.i(r10), r12);
    L7:
        if (r02 != 1) goto L9;
        boolean r6 = true;
    L10:
        h(r32, r11, r6, r12);
        return 1;
    L9:
        r6 = false;
        goto L10
    }

    private final int d(F r12, DeleteGesture r22, E r32) {
        G(AbstractC0209q0.b(r22));
        M.F(AbstractC0209q0.d(r22));
        throw null;
    }

    private final int e(W r10, DeleteRangeGesture r11, C0327f r12, B5.c r13) {
        int r02 = G(q.a(r11));
        long r42 = AbstractC1693g.i(r10, M.F(q.f(r11)), M.F(q.q(r11)), r02);
        if (I.b(r42) == false) goto L7;
        return f2899a.b(q.i(r11), r13);
    L7:
        if (r02 != 1) goto L9;
        boolean r7 = true;
    L10:
        h(r42, r12, r7, r13);
        return 1;
    L9:
        r7 = false;
        goto L10
    }

    private final int f(F r12, DeleteRangeGesture r22, E r32) {
        G(q.a(r22));
        M.F(q.f(r22));
        M.F(q.q(r22));
        throw null;
    }

    private final void g(F r12, long r22, boolean r42) {
        if (r42 == false) goto L5;
        throw null;
    L5:
        throw null;
    }

    private final void h(long r8, C0327f r10, boolean r11, B5.c r12) {
        if (r11 == false) goto L33;
        int r112 = I.f3713c;
        int r113 = (int) (r8 >> 32);
        int r32 = (int) (r8 & 4294967295L);
        int r42 = 10;
        if (r113 <= 0) goto L7;
        int r52 = Character.codePointBefore(r10, r113);
    L9:
        if (r32 >= r10.f3739a.length()) goto L12;
        r42 = Character.codePointAt(r10, r32);
    L12:
        if (AbstractC1693g.M(r52) == false) goto L23;
        if (AbstractC1693g.L(r42) == true) goto L17;
        if (AbstractC1693g.J(r42) == false) goto L23;
    L17:
        r113 = r113 - Character.charCount(r52);
        if (r113 == 0) goto L21;
        r52 = Character.codePointBefore(r10, r113);
        if (AbstractC1693g.M(r52) == true) goto L17;
    L21:
        r8 = I2.b.p(r113, r32);
    L23:
        if (AbstractC1693g.M(r42) == false) goto L33;
        if (AbstractC1693g.L(r52) == true) goto L28;
        if (AbstractC1693g.J(r52) == false) goto L33;
    L28:
        r32 = r32 + Character.charCount(r42);
        if (r32 == r10.f3739a.length()) goto L32;
        r42 = Character.codePointAt(r10, r32);
        if (AbstractC1693g.M(r42) == true) goto L28;
    L32:
        r8 = I2.b.p(r113, r32);
        goto L33
    L7:
        r52 = 10;
    L33:
        int r114 = (int) (4294967295L & r8);
        r12.invoke(new u(new InterfaceC0512i[]{new S0.A(r114, r114), new C0510g(I.c(r8), 0)}));
    }

    private final int k(W r7, InsertGesture r8, i1 r9, B5.c r10) {
        if (r9 == null) goto L4;
        PointF r02 = q.c(r8);
        long r03 = I2.b.j(r02.x, r02.y);
        y0 r22 = r7.d();
        if (r22 == null) goto L13;
        M0.n r23 = r22.f2685a.f3703b;
        InterfaceC0066p r52 = r7.c();
        if (r52 == null) goto L13;
        long r04 = r52.A(r03);
        int r92 = AbstractC1693g.D(r23, r04, r9);
        if (r92 == (-1)) goto L13;
        int r93 = r23.e(C1243c.a(r04, (r23.b(r92) + r23.d(r92)) / 2.0f, 1));
    L14:
        if (r93 == (-1)) goto L23;
        y0 r72 = r7.d();
        if (r72 != null) goto L18;
    L20:
        m(r93, q.l(r8), r10);
        return 1;
    L18:
        if (AbstractC1693g.j(r72.f2685a, r93) != true) goto L20;
    L23:
        return b(q.i(r8), r10);
    L13:
        r93 = -1;
        goto L14
    L4:
        return b(q.i(r8), r10);
    }

    private final int l(F r12, InsertGesture r22, E r32, i1 r42) {
        PointF r13 = q.c(r22);
        I2.b.j(r13.x, r13.y);
        throw null;
    }

    private final void m(int r42, String r52, B5.c r6) {
        r6.invoke(new u(new InterfaceC0512i[]{new S0.A(r42, r42), new C0504a(r52, 1)}));
    }

    private final int n(W r11, JoinOrSplitGesture r12, C0327f r13, i1 r14, B5.c r15) {
        if (r14 == null) goto L4;
        PointF r02 = q.d(r12);
        long r03 = I2.b.j(r02.x, r02.y);
        y0 r22 = r11.d();
        if (r22 == null) goto L13;
        M0.n r23 = r22.f2685a.f3703b;
        InterfaceC0066p r52 = r11.c();
        if (r52 == null) goto L13;
        long r04 = r52.A(r03);
        int r142 = AbstractC1693g.D(r23, r04, r14);
        if (r142 == (-1)) goto L13;
        int r143 = r23.e(C1243c.a(r04, (r23.b(r142) + r23.d(r142)) / 2.0f, 1));
    L14:
        if (r143 == (-1)) goto L38;
        y0 r112 = r11.d();
        if (r112 != null) goto L18;
    L20:
        int r113 = r143;
    L21:
        if (r113 <= 0) goto L27;
        int r122 = Character.codePointBefore(r13, r113);
        if (AbstractC1693g.L(r122) == false) goto L27;
        r113 = r113 - Character.charCount(r122);
    L27:
        if (r143 >= r13.f3739a.length()) goto L32;
        int r123 = Character.codePointAt(r13, r143);
        if (AbstractC1693g.L(r123) == false) goto L32;
        r143 = r143 + Character.charCount(r123);
    L32:
        long r53 = I2.b.p(r113, r143);
        if (I.b(r53) == false) goto L35;
        m((int) (r53 >> 32), " ", r15);
    L36:
        return 1;
    L35:
        h(r53, r13, false, r15);
        goto L36
    L18:
        if (AbstractC1693g.j(r112.f2685a, r143) != true) goto L20;
    L38:
        return b(q.i(r12), r15);
    L13:
        r143 = -1;
        goto L14
    L4:
        return b(q.i(r12), r15);
    }

    private final int o(F r12, JoinOrSplitGesture r22, E r32, i1 r42) {
        throw null;
    }

    private final int p(W r18, RemoveSpaceGesture r19, C0327f r20, i1 r21, B5.c r22) {
        y0 r52 = r18.d();
        if (r52 == null) goto L5;
        G r53 = r52.f2685a;
    L6:
        PointF r7 = q.e(r19);
        long r72 = I2.b.j(r7.x, r7.y);
        PointF r9 = q.p(r19);
        long r92 = I2.b.j(r9.x, r9.y);
        InterfaceC0066p r11 = r18.c();
        if (r53 == null) goto L19;
        if (r11 == null) goto L19;
        long r73 = r11.A(r72);
        long r93 = r11.A(r92);
        M0.n r54 = r53.f3703b;
        int r112 = AbstractC1693g.D(r54, r73, r21);
        int r02 = AbstractC1693g.D(r54, r93, r21);
        if (r112 != (-1)) goto L14;
        if (r02 != (-1)) goto L18;
        long r74 = I.f3712b;
    L21:
        if (I.b(r74) == true) goto L23;
        kotlin.jvm.internal.v r03 = new kotlin.jvm.internal.v();
        r03.f12979a = -1;
        kotlin.jvm.internal.v r55 = new kotlin.jvm.internal.v();
        r55.f12979a = -1;
        C0327f r94 = r20.b(I.e(r74), I.d(r74));
        Pattern r10 = Pattern.compile("\\s+");
        kotlin.jvm.internal.l.f(r10, "compile(...)");
        x0 r113 = new x0(14, r03, r55);
        String r95 = r94.f3739a;
        kotlin.jvm.internal.l.g(r95, "input");
        Matcher r102 = r10.matcher(r95);
        kotlin.jvm.internal.l.f(r102, "matcher(...)");
        if (r102.find(0) == true) goto L27;
        K5.d r14 = null;
    L28:
        if (r14 != null) goto L30;
        String r6 = r95.toString();
    L50:
        int r04 = r03.f12979a;
        if (r04 == (-1)) goto L58;
        int r23 = r55.f12979a;
        if (r23 == (-1)) goto L58;
        int r32 = (int) (r74 >> 32);
        String r05 = r6.substring(r04, r6.length() - (I.c(r74) - r55.f12979a));
        kotlin.jvm.internal.l.f(r05, "this as java.lang.String…ing(startIndex, endIndex)");
        r22.invoke(new u(new InterfaceC0512i[]{new S0.A(r32 + r04, r32 + r23), new C0504a(r05, 1)}));
        return 1;
    L58:
        return b(q.i(r19), r22);
    L30:
        int r103 = r95.length();
        StringBuilder r15 = new StringBuilder(r103);
        int r62 = 0;
    L31:
        r15.append(r95, r62, r14.a().f2831a);
        r113.invoke(r14);
        r15.append("");
        r62 = r14.a().f2832b + 1;
        Matcher r42 = r14.f3507a;
        int r16 = r42.end();
        if (r42.end() != r42.start()) goto L34;
        int r24 = 1;
    L35:
        int r25 = r16 + r24;
        String r33 = r14.f3508b;
        if (r25 > r33.length()) goto L42;
        Matcher r43 = r42.pattern().matcher(r33);
        kotlin.jvm.internal.l.f(r43, "matcher(...)");
        if (r43.find(r25) == true) goto L40;
        K5.d r26 = null;
    L41:
        r14 = r26;
    L43:
        if (r62 >= r103) goto L47;
        if (r14 != null) goto L31;
    L47:
        if (r62 >= r103) goto L49;
        r15.append(r95, r62, r103);
    L49:
        r6 = r15.toString();
        kotlin.jvm.internal.l.f(r6, "toString(...)");
        goto L50
    L40:
        r26 = new K5.d(r43, r33);
        goto L41
    L42:
        r14 = null;
        goto L43
    L34:
        r24 = 0;
        goto L35
    L27:
        r14 = new K5.d(r102, r95);
        goto L28
    L23:
        return f2899a.b(q.i(r19), r22);
    L18:
        float r06 = (r54.b(r02) + r54.d(r02)) / 2;
        r74 = r54.f(new C1244d(Math.min(C1243c.d(r73), C1243c.d(r93)), r06 - 0.1f, Math.max(C1243c.d(r73), C1243c.d(r93)), r06 + 0.1f), 0, M0.E.f3692a);
        goto L21
    L14:
        if (r02 == (-1)) goto L17;
        r112 = Math.min(r112, r02);
    L17:
        r02 = r112;
    L19:
        r74 = I.f3712b;
        goto L21
    L5:
        r53 = null;
        goto L6
    }

    private final int q(F r12, RemoveSpaceGesture r22, E r32, i1 r42) {
        throw null;
    }

    private final int r(W r32, SelectGesture r42, O r52, B5.c r6) {
        long r02 = AbstractC1693g.E(r32, M.F(AbstractC0209q0.e(r42)), G(AbstractC0209q0.c(r42)));
        if (I.b(r02) == true) goto L5;
        v(r02, r52, r6);
        return 1;
    L5:
        return f2899a.b(q.i(r42), r6);
    }

    private final int s(F r12, SelectGesture r22, E r32) {
        M.F(AbstractC0209q0.e(r22));
        G(AbstractC0209q0.c(r22));
        throw null;
    }

    private final int t(W r42, SelectRangeGesture r52, O r6, B5.c r7) {
        long r02 = AbstractC1693g.i(r42, M.F(AbstractC0209q0.f(r52)), M.F(AbstractC0209q0.s(r52)), G(q.b(r52)));
        if (I.b(r02) == true) goto L5;
        v(r02, r6, r7);
        return 1;
    L5:
        return f2899a.b(q.i(r52), r7);
    }

    private final int u(F r12, SelectRangeGesture r22, E r32) {
        M.F(AbstractC0209q0.f(r22));
        M.F(AbstractC0209q0.s(r22));
        G(q.b(r22));
        throw null;
    }

    private final void v(long r52, O r7, B5.c r8) {
        int r12 = I.f3713c;
        r8.invoke(new S0.A((int) (r52 >> 32), (int) (r52 & 4294967295L)));
        if (r7 == null) goto L6;
        r7.f(true);
        return;
    }

    private final void w(W r42, DeleteGesture r52, O r6) {
        if (r6 == null) goto L15;
        long r43 = AbstractC1693g.E(r42, M.F(AbstractC0209q0.d(r52)), G(AbstractC0209q0.b(r52)));
        W r02 = r6.f3204d;
        if (r02 == null) goto L7;
        r02.e(r43);
    L7:
        W r03 = r6.f3204d;
        if (r03 == null) goto L12;
        r03.f(I.f3712b);
    L12:
        if (I.b(r43) == true) goto L16;
        r6.p(false);
        r6.n(G.M.f2360a);
        return;
    L16:
        return;
    }

    private final void x(F r12, DeleteGesture r22, E r32) {
        M.F(AbstractC0209q0.d(r22));
        G(AbstractC0209q0.b(r22));
        throw null;
    }

    private final void y(W r42, DeleteRangeGesture r52, O r6) {
        if (r6 == null) goto L15;
        long r43 = AbstractC1693g.i(r42, M.F(q.f(r52)), M.F(q.q(r52)), G(q.a(r52)));
        W r02 = r6.f3204d;
        if (r02 == null) goto L7;
        r02.e(r43);
    L7:
        W r03 = r6.f3204d;
        if (r03 == null) goto L12;
        r03.f(I.f3712b);
    L12:
        if (I.b(r43) == true) goto L16;
        r6.p(false);
        r6.n(G.M.f2360a);
        return;
    L16:
        return;
    }

    private final void z(F r12, DeleteRangeGesture r22, E r32) {
        M.F(q.f(r22));
        M.F(q.q(r22));
        G(q.a(r22));
        throw null;
    }

    public final boolean A(W r42, PreviewableHandwritingGesture r52, O r6, CancellationSignal r7) {
        C0327f r02 = r42.j;
        if (r02 != null) goto L5;
        return false;
    L5:
        y0 r22 = r42.d();
        if (r22 == null) goto L10;
        M0.F r23 = r22.f2685a.f3702a;
        if (r23 == null) goto L10;
        C0327f r24 = r23.f3694a;
    L12:
        if (r02.equals(r24) == true) goto L15;
        return false;
    L15:
        if (q.n(r52) == false) goto L18;
        C(r42, q.j(r52), r6);
    L26:
        if (r7 == null) goto L31;
        r7.setOnCancelListener(new r(r6, 0));
        return true;
    L31:
        return true;
    L18:
        if (AbstractC0209q0.q(r52) == false) goto L21;
        w(r42, AbstractC0209q0.g(r52), r6);
        goto L26
    L21:
        if (AbstractC0209q0.u(r52) == false) goto L24;
        E(r42, AbstractC0209q0.l(r52), r6);
        goto L26
    L24:
        if (AbstractC0209q0.w(r52) == false) goto L30;
        y(r42, AbstractC0209q0.h(r52), r6);
        goto L26
    L30:
        return false;
    L10:
        r24 = null;
        goto L12
    }

    public final boolean B(F r22, PreviewableHandwritingGesture r32, E r42, CancellationSignal r52) {
        if (q.n(r32) == false) goto L6;
        D(r22, q.j(r32), r42);
    L14:
        if (r52 == null) goto L20;
        r52.setOnCancelListener(new s());
        return true;
    L20:
        return true;
    L6:
        if (AbstractC0209q0.q(r32) == false) goto L9;
        x(r22, AbstractC0209q0.g(r32), r42);
        goto L14
    L9:
        if (AbstractC0209q0.u(r32) == false) goto L12;
        F(r22, AbstractC0209q0.l(r32), r42);
        goto L14
    L12:
        if (AbstractC0209q0.w(r32) == false) goto L18;
        z(r22, AbstractC0209q0.h(r32), r42);
        goto L14
    L18:
        return false;
    }

    public final int i(W r7, HandwritingGesture r8, O r9, i1 r10, B5.c r11) {
        C0327f r32 = r7.j;
        if (r32 != null) goto L5;
        return 3;
    L5:
        y0 r12 = r7.d();
        if (r12 == null) goto L10;
        M0.F r13 = r12.f2685a.f3702a;
        if (r13 == null) goto L10;
        C0327f r14 = r13.f3694a;
    L12:
        if (r32.equals(r14) == true) goto L15;
        return 3;
    L15:
        if (q.n(r8) == false) goto L18;
        return r(r7, q.j(r8), r9, r11);
    L18:
        if (AbstractC0209q0.q(r8) == false) goto L21;
        return c(r7, AbstractC0209q0.g(r8), r32, r11);
    L21:
        if (AbstractC0209q0.u(r8) == false) goto L24;
        return t(r7, AbstractC0209q0.l(r8), r9, r11);
    L24:
        if (AbstractC0209q0.w(r8) == false) goto L27;
        return e(r7, AbstractC0209q0.h(r8), r32, r11);
    L27:
        if (AbstractC0209q0.C(r8) == false) goto L30;
        return n(r7, AbstractC0209q0.j(r8), r32, r10, r11);
    L30:
        if (AbstractC0209q0.y(r8) == false) goto L33;
        return k(r7, AbstractC0209q0.i(r8), r10, r11);
    L33:
        if (AbstractC0209q0.A(r8) == true) goto L43;
        return 2;
    L43:
        return p(r7, AbstractC0209q0.k(r8), r32, r10, r11);
    L10:
        r14 = null;
        goto L12
    }

    public final int j(F r22, HandwritingGesture r32, E r42, i1 r52) {
        if (q.n(r32) == false) goto L6;
        return s(r22, q.j(r32), r42);
    L6:
        if (AbstractC0209q0.q(r32) == false) goto L9;
        return d(r22, AbstractC0209q0.g(r32), r42);
    L9:
        if (AbstractC0209q0.u(r32) == false) goto L12;
        return u(r22, AbstractC0209q0.l(r32), r42);
    L12:
        if (AbstractC0209q0.w(r32) == false) goto L15;
        return f(r22, AbstractC0209q0.h(r32), r42);
    L15:
        if (AbstractC0209q0.C(r32) == false) goto L18;
        return o(r22, AbstractC0209q0.j(r32), r42, r52);
    L18:
        if (AbstractC0209q0.y(r32) == false) goto L21;
        return l(r22, AbstractC0209q0.i(r32), r42, r52);
    L21:
        if (AbstractC0209q0.A(r32) == true) goto L31;
        return 2;
    L31:
        return q(r22, AbstractC0209q0.k(r32), r42, r52);
    }
}
