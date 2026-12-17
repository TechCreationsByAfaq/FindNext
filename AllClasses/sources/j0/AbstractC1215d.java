package j0;

import A.e0;
import A.m0;
import B.C0040i;
import B.C0042k;
import B.C0043l;
import B0.AbstractC0056f;
import B0.W;
import C.C0102d;
import C.C0112n;
import C.C0114p;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.F;
import D0.Y;
import D0.d0;
import D0.r0;
import E0.B;
import K.K;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import e0.AbstractC1005p;
import java.util.Arrays;
import k0.C1244d;
import kotlin.jvm.internal.x;
import p5.AbstractC1545k;
import u.AbstractC1756i;

/* renamed from: j0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1215d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f12626a = null;

    static {
        f12626a = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [U.d] */
    public static final void A(r r9) {
        AbstractC1005p r02 = r9.f11168a;
        if (r02.f11180r == false) goto L52;
        F r92 = AbstractC0124f.v(r9);
        AbstractC1005p r12 = r02;
    L5:
        if (r92 == null) goto L50;
        if ((((AbstractC1005p) r92.f1052B.f1205f).f11171d & 5120) == 0) goto L44;
    L8:
        if (r12 == null) goto L44;
        int r22 = r12.f11170c;
        if ((r22 & 5120) == 0) goto L43;
        if (r12 == r02) goto L16;
        if ((r22 & 1024) == 0) goto L16;
        return;
    L16:
        if ((r22 & 4096) == 0) goto L43;
        AbstractC0132n r23 = r12;
        ?? r42 = 0;
    L18:
        if (r23 == 0) goto L43;
        if ((r23 instanceof InterfaceC1214c) == true) goto L21;
        if ((r23.f11170c & 4096) == 0) goto L42;
        if ((r23 instanceof AbstractC0132n) == false) goto L42;
        AbstractC1005p r52 = r23.f1296t;
        int r6 = 0;
        r23 = r23;
        r42 = r42;
    L28:
        if (r52 == null) goto L40;
        if ((r52.f11170c & 4096) == 0) goto L39;
        r6 = r6 + 1;
        r42 = r42;
        if (r6 != 1) goto L34;
        r23 = r52;
        goto L39
    L34:
        if (r42 != 0) goto L36;
        r42 = new U.d(new AbstractC1005p[16]);
    L36:
        if (r23 == 0) goto L38;
        r42.b(r23);
        r23 = 0;
    L38:
        r42.b(r52);
    L39:
        r52 = r52.f11173f;
        r23 = r23;
        r42 = r42;
        goto L28
    L40:
        if (r6 == 1) goto L18;
    L42:
        r23 = AbstractC0124f.f(r42);
        goto L18
    L21:
        InterfaceC1214c r24 = (InterfaceC1214c) r23;
        r24.E(o(r24));
    L43:
        r12 = r12.f11172e;
    L44:
        r92 = r92.s();
        if (r92 == null) goto L49;
        Y r13 = r92.f1052B;
        if (r13 == null) goto L49;
        r12 = (r0) r13.f1204e;
    L49:
        r12 = null;
        goto L5
    L50:
        return;
    L52:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    public static final boolean B(r r12) {
        Boolean r13 = C(r12, 7);
        if (r13 != null) goto L7;
        return false;
    L7:
        return r13.booleanValue();
    }

    public static final Boolean C(r r42, int r52) {
        K r02 = F(r42);
        s r12 = new s(r42, 1);
    L6:
        th = move-exception;
        K.b(r02);
        throw th;
    L4:
        if (r02.f3186b == false) goto L8;
        K.a(r02);     // Catch: Throwable -> L6
    L8:
        r02.f3186b = true;     // Catch: Throwable -> L6
        ((U.d) r02.f3188d).b(r12);     // Catch: Throwable -> L6
        int r53 = AbstractC1756i.e(w(r42, r52));     // Catch: Throwable -> L6
        if (r53 == 0) goto L20;
        if (r53 != 1) goto L12;
    L19:
        Boolean r43 = null;
    L21:
        K.b(r02);
        return r43;
    L12:
        if (r53 != 2) goto L14;
        r43 = Boolean.TRUE;     // Catch: Throwable -> L6
        goto L21
    L14:
        if (r53 == 3) goto L19;
        throw new I0.f();     // Catch: Throwable -> L6
    L20:
        r43 = Boolean.valueOf(x(r42));     // Catch: Throwable -> L6
        goto L21
    }

    public static final boolean D(r r12, r r13) {
        AbstractC1005p r02 = r13.f11168a;
        if (r02.f11180r == false) goto L130;
        AbstractC1005p r03 = r02.f11172e;
        F r14 = AbstractC0124f.v(r13);
    L6:
        if (r14 == null) goto L44;
        if ((((AbstractC1005p) r14.f1052B.f1205f).f11171d & 1024) == 0) goto L38;
    L9:
        if (r03 == null) goto L38;
        if ((r03.f11170c & 1024) == 0) goto L37;
        AbstractC1005p r7 = r03;
        U.d r8 = null;
    L13:
        if (r7 == null) goto L37;
        if ((r7 instanceof r) == true) goto L46;
        if ((r7.f11170c & 1024) == 0) goto L36;
        if ((r7 instanceof AbstractC0132n) == false) goto L36;
        AbstractC1005p r9 = ((AbstractC0132n) r7).f1296t;
        int r10 = 0;
    L22:
        if (r9 == null) goto L34;
        if ((r9.f11170c & 1024) == 0) goto L33;
        r10 = r10 + 1;
        if (r10 != 1) goto L28;
        r7 = r9;
        goto L33
    L28:
        if (r8 != null) goto L30;
        r8 = new U.d(new AbstractC1005p[16]);
    L30:
        if (r7 == null) goto L32;
        r8.b(r7);
        r7 = null;
    L32:
        r8.b(r9);
    L33:
        r9 = r9.f11173f;
        goto L22
    L34:
        if (r10 == 1) goto L13;
    L36:
        r7 = AbstractC0124f.f(r8);
    L46:
        if (kotlin.jvm.internal.l.c(r7, r12) == false) goto L128;
        int r04 = r12.v0().ordinal();
        q r15 = q.f12657b;
        if (r04 == 0) goto L125;
        if (r04 == 1) goto L116;
        if (r04 != 2) goto L53;
        return false;
    L53:
        if (r04 != 3) goto L114;
        AbstractC1005p r05 = r12.f11168a;
        if (r05.f11180r == false) goto L112;
        AbstractC1005p r06 = r05.f11172e;
        F r22 = AbstractC0124f.v(r12);
    L57:
        if (r22 == null) goto L95;
        if ((((AbstractC1005p) r22.f1052B.f1205f).f11171d & 1024) == 0) goto L89;
    L60:
        if (r06 == null) goto L89;
        if ((r06.f11170c & 1024) == 0) goto L88;
        AbstractC1005p r72 = r06;
        U.d r82 = null;
    L64:
        if (r72 == null) goto L88;
        if ((r72 instanceof r) == true) goto L96;
        if ((r72.f11170c & 1024) == 0) goto L87;
        if ((r72 instanceof AbstractC0132n) == false) goto L87;
        AbstractC1005p r92 = ((AbstractC0132n) r72).f1296t;
        int r102 = 0;
    L73:
        if (r92 == null) goto L85;
        if ((r92.f11170c & 1024) == 0) goto L84;
        r102 = r102 + 1;
        if (r102 != 1) goto L79;
        r72 = r92;
        goto L84
    L79:
        if (r82 != null) goto L81;
        r82 = new U.d(new AbstractC1005p[16]);
    L81:
        if (r72 == null) goto L83;
        r82.b(r72);
        r72 = null;
    L83:
        r82.b(r92);
    L84:
        r92 = r92.f11173f;
        goto L73
    L85:
        if (r102 == 1) goto L64;
    L87:
        r72 = AbstractC0124f.f(r82);
    L96:
        r r73 = (r) r72;
        if (r73 == null) goto L99;
    L102:
        if (r73 != null) goto L104;
        return false;
    L104:
        if (D(r73, r12) == false) goto L175;
        boolean r42 = D(r12, r13);
        if (r12.v0() != r15) goto L110;
        if (r42 == false) goto L176;
        A(r73);
        return r42;
    L176:
        return r42;
    L110:
        throw new IllegalStateException("Deactivated node is focused");
    L175:
        return false;
    L99:
        if (((Boolean) ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(r12)).getFocusOwner()).f9062a.invoke(null, null)).booleanValue() == false) goto L102;
        p(r13);
        r12.z0(r15);
    L173:
        return true;
    L88:
        r06 = r06.f11172e;
    L89:
        r22 = r22.s();
        if (r22 == null) goto L94;
        Y r07 = r22.f1052B;
        if (r07 == null) goto L94;
        r06 = (r0) r07.f1204e;
    L94:
        r06 = null;
        goto L57
    L95:
        r72 = null;
        goto L96
    L112:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L114:
        throw new I0.f();
    L116:
        if (n(r12) == null) goto L124;
        r r122 = n(r12);
        if (r122 == null) goto L120;
        boolean r123 = e(r122, false);
    L121:
        if (r123 == false) goto L178;
        p(r13);
        goto L173
    L178:
        return false;
    L120:
        r123 = true;
        goto L121
    L124:
        throw new IllegalArgumentException("ActiveParent with no focused child");
    L125:
        p(r13);
        r12.z0(r15);
        goto L173
    L128:
        throw new IllegalStateException("Non child node cannot request focus.");
    L37:
        r03 = r03.f11172e;
    L38:
        r14 = r14.s();
        if (r14 == null) goto L43;
        Y r08 = r14.f1052B;
        if (r08 == null) goto L43;
        r03 = (r0) r08.f1204e;
    L43:
        r03 = null;
        goto L6
    L44:
        r7 = null;
        goto L46
    L130:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    public static final boolean E(View r32, Integer r42, Rect r52) {
        if (r42 != null) goto L5;
        return r32.requestFocus();
    L5:
        if ((r32 instanceof ViewGroup) == false) goto L33;
        ViewGroup r02 = (ViewGroup) r32;
        if (r02.isFocused() == false) goto L11;
        return true;
    L11:
        if (r02.isFocusable() == false) goto L16;
        if (r32.hasFocus() == true) goto L16;
        return r32.requestFocus(r42.intValue(), r52);
    L16:
        if ((r32 instanceof B) == true) goto L36;
        if (r52 == null) goto L24;
        View r03 = FocusFinder.getInstance().findNextFocusFromRect(r02, r52, r42.intValue());
        if (r03 == null) goto L38;
        return r03.requestFocus(r42.intValue(), r52);
    L38:
        return r32.requestFocus(r42.intValue(), r52);
    L24:
        if (r32.hasFocus() == false) goto L26;
        View r53 = r32.findFocus();
    L27:
        View r54 = FocusFinder.getInstance().findNextFocus(r02, r53, r42.intValue());
        if (r54 == null) goto L31;
        return r54.requestFocus(r42.intValue());
    L31:
        return r32.requestFocus(r42.intValue());
    L26:
        r53 = null;
        goto L27
    L36:
        return r32.requestFocus(r42.intValue(), r52);
    L33:
        return r32.requestFocus(r42.intValue(), r52);
    }

    public static final K F(r r02) {
        return ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(r02)).getFocusOwner()).f9068h;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    public static final Object G(r r10, int r11, B5.c r12) {
        AbstractC1005p r02 = r10.f11168a;
        if (r02.f11180r == false) goto L99;
        AbstractC1005p r03 = r02.f11172e;
        F r13 = AbstractC0124f.v(r10);
    L5:
        Object r42 = null;
        if (r13 == null) goto L44;
        if ((((AbstractC1005p) r13.f1052B.f1205f).f11171d & 1024) == 0) goto L38;
    L9:
        if (r03 == null) goto L38;
        if ((r03.f11170c & 1024) == 0) goto L37;
        AbstractC1005p r52 = r03;
        U.d r6 = null;
    L13:
        if (r52 == null) goto L37;
        if ((r52 instanceof r) == true) goto L45;
        if ((r52.f11170c & 1024) == 0) goto L36;
        if ((r52 instanceof AbstractC0132n) == false) goto L36;
        AbstractC1005p r7 = ((AbstractC0132n) r52).f1296t;
        int r8 = 0;
    L22:
        if (r7 == null) goto L34;
        if ((r7.f11170c & 1024) == 0) goto L33;
        r8 = r8 + 1;
        if (r8 != 1) goto L28;
        r52 = r7;
        goto L33
    L28:
        if (r6 != null) goto L30;
        r6 = new U.d(new AbstractC1005p[16]);
    L30:
        if (r52 == null) goto L32;
        r6.b(r52);
        r52 = null;
    L32:
        r6.b(r7);
    L33:
        r7 = r7.f11173f;
        goto L22
    L34:
        if (r8 == 1) goto L13;
    L36:
        r52 = AbstractC0124f.f(r6);
    L45:
        r r53 = (r) r52;
        if (r53 == null) goto L50;
        C0.g r04 = AbstractC0056f.f458a;
        if (kotlin.jvm.internal.l.c((C0043l) r53.I(r04), (C0043l) r10.I(r04)) == false) goto L50;
        return null;
    L50:
        C0043l r102 = (C0043l) r10.I(AbstractC0056f.f458a);
        if (r102 == null) goto L97;
        int r05 = 5;
        if (C1213b.a(r11, 5) == true) goto L70;
        r05 = 6;
        if (C1213b.a(r11, 6) == true) goto L70;
        r05 = 3;
        if (C1213b.a(r11, 3) == true) goto L70;
        r05 = 4;
        if (C1213b.a(r11, 4) == true) goto L70;
        if (C1213b.a(r11, 1) == false) goto L68;
        r05 = 2;
        goto L70
    L68:
        if (C1213b.a(r11, 2) == false) goto L96;
        r05 = 1;
        goto L70
    L96:
        throw new IllegalStateException("Unsupported direction for beyond bounds layout");
    L70:
        C0114p r112 = r102.f350a;
        if (r112.f846a.l() <= 0) goto L127;
        C0102d r113 = r112.f846a;
        if (r113.k().f705a.isEmpty() == true) goto L127;
        if (r102.k(r05) == false) goto L78;
        int r14 = Math.min(r113.l() - 1, ((C0112n) AbstractC1545k.A0(r113.k().f705a)).f834a);
    L79:
        x r22 = new x();
        L3.c r32 = r102.f351b;
        r32.getClass();
        C0040i r54 = new C0040i(r14, r14);
        U.d r15 = (U.d) r32.f3528b;
        r15.b(r54);
        r22.f12981a = r54;
    L80:
        if (r42 != null) goto L91;
        if (r102.j((C0040i) r22.f12981a, r05) == false) goto L91;
        C0040i r33 = (C0040i) r22.f12981a;
        int r43 = r33.f344a;
        boolean r55 = r102.k(r05);
        int r34 = r33.f345b;
        if (r55 == false) goto L86;
        r34 = r34 + 1;
    L87:
        C0040i r56 = new C0040i(r43, r34);
        r15.b(r56);
        r15.n((C0040i) r22.f12981a);
        r22.f12981a = r56;
        F r35 = (F) r113.f773x.getValue();
        if (r35 == null) goto L90;
        r35.k();
    L90:
        r42 = r12.invoke(new C0042k(r102, r22, r05));
        goto L80
    L86:
        r43 = r43 - 1;
    L91:
        r15.n((C0040i) r22.f12981a);
        F r103 = (F) r113.f773x.getValue();
        if (r103 == null) goto L125;
        r103.k();
        return r42;
    L125:
        return r42;
    L78:
        r14 = Math.max(0, r113.f755d);
    L127:
        return r12.invoke(C0043l.f349d);
    L97:
        return null;
    L37:
        r03 = r03.f11172e;
    L38:
        r13 = r13.s();
        if (r13 == null) goto L43;
        Y r06 = r13.f1052B;
        if (r06 == null) goto L43;
        r03 = (r0) r06.f1204e;
    L43:
        r03 = null;
        goto L5
    L44:
        r52 = null;
        goto L45
    L99:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    public static final boolean H(int r10, e0 r11, r r12, C1244d r13) {
        U.d r02 = new U.d(new r[16]);
        AbstractC1005p r122 = r12.f11168a;
        if (r122.f11180r == false) goto L59;
        U.d r22 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r122.f11173f;
        if (r32 != null) goto L7;
        AbstractC0124f.b(r22, r122);
    L9:
        if (r22.m() == false) goto L45;
        AbstractC1005p r123 = (AbstractC1005p) r22.o(r22.f6956c - 1);
        if ((r123.f11171d & 1024) == 0) goto L12;
    L13:
        if (r123 == null) goto L9;
        if ((r123.f11170c & 1024) != 0) goto L16;
        r123 = r123.f11173f;
        goto L13
    L16:
        U.d r6 = null;
    L17:
        if (r123 == null) goto L9;
        if ((r123 instanceof r) == true) goto L20;
        if ((r123.f11170c & 1024) == 0) goto L42;
        if ((r123 instanceof AbstractC0132n) == false) goto L42;
        AbstractC1005p r7 = ((AbstractC0132n) r123).f1296t;
        int r8 = 0;
    L28:
        if (r7 == null) goto L40;
        if ((r7.f11170c & 1024) == 0) goto L39;
        r8 = r8 + 1;
        if (r8 != 1) goto L34;
        r123 = r7;
        goto L39
    L34:
        if (r6 != null) goto L36;
        r6 = new U.d(new AbstractC1005p[16]);
    L36:
        if (r123 == null) goto L38;
        r6.b(r123);
        r123 = null;
    L38:
        r6.b(r7);
    L39:
        r7 = r7.f11173f;
        goto L28
    L40:
        if (r8 == 1) goto L17;
    L42:
        r123 = AbstractC0124f.f(r6);
        goto L17
    L20:
        r r124 = (r) r123;
        if (r124.f11180r == false) goto L42;
        r02.b(r124);
        goto L42
    L12:
        AbstractC0124f.b(r22, r123);
    L45:
        if (r02.m() == false) goto L57;
        r r125 = h(r02, r13, r10);
        if (r125 == null) goto L48;
        if (r125.u0().f12642a == true) goto L52;
        if (l(r10, r11, r125, r13) == true) goto L55;
        r02.n(r125);
        goto L45
    L55:
        return true;
    L52:
        return ((Boolean) r11.invoke(r125)).booleanValue();
    L48:
        return false;
    L57:
        return false;
    L7:
        r22.b(r32);
        goto L9
    L59:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final boolean I(r r16, r r17, int r18, e0 r19) {
        if (r16.v0() != q.f12657b) goto L138;
        Object[] r52 = new r[16];
        AbstractC1005p r6 = r16.f11168a;
        if (r6.f11180r == false) goto L136;
        U.d r7 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r8 = r6.f11173f;
        if (r8 != null) goto L10;
        AbstractC0124f.b(r7, r6);
    L9:
        int r62 = 0;
    L12:
        if (r7.m() == false) goto L48;
        AbstractC1005p r82 = (AbstractC1005p) r7.o(r7.f6956c - 1);
        if ((r82.f11171d & 1024) == 0) goto L15;
    L16:
        if (r82 == null) goto L12;
        if ((r82.f11170c & 1024) != 0) goto L19;
        r82 = r82.f11173f;
        goto L16
    L19:
        U.d r13 = null;
    L20:
        if (r82 == null) goto L12;
        if ((r82 instanceof r) == true) goto L23;
        if ((r82.f11170c & 1024) == 0) goto L46;
        if ((r82 instanceof AbstractC0132n) == false) goto L46;
        AbstractC1005p r14 = ((AbstractC0132n) r82).f1296t;
        int r15 = 0;
    L32:
        if (r14 == null) goto L44;
        if ((r14.f11170c & 1024) == 0) goto L43;
        r15 = r15 + 1;
        if (r15 != 1) goto L38;
        r82 = r14;
        goto L43
    L38:
        if (r13 != null) goto L40;
        r13 = new U.d(new AbstractC1005p[16]);
    L40:
        if (r82 == null) goto L42;
        r13.b(r82);
        r82 = null;
    L42:
        r13.b(r14);
    L43:
        r14 = r14.f11173f;
        goto L32
    L44:
        if (r15 == 1) goto L20;
    L46:
        r82 = AbstractC0124f.f(r13);
        goto L20
    L23:
        r r83 = (r) r82;
        int r142 = r62 + 1;
        if (r52.length >= r142) goto L26;
        r52 = Arrays.copyOf(r52, Math.max(r142, r52.length * 2));
        kotlin.jvm.internal.l.f(r52, "copyOf(this, newSize)");
    L26:
        r52[r62] = r83;
        r62 = r142;
        goto L46
    L15:
        AbstractC0124f.b(r7, r82);
        goto L12
    L48:
        t r72 = t.f12665a;
        kotlin.jvm.internal.l.g(r52, "<this>");
        Arrays.sort(r52, 0, r62, r72);
        if (C1213b.a(r18, 1) == false) goto L65;
        int r63 = new H5.g(0, r62 - 1, 1).f2832b;
        if (r63 < 0) goto L81;
        boolean r73 = false;
        int r84 = 0;
    L53:
        if (r73 == false) goto L60;
        r r11 = (r) r52[r84];
        if (t(r11) == false) goto L60;
        if (k(r11, r19) == false) goto L60;
        return true;
    L60:
        if (kotlin.jvm.internal.l.c(r52[r84], r17) == false) goto L62;
        r73 = true;
    L62:
        if (r84 == r63) goto L81;
        r84 = r84 + 1;
    L81:
        if (C1213b.a(r18, 1) == false) goto L83;
    L132:
        return false;
    L83:
        if (r16.u0().f12642a == false) goto L132;
        AbstractC1005p r12 = r16.f11168a;
        if (r12.f11180r == false) goto L131;
        AbstractC1005p r110 = r12.f11172e;
        F r22 = AbstractC0124f.v(r16);
    L87:
        if (r22 == null) goto L125;
        if ((((AbstractC1005p) r22.f1052B.f1205f).f11171d & 1024) == 0) goto L119;
    L90:
        if (r110 == null) goto L119;
        if ((r110.f11170c & 1024) == 0) goto L118;
        AbstractC1005p r53 = r110;
        U.d r64 = null;
    L94:
        if (r53 == null) goto L118;
        if ((r53 instanceof r) == true) goto L97;
        if ((r53.f11170c & 1024) == 0) goto L117;
        if ((r53 instanceof AbstractC0132n) == false) goto L117;
        AbstractC1005p r74 = ((AbstractC0132n) r53).f1296t;
        int r85 = 0;
    L103:
        if (r74 == null) goto L115;
        if ((r74.f11170c & 1024) == 0) goto L114;
        r85 = r85 + 1;
        if (r85 != 1) goto L109;
        r53 = r74;
        goto L114
    L109:
        if (r64 != null) goto L111;
        r64 = new U.d(new AbstractC1005p[16]);
    L111:
        if (r53 == null) goto L113;
        r64.b(r53);
        r53 = null;
    L113:
        r64.b(r74);
    L114:
        r74 = r74.f11173f;
        goto L103
    L115:
        if (r85 == 1) goto L94;
    L117:
        r53 = AbstractC0124f.f(r64);
        goto L94
    L97:
        AbstractC1005p r122 = r53;
    L126:
        if (r122 == null) goto L132;
        return ((Boolean) r19.invoke(r16)).booleanValue();
    L118:
        r110 = r110.f11172e;
    L119:
        r22 = r22.s();
        if (r22 == null) goto L124;
        Y r111 = r22.f1052B;
        if (r111 == null) goto L124;
        r110 = (r0) r111.f1204e;
    L124:
        r110 = null;
        goto L87
    L125:
        r122 = null;
        goto L126
    L131:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L65:
        if (C1213b.a(r18, 2) == false) goto L134;
        int r65 = new H5.g(0, r62 - 1, 1).f2832b;
        if (r65 < 0) goto L81;
        boolean r75 = false;
    L69:
        if (r75 == false) goto L76;
        r r86 = (r) r52[r65];
        if (t(r86) == false) goto L76;
        if (a(r86, r19) == false) goto L76;
        return true;
    L76:
        if (kotlin.jvm.internal.l.c(r52[r65], r17) == false) goto L78;
        r75 = true;
    L78:
        if (r65 == 0) goto L81;
        r65 = r65 - 1;
        goto L69
    L134:
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    L10:
        r7.b(r8);
        goto L9
    L136:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L138:
        throw new IllegalStateException("This function should only be used within a parent that has focus.");
    }

    public static final Integer J(int r32) {
        if (C1213b.a(r32, 5) == false) goto L6;
        return 33;
    L6:
        if (C1213b.a(r32, 6) == false) goto L9;
        return 130;
    L9:
        if (C1213b.a(r32, 3) == false) goto L12;
        return 17;
    L12:
        if (C1213b.a(r32, 4) == false) goto L15;
        return 66;
    L15:
        if (C1213b.a(r32, 1) == false) goto L18;
        return 2;
    L18:
        if (C1213b.a(r32, 2) == true) goto L27;
        return null;
    L27:
        return 1;
    }

    public static final C1213b K(int r22) {
        if (r22 == 1) goto L20;
        if (r22 == 2) goto L26;
        if (r22 == 17) goto L25;
        if (r22 == 33) goto L24;
        if (r22 == 66) goto L23;
        if (r22 == 130) goto L22;
        return null;
    L22:
        return new C1213b(6);
    L23:
        return new C1213b(4);
    L24:
        return new C1213b(5);
    L25:
        return new C1213b(3);
    L26:
        return new C1213b(1);
    L20:
        return new C1213b(2);
    }

    public static final Boolean L(int r6, e0 r7, r r8, C1244d r9) {
        int r02 = r8.v0().ordinal();
        if (r02 == 0) goto L50;
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L50;
        if (r02 != 3) goto L16;
        if (r8.u0().f12642a == true) goto L51;
        if (r9 != null) goto L14;
        return Boolean.valueOf(i(r8, r6, r7));
    L14:
        return Boolean.valueOf(H(r6, r7, r8, r9));
    L51:
        return (Boolean) r7.invoke(r8);
    L16:
        throw new I0.f();
    L17:
        r r03 = n(r8);
        if (r03 == null) goto L48;
        int r52 = r03.v0().ordinal();
        if (r52 == 0) goto L43;
        if (r52 == 1) goto L28;
        if (r52 == 2) goto L43;
        if (r52 == 3) goto L27;
        throw new I0.f();
    L27:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L28:
        Boolean r12 = L(r6, r7, r03, r9);
        if (kotlin.jvm.internal.l.c(r12, Boolean.FALSE) == true) goto L31;
        return r12;
    L31:
        if (r9 != null) goto L42;
        if (r03.v0() != q.f12657b) goto L40;
        r r92 = g(r03);
        if (r92 == null) goto L38;
        r9 = j(r92);
        goto L42
    L38:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L40:
        throw new IllegalStateException("Searching for active node in inactive hierarchy");
    L42:
        return Boolean.valueOf(l(r6, r7, r8, r9));
    L43:
        if (r9 != null) goto L46;
        r9 = j(r03);
    L46:
        return Boolean.valueOf(l(r6, r7, r8, r9));
    L48:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L50:
        return Boolean.valueOf(i(r8, r6, r7));
    }

    public static final boolean a(r r7, e0 r8) {
        int r02 = r7.v0().ordinal();
        if (r02 == 0) goto L42;
        if (r02 == 1) goto L18;
        if (r02 == 2) goto L42;
        if (r02 != 3) goto L17;
        if (y(r7, r8) == true) goto L44;
        if (r7.u0().f12642a == false) goto L13;
        boolean r72 = ((Boolean) r8.invoke(r7)).booleanValue();
    L14:
        if (r72 == true) goto L44;
        return false;
    L13:
        r72 = false;
    L44:
        return true;
    L17:
        throw new I0.f();
    L18:
        r r03 = n(r7);
        if (r03 == null) goto L40;
        int r6 = r03.v0().ordinal();
        if (r6 == 0) goto L47;
        if (r6 == 1) goto L30;
        if (r6 == 2) goto L47;
        if (r6 == 3) goto L28;
        throw new I0.f();
    L28:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L30:
        if (a(r03, r8) == true) goto L44;
        if (m(r7, r03, 2, r8) == true) goto L44;
        if (r03.u0().f12642a == true) goto L36;
        return false;
    L36:
        if (((Boolean) r8.invoke(r03)).booleanValue() == true) goto L44;
        return false;
    L47:
        return m(r7, r03, 2, r8);
    L40:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L42:
        return y(r7, r8);
    }

    public static final boolean b(C1244d r16, C1244d r17, C1244d r18, int r19) {
        if (c(r19, r18, r16) == false) goto L5;
    L58:
        return false;
    L5:
        if (c(r19, r17, r16) == false) goto L58;
        boolean r6 = C1213b.a(r19, 3);
        float r12 = r18.f12876b;
        float r13 = r18.f12878d;
        float r14 = r18.f12875a;
        float r22 = r18.f12877c;
        float r15 = r16.f12878d;
        float r52 = r16.f12876b;
        float r7 = r16.f12877c;
        float r02 = r16.f12875a;
        if (r6 == false) goto L13;
        if (r02 >= r22) goto L27;
    L57:
        return true;
    L27:
        if (C1213b.a(r19, 3) == true) goto L57;
        if (C1213b.a(r19, 4) == true) goto L57;
        if (C1213b.a(r19, 3) == false) goto L35;
        float r110 = r02 - r17.f12877c;
    L43:
        float r111 = Math.max(0.0f, r110);
        if (C1213b.a(r19, 3) == false) goto L47;
        float r03 = r02 - r14;
    L56:
        if (r111 >= Math.max(1.0f, r03)) goto L58;
    L47:
        if (C1213b.a(r19, 4) == false) goto L50;
        r03 = r22 - r7;
        goto L56
    L50:
        if (C1213b.a(r19, 5) == false) goto L53;
        r03 = r52 - r12;
        goto L56
    L53:
        if (C1213b.a(r19, 6) == false) goto L60;
        r03 = r13 - r15;
        goto L56
    L60:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    L35:
        if (C1213b.a(r19, 4) == false) goto L38;
        r110 = r17.f12875a - r7;
        goto L43
    L38:
        if (C1213b.a(r19, 5) == false) goto L41;
        r110 = r52 - r17.f12878d;
        goto L43
    L41:
        if (C1213b.a(r19, 6) == false) goto L62;
        r110 = r17.f12876b - r15;
        goto L43
    L62:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    L13:
        if (C1213b.a(r19, 4) == false) goto L18;
        if (r7 > r14) goto L57;
    L18:
        if (C1213b.a(r19, 5) == false) goto L23;
        if (r52 < r13) goto L57;
    L23:
        if (C1213b.a(r19, 6) == false) goto L64;
        if (r15 > r12) goto L57;
    L64:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean c(int r32, C1244d r42, C1244d r52) {
        if (C1213b.a(r32, 3) == false) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L15;
        if (r42.f12878d <= r52.f12876b) goto L23;
        if (r42.f12876b >= r52.f12878d) goto L23;
        return true;
    L23:
        return false;
    L15:
        if (C1213b.a(r32, 5) == false) goto L17;
        boolean r33 = true;
    L18:
        if (r33 == false) goto L25;
        if (r42.f12877c <= r52.f12875a) goto L23;
        if (r42.f12875a >= r52.f12877c) goto L23;
        return true;
    L25:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    L17:
        r33 = C1213b.a(r32, 6);
        goto L18
    L5:
        r02 = C1213b.a(r32, 4);
        goto L7
    }

    public static final C1244d d(View r6) {
        int[] r02 = f12626a;
        r6.getLocationInWindow(r02);
        float r22 = r02[0];
        return new C1244d(r22, r02[1], r6.getWidth() + r22, r02[1] + r6.getHeight());
    }

    public static final boolean e(r r42, boolean r52) {
        int r02 = r42.v0().ordinal();
        q r12 = q.f12658c;
        if (r02 == 0) goto L21;
        if (r02 != 1) goto L6;
        r r03 = n(r42);
        if (r03 == null) goto L17;
        boolean r53 = e(r03, r52);
    L18:
        if (r53 == false) goto L20;
        r42.z0(r12);
        A(r42);
    L22:
        return true;
    L20:
        return false;
    L17:
        r53 = true;
        goto L18
    L6:
        if (r02 != 2) goto L8;
        if (r52 == false) goto L23;
        r42.z0(r12);
        A(r42);
        return r52;
    L23:
        return r52;
    L8:
        if (r02 == 3) goto L22;
        throw new I0.f();
    L21:
        r42.z0(r12);
        A(r42);
        goto L22
    }

    public static final void f(r r8, U.d r9) {
        AbstractC1005p r82 = r8.f11168a;
        if (r82.f11180r == false) goto L52;
        U.d r02 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r22 = r82.f11173f;
        if (r22 != null) goto L7;
        AbstractC0124f.b(r02, r82);
    L9:
        if (r02.m() == false) goto L50;
        AbstractC1005p r83 = (AbstractC1005p) r02.o(r02.f6956c - 1);
        if ((r83.f11171d & 1024) == 0) goto L12;
    L13:
        if (r83 == null) goto L9;
        if ((r83.f11170c & 1024) != 0) goto L16;
        r83 = r83.f11173f;
        goto L13
    L16:
        U.d r42 = null;
    L17:
        if (r83 == null) goto L9;
        if ((r83 instanceof r) == true) goto L20;
        if ((r83.f11170c & 1024) == 0) goto L48;
        if ((r83 instanceof AbstractC0132n) == false) goto L48;
        AbstractC1005p r52 = ((AbstractC0132n) r83).f1296t;
        int r6 = 0;
    L34:
        if (r52 == null) goto L46;
        if ((r52.f11170c & 1024) == 0) goto L45;
        r6 = r6 + 1;
        if (r6 != 1) goto L40;
        r83 = r52;
        goto L45
    L40:
        if (r42 != null) goto L42;
        r42 = new U.d(new AbstractC1005p[16]);
    L42:
        if (r83 == null) goto L44;
        r42.b(r83);
        r83 = null;
    L44:
        r42.b(r52);
    L45:
        r52 = r52.f11173f;
        goto L34
    L46:
        if (r6 == 1) goto L17;
    L48:
        r83 = AbstractC0124f.f(r42);
        goto L17
    L20:
        r r84 = (r) r83;
        if (r84.f11180r == false) goto L48;
        if (AbstractC0124f.v(r84).L == true) goto L48;
        if (r84.u0().f12642a == false) goto L28;
        r9.b(r84);
        goto L48
    L28:
        f(r84, r9);
        goto L48
    L12:
        AbstractC0124f.b(r02, r83);
        goto L9
    L50:
        return;
    L7:
        r02.b(r22);
        goto L9
    L52:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final r g(r r8) {
        int r02 = r8.v0().ordinal();
        if (r02 != 0) goto L5;
    L58:
        return r8;
    L5:
        if (r02 != 1) goto L7;
        AbstractC1005p r82 = r8.f11168a;
        if (r82.f11180r == false) goto L57;
        U.d r03 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r42 = r82.f11173f;
        if (r42 != null) goto L18;
        AbstractC0124f.b(r03, r82);
    L20:
        if (r03.m() == false) goto L55;
        AbstractC1005p r83 = (AbstractC1005p) r03.o(r03.f6956c - 1);
        if ((r83.f11171d & 1024) == 0) goto L23;
    L24:
        if (r83 == null) goto L20;
        if ((r83.f11170c & 1024) != 0) goto L27;
        r83 = r83.f11173f;
        goto L24
    L27:
        U.d r43 = null;
    L28:
        if (r83 == null) goto L20;
        if ((r83 instanceof r) == true) goto L31;
        if ((r83.f11170c & 1024) == 0) goto L53;
        if ((r83 instanceof AbstractC0132n) == false) goto L53;
        AbstractC1005p r52 = ((AbstractC0132n) r83).f1296t;
        int r6 = 0;
    L39:
        if (r52 == null) goto L51;
        if ((r52.f11170c & 1024) == 0) goto L50;
        r6 = r6 + 1;
        if (r6 != 1) goto L45;
        r83 = r52;
        goto L50
    L45:
        if (r43 != null) goto L47;
        r43 = new U.d(new AbstractC1005p[16]);
    L47:
        if (r83 == null) goto L49;
        r43.b(r83);
        r83 = null;
    L49:
        r43.b(r52);
    L50:
        r52 = r52.f11173f;
        goto L39
    L51:
        if (r6 == 1) goto L28;
    L53:
        r83 = AbstractC0124f.f(r43);
        goto L28
    L31:
        r r84 = g((r) r83);
        if (r84 == null) goto L53;
        return r84;
    L23:
        AbstractC0124f.b(r03, r83);
        goto L20
    L55:
        return null;
    L18:
        r03.b(r42);
        goto L20
    L57:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L7:
        if (r02 == 2) goto L58;
        if (r02 != 3) goto L12;
        return null;
    L12:
        throw new I0.f();
    }

    public static final r h(U.d r10, C1244d r11, int r12) {
        if (C1213b.a(r12, 3) == false) goto L6;
        C1244d r02 = r11.g(r11.c() + 1, 0.0f);
    L14:
        int r13 = r10.f6956c;
        r r22 = null;
        if (r13 <= 0) goto L36;
        Object[] r102 = r10.f6954a;
        int r32 = 0;
    L17:
        r r42 = (r) r102[r32];
        if (t(r42) == false) goto L34;
        C1244d r52 = j(r42);
        if (r(r12, r52, r11) == false) goto L34;
        if (r(r12, r02, r11) == true) goto L26;
    L33:
        r22 = r42;
        r02 = r52;
        goto L34
    L26:
        if (b(r11, r52, r02, r12) == true) goto L33;
        if (b(r11, r02, r52, r12) == true) goto L34;
        if (s(r12, r11, r52) < s(r12, r11, r02)) goto L33;
    L34:
        r32 = r32 + 1;
        if (r32 < r13) goto L17;
    L36:
        return r22;
    L6:
        if (C1213b.a(r12, 4) == false) goto L9;
        r02 = r11.g(-(r11.c() + 1), 0.0f);
        goto L14
    L9:
        if (C1213b.a(r12, 5) == false) goto L12;
        r02 = r11.g(0.0f, r11.b() + 1);
        goto L14
    L12:
        if (C1213b.a(r12, 6) == false) goto L38;
        r02 = r11.g(0.0f, -(r11.b() + 1));
        goto L14
    L38:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean i(r r52, int r6, B5.c r7) {
        U.d r02 = new U.d(new r[16]);
        f(r52, r02);
        boolean r32 = true;
        if (r02.f6956c > 1) goto L13;
        if (r02.l() == false) goto L7;
        Object r53 = null;
    L8:
        r r54 = (r) r53;
        if (r54 != null) goto L11;
        return false;
    L11:
        return ((Boolean) r7.invoke(r54)).booleanValue();
    L7:
        r53 = r02.f6954a[0];
        goto L8
    L13:
        if (C1213b.a(r6, 7) == false) goto L16;
        r6 = 4;
    L16:
        if (C1213b.a(r6, 4) == false) goto L18;
        boolean r12 = true;
    L19:
        if (r12 == false) goto L22;
        C1244d r55 = j(r52);
        float r33 = r55.f12876b;
        float r56 = r55.f12875a;
        C1244d r13 = new C1244d(r56, r33, r56, r33);
    L27:
        r r57 = h(r02, r13, r6);
        if (r57 != null) goto L30;
        return false;
    L30:
        return ((Boolean) r7.invoke(r57)).booleanValue();
    L22:
        if (C1213b.a(r6, 3) == true) goto L25;
        r32 = C1213b.a(r6, 5);
    L25:
        if (r32 == false) goto L32;
        C1244d r58 = j(r52);
        float r34 = r58.f12878d;
        float r59 = r58.f12877c;
        r13 = new C1244d(r59, r34, r59, r34);
        goto L27
    L32:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    L18:
        r12 = C1213b.a(r6, 6);
        goto L19
    }

    public static final C1244d j(r r22) {
        d0 r23 = r22.f11175m;
        if (r23 == null) goto L6;
        return W.g(r23).m(r23, false);
    L6:
        return C1244d.f12874e;
    }

    public static final boolean k(r r32, e0 r42) {
        int r02 = r32.v0().ordinal();
        if (r02 == 0) goto L27;
        if (r02 != 1) goto L7;
        r r03 = n(r32);
        if (r03 == null) goto L25;
        if (k(r03, r42) == false) goto L21;
        return true;
    L21:
        if (m(r32, r03, 1, r42) == true) goto L32;
        return false;
    L32:
        return true;
    L25:
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    L7:
        if (r02 == 2) goto L27;
        if (r02 != 3) goto L15;
        if (r32.u0().f12642a == false) goto L29;
        return ((Boolean) r42.invoke(r32)).booleanValue();
    L29:
        return z(r32, r42);
    L15:
        throw new I0.f();
    L27:
        return z(r32, r42);
    }

    public static final boolean l(int r7, e0 r8, r r9, C1244d r10) {
        if (H(r7, r8, r9, r10) == false) goto L6;
        return true;
    L6:
        Boolean r72 = (Boolean) G(r9, r7, new m0(r9, r10, r7, r8, 6));
        if (r72 != null) goto L11;
        return false;
    L11:
        return r72.booleanValue();
    }

    public static final boolean m(r r7, r r8, int r9, e0 r10) {
        if (I(r7, r8, r9, r10) == false) goto L6;
        return true;
    L6:
        Boolean r72 = (Boolean) G(r7, r9, new m0(r7, r8, r9, r10, 5));
        if (r72 != null) goto L11;
        return false;
    L11:
        return r72.booleanValue();
    }

    public static final r n(r r8) {
        AbstractC1005p r82 = r8.f11168a;
        boolean r02 = r82.f11180r;
        if (r02 == true) goto L5;
        return null;
    L5:
        if (r02 == false) goto L54;
        U.d r03 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r82.f11173f;
        if (r32 != null) goto L9;
        AbstractC0124f.b(r03, r82);
    L11:
        if (r03.m() == false) goto L52;
        AbstractC1005p r83 = (AbstractC1005p) r03.o(r03.f6956c - 1);
        if ((r83.f11171d & 1024) == 0) goto L14;
    L15:
        if (r83 == null) goto L11;
        if ((r83.f11170c & 1024) != 0) goto L18;
        r83 = r83.f11173f;
        goto L15
    L18:
        U.d r42 = null;
    L19:
        if (r83 == null) goto L11;
        if ((r83 instanceof r) == true) goto L22;
        if ((r83.f11170c & 1024) == 0) goto L50;
        if ((r83 instanceof AbstractC0132n) == false) goto L50;
        AbstractC1005p r52 = ((AbstractC0132n) r83).f1296t;
        int r6 = 0;
    L36:
        if (r52 == null) goto L48;
        if ((r52.f11170c & 1024) == 0) goto L47;
        r6 = r6 + 1;
        if (r6 != 1) goto L42;
        r83 = r52;
        goto L47
    L42:
        if (r42 != null) goto L44;
        r42 = new U.d(new AbstractC1005p[16]);
    L44:
        if (r83 == null) goto L46;
        r42.b(r83);
        r83 = null;
    L46:
        r42.b(r52);
    L47:
        r52 = r52.f11173f;
        goto L36
    L48:
        if (r6 == 1) goto L19;
    L50:
        r83 = AbstractC0124f.f(r42);
        goto L19
    L22:
        r r84 = (r) r83;
        if (r84.f11168a.f11180r == false) goto L50;
        int r53 = r84.v0().ordinal();
        if (r53 == 0) goto L30;
        if (r53 == 1) goto L30;
        if (r53 != 2) goto L50;
    L30:
        return r84;
    L14:
        AbstractC0124f.b(r03, r83);
        goto L11
    L52:
        return null;
    L9:
        r03.b(r32);
        goto L11
    L54:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final q o(InterfaceC1214c r10) {
        AbstractC1005p r102 = (AbstractC1005p) r10;
        AbstractC1005p r02 = r102.f11168a;
        U.d r22 = null;
    L3:
        int r6 = 0;
        if (r02 == null) goto L33;
        if ((r02 instanceof r) == true) goto L7;
        if ((r02.f11170c & 1024) == 0) goto L32;
        if ((r02 instanceof AbstractC0132n) == false) goto L32;
        AbstractC1005p r42 = ((AbstractC0132n) r02).f1296t;
    L18:
        if (r42 == null) goto L30;
        if ((r42.f11170c & 1024) == 0) goto L29;
        r6 = r6 + 1;
        if (r6 != 1) goto L24;
        r02 = r42;
        goto L29
    L24:
        if (r22 != null) goto L26;
        r22 = new U.d(new AbstractC1005p[16]);
    L26:
        if (r02 == null) goto L28;
        r22.b(r02);
        r02 = null;
    L28:
        r22.b(r42);
    L29:
        r42 = r42.f11173f;
        goto L18
    L30:
        if (r6 == 1) goto L3;
    L32:
        r02 = AbstractC0124f.f(r22);
        goto L3
    L7:
        q r03 = ((r) r02).v0();
        int r52 = r03.ordinal();
        if (r52 == 0) goto L12;
        if (r52 == 1) goto L12;
        if (r52 != 2) goto L32;
    L12:
        return r03;
    L33:
        AbstractC1005p r103 = r102.f11168a;
        if (r103.f11180r == false) goto L81;
        U.d r04 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r23 = r103.f11173f;
        if (r23 != null) goto L38;
        AbstractC0124f.b(r04, r103);
    L40:
        if (r04.m() == false) goto L79;
        AbstractC1005p r104 = (AbstractC1005p) r04.o(r04.f6956c - 1);
        if ((r104.f11171d & 1024) == 0) goto L43;
    L44:
        if (r104 == null) goto L40;
        if ((r104.f11170c & 1024) != 0) goto L47;
        r104 = r104.f11173f;
        goto L44
    L47:
        U.d r24 = null;
    L48:
        if (r104 == null) goto L40;
        if ((r104 instanceof r) == true) goto L51;
        if ((r104.f11170c & 1024) == 0) goto L76;
        if ((r104 instanceof AbstractC0132n) == false) goto L76;
        AbstractC1005p r7 = ((AbstractC0132n) r104).f1296t;
        int r8 = 0;
    L62:
        if (r7 == null) goto L74;
        if ((r7.f11170c & 1024) == 0) goto L73;
        r8 = r8 + 1;
        if (r8 != 1) goto L68;
        r104 = r7;
        goto L73
    L68:
        if (r24 != null) goto L70;
        r24 = new U.d(new AbstractC1005p[16]);
    L70:
        if (r104 == null) goto L72;
        r24.b(r104);
        r104 = null;
    L72:
        r24.b(r7);
    L73:
        r7 = r7.f11173f;
        goto L62
    L74:
        if (r8 == 1) goto L48;
    L76:
        r104 = AbstractC0124f.f(r24);
        goto L48
    L51:
        q r105 = ((r) r104).v0();
        int r72 = r105.ordinal();
        if (r72 == 0) goto L56;
        if (r72 == 1) goto L56;
        if (r72 != 2) goto L76;
    L56:
        return r105;
    L43:
        AbstractC0124f.b(r04, r104);
        goto L40
    L79:
        return q.f12658c;
    L38:
        r04.b(r23);
        goto L40
    L81:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final void p(r r22) {
        AbstractC0124f.s(r22, new s(r22, 0));
        int r02 = r22.v0().ordinal();
        if (r02 != 1) goto L5;
    L7:
        r22.z0(q.f12656a);
        return;
    L5:
        if (r02 == 3) goto L7;
    }

    public static final void q(r r22) {
        C1216e r02 = ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(r22)).getFocusOwner()).g;
        r02.b(r02.f12629c, r22);
    }

    public static final boolean r(int r52, C1244d r6, C1244d r7) {
        boolean r02 = C1213b.a(r52, 3);
        float r12 = r6.f12875a;
        float r22 = r6.f12877c;
        if (r02 == false) goto L12;
        float r53 = r7.f12877c;
        float r62 = r7.f12875a;
        if (r53 > r22) goto L9;
        if (r62 >= r22) goto L9;
        return false;
    L9:
        if (r62 > r12) goto L42;
        return false;
    L42:
        return true;
    L12:
        if (C1213b.a(r52, 4) == false) goto L20;
        float r54 = r7.f12875a;
        float r63 = r7.f12877c;
        if (r54 < r12) goto L18;
        if (r63 <= r12) goto L18;
        return false;
    L18:
        if (r63 < r22) goto L42;
        return false;
    L20:
        boolean r03 = C1213b.a(r52, 5);
        float r13 = r6.f12876b;
        float r64 = r6.f12878d;
        if (r03 == false) goto L30;
        float r55 = r7.f12878d;
        float r72 = r7.f12876b;
        if (r55 > r64) goto L27;
        if (r72 >= r64) goto L27;
        return false;
    L27:
        if (r72 > r13) goto L42;
        return false;
    L30:
        if (C1213b.a(r52, 6) == false) goto L40;
        float r56 = r7.f12876b;
        float r73 = r7.f12878d;
        if (r56 < r13) goto L36;
        if (r73 <= r13) goto L36;
        return false;
    L36:
        if (r73 < r64) goto L42;
        return false;
    L40:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final long s(int r10, C1244d r11, C1244d r12) {
        boolean r13 = C1213b.a(r10, 3);
        float r22 = r12.f12876b;
        float r32 = r12.f12875a;
        if (r13 == false) goto L7;
        float r14 = r11.f12875a;
        float r8 = r12.f12877c;
    L5:
        float r15 = r14 - r8;
    L15:
        long r82 = (long) Math.abs(Math.max(0.0f, r15));
        boolean r16 = true;
        if (C1213b.a(r10, 3) == false) goto L18;
        boolean r02 = true;
    L20:
        if (r02 == false) goto L24;
        float r03 = 2;
        float r102 = (r11.b() / r03) + r11.f12876b;
        float r112 = (r12.b() / r03) + r22;
    L29:
        long r103 = (long) Math.abs(r102 - r112);
        return (r103 * r103) + ((13 * r82) * r82);
    L24:
        if (C1213b.a(r10, 5) == true) goto L27;
        r16 = C1213b.a(r10, 6);
    L27:
        if (r16 == false) goto L32;
        float r04 = 2;
        r102 = (r11.c() / r04) + r11.f12875a;
        r112 = (r12.c() / r04) + r32;
        goto L29
    L32:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    L18:
        r02 = C1213b.a(r10, 4);
        goto L20
    L7:
        if (C1213b.a(r10, 4) == false) goto L10;
        r15 = r32 - r11.f12877c;
        goto L15
    L10:
        if (C1213b.a(r10, 5) == false) goto L13;
        r14 = r11.f12876b;
        r8 = r12.f12878d;
        goto L5
    L13:
        if (C1213b.a(r10, 6) == false) goto L34;
        r15 = r22 - r11.f12878d;
        goto L15
    L34:
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean t(r r22) {
        d0 r02 = r22.f11175m;
        if (r02 == null) goto L15;
        F r03 = r02.f1242q;
        if (r03 == null) goto L15;
        if (r03.F() != true) goto L15;
        d0 r23 = r22.f11175m;
        if (r23 == null) goto L15;
        F r24 = r23.f1242q;
        if (r24 == null) goto L15;
        if (r24.E() != true) goto L15;
        return true;
    L15:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [B5.c, java.lang.Object] */
    public static final int u(r r6, int r7) {
        int r02 = r6.v0().ordinal();
        int r12 = 1;
        if (r02 != 0) goto L5;
        return 1;
    L5:
        if (r02 == 1) goto L12;
        if (r02 == 2) goto L40;
        if (r02 != 3) goto L10;
        return 1;
    L10:
        throw new I0.f();
    L40:
        return 2;
    L12:
        r r03 = n(r6);
        if (r03 == null) goto L36;
        int r04 = u(r03, r7);
        if (r04 != 1) goto L17;
        r04 = 0;
    L17:
        if (r04 != 0) goto L43;
        if (r6.f12660s == true) goto L41;
        r6.f12660s = true;
        n r72 = (n) r6.u0().f12650k.invoke(new C1213b(r7));     // Catch: Throwable -> L31
        if (r72 != n.f12652b) goto L24;
    L30:
        r6.f12660s = false;
        return r12;
    L24:
        if (r72 != n.f12653c) goto L26;
        r6.f12660s = false;
        goto L40
    L26:
        if (r72.a(C1219h.f12639e) == false) goto L29;
        r12 = 3;
        goto L30
    L29:
        r12 = 4;
    L31:
        th = move-exception;
        r6.f12660s = false;
        throw th;
    L41:
        return 1;
    L43:
        return r04;
    L36:
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [B5.c, java.lang.Object] */
    public static final int v(r r42, int r52) {
        if (r42.f12661t == true) goto L21;
        r42.f12661t = true;
        n r53 = (n) r42.u0().j.invoke(new C1213b(r52));     // Catch: Throwable -> L18
        if (r53 != n.f12652b) goto L8;
        r42.f12661t = false;
        goto L21
    L8:
        if (r53 != n.f12653c) goto L11;
        r42.f12661t = false;
        return 2;
    L11:
        if (r53.a(C1219h.f12639e) == false) goto L14;
        int r54 = 3;
    L15:
        r42.f12661t = false;
        return r54;
    L14:
        r54 = 4;
    L18:
        th = move-exception;
        r42.f12661t = false;
        throw th;
    L21:
        return 1;
    }

    public static final int w(r r11, int r12) {
        int r02 = r11.v0().ordinal();
        if (r02 == 0) goto L80;
        if (r02 != 1) goto L6;
        r r112 = n(r11);
        if (r112 == null) goto L79;
        return u(r112, r12);
    L79:
        throw new IllegalArgumentException("ActiveParent with no focused child");
    L6:
        if (r02 == 2) goto L80;
        if (r02 != 3) goto L73;
        AbstractC1005p r03 = r11.f11168a;
        if (r03.f11180r == false) goto L71;
        AbstractC1005p r04 = r03.f11172e;
        F r113 = AbstractC0124f.v(r11);
    L12:
        AbstractC1005p r52 = null;
        if (r113 == null) goto L51;
        if ((((AbstractC1005p) r113.f1052B.f1205f).f11171d & 1024) == 0) goto L45;
    L16:
        if (r04 == null) goto L45;
        if ((r04.f11170c & 1024) == 0) goto L44;
        AbstractC1005p r6 = r04;
        U.d r7 = null;
    L20:
        if (r6 == null) goto L44;
        if ((r6 instanceof r) == true) goto L23;
        if ((r6.f11170c & 1024) == 0) goto L43;
        if ((r6 instanceof AbstractC0132n) == false) goto L43;
        AbstractC1005p r8 = ((AbstractC0132n) r6).f1296t;
        int r9 = 0;
    L29:
        if (r8 == null) goto L41;
        if ((r8.f11170c & 1024) == 0) goto L40;
        r9 = r9 + 1;
        if (r9 != 1) goto L35;
        r6 = r8;
        goto L40
    L35:
        if (r7 != null) goto L37;
        r7 = new U.d(new AbstractC1005p[16]);
    L37:
        if (r6 == null) goto L39;
        r7.b(r6);
        r6 = null;
    L39:
        r7.b(r8);
    L40:
        r8 = r8.f11173f;
        goto L29
    L41:
        if (r9 == 1) goto L20;
    L43:
        r6 = AbstractC0124f.f(r7);
        goto L20
    L23:
        r52 = r6;
    L44:
        r04 = r04.f11172e;
    L45:
        r113 = r113.s();
        if (r113 == null) goto L50;
        Y r05 = r113.f1052B;
        if (r05 == null) goto L50;
        r04 = (r0) r05.f1204e;
    L50:
        r04 = null;
    L51:
        r r53 = (r) r52;
        if (r53 != null) goto L54;
        return 1;
    L54:
        int r114 = r53.v0().ordinal();
        if (r114 == 0) goto L69;
        if (r114 == 1) goto L105;
        if (r114 == 2) goto L102;
        if (r114 != 3) goto L66;
        int r115 = w(r53, r12);
        if (r115 != 1) goto L62;
        int r22 = 0;
    L63:
        if (r22 == 0) goto L104;
        return r22;
    L104:
        return v(r53, r12);
    L62:
        r22 = r115;
        goto L63
    L66:
        throw new I0.f();
    L102:
        return 2;
    L105:
        return w(r53, r12);
    L69:
        return v(r53, r12);
    L71:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L73:
        throw new I0.f();
    L80:
        return 1;
    }

    public static final boolean x(r r10) {
        int r02 = r10.v0().ordinal();
        boolean r12 = true;
        if (r02 != 0) goto L5;
    L74:
        if (r12 == false) goto L76;
        A(r10);
    L76:
        return r12;
    L5:
        if (r02 != 1) goto L7;
        r r03 = n(r10);
        if (r03 == null) goto L71;
        boolean r04 = e(r03, false);
    L72:
        if (r04 == true) goto L73;
    L63:
        r12 = false;
        goto L74
    L73:
        p(r10);
        goto L74
    L71:
        r04 = true;
        goto L72
    L7:
        if (r02 == 2) goto L74;
        if (r02 != 3) goto L67;
        AbstractC1005p r05 = r10.f11168a;
        if (r05.f11180r == false) goto L65;
        AbstractC1005p r06 = r05.f11172e;
        F r32 = AbstractC0124f.v(r10);
    L14:
        if (r32 == null) goto L52;
        if ((((AbstractC1005p) r32.f1052B.f1205f).f11171d & 1024) == 0) goto L46;
    L17:
        if (r06 == null) goto L46;
        if ((r06.f11170c & 1024) == 0) goto L45;
        AbstractC1005p r52 = r06;
        U.d r6 = null;
    L21:
        if (r52 == null) goto L45;
        if ((r52 instanceof r) == true) goto L53;
        if ((r52.f11170c & 1024) == 0) goto L44;
        if ((r52 instanceof AbstractC0132n) == false) goto L44;
        AbstractC1005p r7 = ((AbstractC0132n) r52).f1296t;
        int r8 = 0;
    L30:
        if (r7 == null) goto L42;
        if ((r7.f11170c & 1024) == 0) goto L41;
        r8 = r8 + 1;
        if (r8 != 1) goto L36;
        r52 = r7;
        goto L41
    L36:
        if (r6 != null) goto L38;
        r6 = new U.d(new AbstractC1005p[16]);
    L38:
        if (r52 == null) goto L40;
        r6.b(r52);
        r52 = null;
    L40:
        r6.b(r7);
    L41:
        r7 = r7.f11173f;
        goto L30
    L42:
        if (r8 == 1) goto L21;
    L44:
        r52 = AbstractC0124f.f(r6);
    L53:
        r r53 = (r) r52;
        if (r53 == null) goto L61;
        q r07 = r53.v0();
        r12 = D(r53, r10);
        if (r12 == false) goto L74;
        if (r07 == r53.v0()) goto L74;
        A(r53);
        goto L74
    L61:
        if (((Boolean) ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(r10)).getFocusOwner()).f9062a.invoke(null, null)).booleanValue() == false) goto L63;
        p(r10);
    L45:
        r06 = r06.f11172e;
    L46:
        r32 = r32.s();
        if (r32 == null) goto L51;
        Y r08 = r32.f1052B;
        if (r08 == null) goto L51;
        r06 = (r0) r08.f1204e;
    L51:
        r06 = null;
        goto L14
    L52:
        r52 = null;
        goto L53
    L65:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L67:
        throw new I0.f();
    }

    public static final boolean y(r r11, e0 r12) {
        Object[] r13 = new r[16];
        AbstractC1005p r112 = r11.f11168a;
        if (r112.f11180r == false) goto L58;
        U.d r22 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r112.f11173f;
        if (r32 != null) goto L8;
        AbstractC0124f.b(r22, r112);
    L7:
        int r113 = 0;
    L10:
        if (r22.m() == false) goto L46;
        AbstractC1005p r33 = (AbstractC1005p) r22.o(r22.f6956c - 1);
        if ((r33.f11171d & 1024) == 0) goto L13;
    L14:
        if (r33 == null) goto L10;
        if ((r33.f11170c & 1024) != 0) goto L17;
        r33 = r33.f11173f;
        goto L14
    L17:
        U.d r7 = null;
    L18:
        if (r33 == null) goto L10;
        if ((r33 instanceof r) == true) goto L21;
        if ((r33.f11170c & 1024) == 0) goto L44;
        if ((r33 instanceof AbstractC0132n) == false) goto L44;
        AbstractC1005p r8 = ((AbstractC0132n) r33).f1296t;
        int r9 = 0;
    L30:
        if (r8 == null) goto L42;
        if ((r8.f11170c & 1024) == 0) goto L41;
        r9 = r9 + 1;
        if (r9 != 1) goto L36;
        r33 = r8;
        goto L41
    L36:
        if (r7 != null) goto L38;
        r7 = new U.d(new AbstractC1005p[16]);
    L38:
        if (r33 == null) goto L40;
        r7.b(r33);
        r33 = null;
    L40:
        r7.b(r8);
    L41:
        r8 = r8.f11173f;
        goto L30
    L42:
        if (r9 == 1) goto L18;
    L44:
        r33 = AbstractC0124f.f(r7);
        goto L18
    L21:
        r r34 = (r) r33;
        int r82 = r113 + 1;
        if (r13.length >= r82) goto L24;
        r13 = Arrays.copyOf(r13, Math.max(r82, r13.length * 2));
        kotlin.jvm.internal.l.f(r13, "copyOf(this, newSize)");
    L24:
        r13[r113] = r34;
        r113 = r82;
        goto L44
    L13:
        AbstractC0124f.b(r22, r33);
        goto L10
    L46:
        t r02 = t.f12665a;
        kotlin.jvm.internal.l.g(r13, "<this>");
        Arrays.sort(r13, 0, r113, r02);
        if (r113 <= 0) goto L56;
        int r114 = r113 - 1;
    L49:
        r r03 = (r) r13[r114];
        if (t(r03) == true) goto L52;
    L54:
        r114 = r114 - 1;
        if (r114 >= 0) goto L49;
    L52:
        if (a(r03, r12) == false) goto L54;
        return true;
    L56:
        return false;
    L8:
        r22.b(r32);
        goto L7
    L58:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final boolean z(r r11, e0 r12) {
        Object[] r13 = new r[16];
        AbstractC1005p r112 = r11.f11168a;
        if (r112.f11180r == false) goto L58;
        U.d r22 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r112.f11173f;
        if (r32 != null) goto L8;
        AbstractC0124f.b(r22, r112);
    L7:
        int r113 = 0;
    L10:
        if (r22.m() == false) goto L46;
        AbstractC1005p r33 = (AbstractC1005p) r22.o(r22.f6956c - 1);
        if ((r33.f11171d & 1024) == 0) goto L13;
    L14:
        if (r33 == null) goto L10;
        if ((r33.f11170c & 1024) != 0) goto L17;
        r33 = r33.f11173f;
        goto L14
    L17:
        U.d r7 = null;
    L18:
        if (r33 == null) goto L10;
        if ((r33 instanceof r) == true) goto L21;
        if ((r33.f11170c & 1024) == 0) goto L44;
        if ((r33 instanceof AbstractC0132n) == false) goto L44;
        AbstractC1005p r8 = ((AbstractC0132n) r33).f1296t;
        int r9 = 0;
    L30:
        if (r8 == null) goto L42;
        if ((r8.f11170c & 1024) == 0) goto L41;
        r9 = r9 + 1;
        if (r9 != 1) goto L36;
        r33 = r8;
        goto L41
    L36:
        if (r7 != null) goto L38;
        r7 = new U.d(new AbstractC1005p[16]);
    L38:
        if (r33 == null) goto L40;
        r7.b(r33);
        r33 = null;
    L40:
        r7.b(r8);
    L41:
        r8 = r8.f11173f;
        goto L30
    L42:
        if (r9 == 1) goto L18;
    L44:
        r33 = AbstractC0124f.f(r7);
        goto L18
    L21:
        r r34 = (r) r33;
        int r82 = r113 + 1;
        if (r13.length >= r82) goto L24;
        r13 = Arrays.copyOf(r13, Math.max(r82, r13.length * 2));
        kotlin.jvm.internal.l.f(r13, "copyOf(this, newSize)");
    L24:
        r13[r113] = r34;
        r113 = r82;
        goto L44
    L13:
        AbstractC0124f.b(r22, r33);
        goto L10
    L46:
        t r02 = t.f12665a;
        kotlin.jvm.internal.l.g(r13, "<this>");
        Arrays.sort(r13, 0, r113, r02);
        if (r113 <= 0) goto L56;
        int r03 = 0;
    L49:
        r r23 = (r) r13[r03];
        if (t(r23) == true) goto L52;
    L54:
        r03 = r03 + 1;
        if (r03 < r113) goto L49;
        return false;
    L52:
        if (k(r23, r12) == false) goto L54;
        return true;
    L56:
        return false;
    L8:
        r22.b(r32);
        goto L7
    L58:
        throw new IllegalStateException("visitChildren called on an unattached node");
    }
}
