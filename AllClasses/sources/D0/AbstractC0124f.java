package D0;

import B0.C0062l;
import B0.InterfaceC0063m;
import S.AbstractC0477j0;
import S.C0464d;
import android.view.View;
import e0.AbstractC0990a;
import e0.AbstractC1005p;
import java.util.ArrayList;
import java.util.List;
import u.AbstractC1756i;
import x0.C1921j;

/* renamed from: D0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0124f {

    /* renamed from: a, reason: collision with root package name */
    public static final C0122d f1267a = null;

    static {
        f1267a = new C0122d(0);
    }

    public static final long a(float r42, boolean r52) {
        long r02 = Float.floatToIntBits(r42);
        if (r52 == false) goto L5;
        long r43 = 1;
    L7:
        return (r43 & 4294967295L) | (r02 << 32);
    L5:
        r43 = 0;
        goto L7
    }

    public static final void b(U.d r22, AbstractC1005p r32) {
        U.d r33 = v(r32).w();
        int r02 = r33.f6956c;
        if (r02 <= 0) goto L7;
        int r03 = r02 - 1;
        Object[] r34 = r33.f6954a;
    L5:
        r22.b((AbstractC1005p) ((F) r34[r03]).f1052B.f1205f);
        r03 = r03 - 1;
        if (r03 >= 0) goto L5;
        return;
    }

    public static final int c(Q r42, C0062l r52) {
        Q r02 = r42.i0();
        if (r02 != null) goto L5;
        D5.b.P("Child of " + r42 + " cannot be null when calculating alignment line");
        throw null;
    L5:
        if (r42.m0().p().containsKey(r52) == false) goto L9;
        Integer r43 = (Integer) r42.m0().p().get(r52);
        if (r43 != null) goto L20;
        return Integer.MIN_VALUE;
    L20:
        return r43.intValue();
    L9:
        int r12 = r02.V(r52);
        if (r12 == Integer.MIN_VALUE) goto L22;
        r02.f1172l = true;
        r42.f1173m = true;
        r42.q0();
        r02.f1172l = false;
        r42.f1173m = false;
        if ((r52 instanceof C0062l) == false) goto L16;
        long r44 = r02.o0() & 4294967295L;
    L21:
        return r12 + ((int) r44);
    L16:
        r44 = r02.o0() >> 32;
        goto L21
    L22:
        return Integer.MIN_VALUE;
    }

    public static final boolean d(C0121c r12) {
        r0 r13 = (r0) v(r12).f1052B.f1204e;
        kotlin.jvm.internal.l.e(r13, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return r13.f1307s;
    }

    public static final AbstractC1005p e(InterfaceC0131m r32, int r42) {
        AbstractC1005p r33 = ((AbstractC1005p) r32).f11168a.f11173f;
        if (r33 != null) goto L6;
        return null;
    L6:
        if ((r33.f11171d & r42) == 0) goto L21;
    L8:
        if (r33 == null) goto L22;
        int r12 = r33.f11170c;
        if ((r12 & 2) != 0) goto L23;
        if ((r12 & r42) != 0) goto L16;
        r33 = r33.f11173f;
        goto L8
    L16:
        return r33;
    L23:
        return null;
    L22:
        return null;
    L21:
        return null;
    }

    public static final AbstractC1005p f(U.d r12) {
        if (r12 != null) goto L4;
    L7:
        return null;
    L4:
        if (r12.l() == true) goto L7;
        return (AbstractC1005p) r12.o(r12.f6956c - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0142y g(AbstractC1005p r22) {
        if ((r22.f11170c & 2) != 0) goto L5;
    L22:
        return null;
    L5:
        if ((r22 instanceof InterfaceC0142y) == false) goto L9;
        return (InterfaceC0142y) r22;
    L9:
        if ((r22 instanceof AbstractC0132n) == false) goto L22;
        AbstractC1005p r23 = ((AbstractC0132n) r22).f1296t;
    L11:
        if (r23 == 0) goto L22;
        if ((r23 instanceof InterfaceC0142y) == true) goto L15;
        if ((r23 instanceof AbstractC0132n) == false) goto L21;
        if ((r23.f11170c & 2) == 0) goto L21;
        r23 = ((AbstractC0132n) r23).f1296t;
    L21:
        r23 = r23.f11173f;
        goto L11
    L15:
        return (InterfaceC0142y) r23;
    }

    public static final int h(long r52, long r7) {
        boolean r32 = false;
        if (((int) (r52 & 4294967295L)) == 0) goto L5;
        boolean r22 = true;
    L7:
        if (((int) (4294967295L & r7)) == 0) goto L9;
        r32 = true;
    L9:
        if (r22 == r32) goto L14;
        if (r22 == false) goto L15;
        return -1;
    L15:
        return 1;
    L14:
        return (int) Math.signum(Float.intBitsToFloat((int) (r52 >> 32)) - Float.intBitsToFloat((int) (r7 >> 32)));
    L5:
        r22 = false;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(InterfaceC0130l r12, AbstractC0477j0 r22) {
        if (((AbstractC1005p) r12).f11168a.f11180r == false) goto L6;
        a0.d r13 = (a0.d) v(r12).f1082z;
        r13.getClass();
        return C0464d.N(r13, r22);
    L6:
        D5.b.P("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        throw null;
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
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final t0 j(InterfaceC0131m r9, Object r10) {
        AbstractC1005p r02 = ((AbstractC1005p) r9).f11168a;
        if (r02.f11180r == false) goto L49;
        AbstractC1005p r03 = r02.f11172e;
        F r92 = v(r9);
    L6:
        if (r92 == null) goto L47;
        if ((((AbstractC1005p) r92.f1052B.f1205f).f11171d & 262144) == 0) goto L41;
    L9:
        if (r03 == null) goto L41;
        if ((r03.f11170c & 262144) == 0) goto L40;
        AbstractC0132n r22 = r03;
        ?? r42 = 0;
    L13:
        if (r22 == 0) goto L40;
        if ((r22 instanceof t0) == true) goto L16;
        if ((r22.f11170c & 262144) == 0) goto L39;
        if ((r22 instanceof AbstractC0132n) == false) goto L39;
        AbstractC1005p r52 = r22.f1296t;
        int r6 = 0;
        r22 = r22;
        r42 = r42;
    L25:
        if (r52 == null) goto L37;
        if ((r52.f11170c & 262144) == 0) goto L36;
        r6 = r6 + 1;
        r42 = r42;
        if (r6 != 1) goto L31;
        r22 = r52;
        goto L36
    L31:
        if (r42 != 0) goto L33;
        r42 = new U.d(new AbstractC1005p[16]);
    L33:
        if (r22 == 0) goto L35;
        r42.b(r22);
        r22 = 0;
    L35:
        r42.b(r52);
    L36:
        r52 = r52.f11173f;
        r22 = r22;
        r42 = r42;
        goto L25
    L37:
        if (r6 == 1) goto L13;
    L39:
        r22 = f(r42);
        goto L13
    L16:
        t0 r23 = (t0) r22;
        if (r10.equals(r23.o()) == false) goto L39;
        return r23;
    L40:
        r03 = r03.f11172e;
    L41:
        r92 = r92.s();
        if (r92 == null) goto L46;
        Y r04 = r92.f1052B;
        if (r04 == null) goto L46;
        r03 = (r0) r04.f1204e;
    L46:
        r03 = null;
        goto L6
    L47:
        return null;
    L49:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [D0.m, D0.t0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final t0 k(t0 r10) {
        AbstractC1005p r02 = ((AbstractC1005p) r10).f11168a;
        if (r02.f11180r == false) goto L51;
        AbstractC1005p r03 = r02.f11172e;
        F r12 = v(r10);
    L6:
        if (r12 == null) goto L49;
        if ((((AbstractC1005p) r12.f1052B.f1205f).f11171d & 262144) == 0) goto L43;
    L9:
        if (r03 == null) goto L43;
        if ((r03.f11170c & 262144) == 0) goto L42;
        AbstractC0132n r32 = r03;
        ?? r52 = 0;
    L13:
        if (r32 == 0) goto L42;
        if ((r32 instanceof t0) == true) goto L16;
        if ((r32.f11170c & 262144) == 0) goto L41;
        if ((r32 instanceof AbstractC0132n) == false) goto L41;
        AbstractC1005p r6 = r32.f1296t;
        int r7 = 0;
        r32 = r32;
        r52 = r52;
    L27:
        if (r6 == null) goto L39;
        if ((r6.f11170c & 262144) == 0) goto L38;
        r7 = r7 + 1;
        r52 = r52;
        if (r7 != 1) goto L33;
        r32 = r6;
        goto L38
    L33:
        if (r52 != 0) goto L35;
        r52 = new U.d(new AbstractC1005p[16]);
    L35:
        if (r32 == 0) goto L37;
        r52.b(r32);
        r32 = 0;
    L37:
        r52.b(r6);
    L38:
        r6 = r6.f11173f;
        r32 = r32;
        r52 = r52;
        goto L27
    L39:
        if (r7 == 1) goto L13;
    L41:
        r32 = f(r52);
        goto L13
    L16:
        t0 r33 = (t0) r32;
        if (kotlin.jvm.internal.l.c(r10.o(), r33.o()) == false) goto L41;
        if (AbstractC0990a.a(r10, r33) == false) goto L41;
        return r33;
    L42:
        r03 = r03.f11172e;
    L43:
        r12 = r12.s();
        if (r12 == null) goto L48;
        Y r04 = r12.f1052B;
        if (r04 == null) goto L48;
        r03 = (r0) r04.f1204e;
    L48:
        r03 = null;
        goto L6
    L49:
        return null;
    L51:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    public static final ArrayList l(InterfaceC0063m r52) {
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        F r53 = ((Q) r52).l0();
        boolean r02 = q(r53);
        U.a r54 = (U.a) r53.p();
        U.d r22 = r54.f6948a;
        ArrayList r12 = new ArrayList(r22.f6956c);
        int r23 = r22.f6956c;
        int r32 = 0;
    L3:
        if (r32 >= r23) goto L9;
        F r42 = (F) r54.get(r32);
        if (r02 == false) goto L7;
        List r43 = r42.l();
    L8:
        r12.add(r43);
        r32 = r32 + 1;
        goto L3
    L7:
        r43 = r42.m();
        goto L8
    L9:
        return r12;
    }

    public static final int m(int[] r32) {
        return Math.min(r32[2] - r32[0], r32[3] - r32[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(InterfaceC0133o r12) {
        if (((AbstractC1005p) r12).f11168a.f11180r == false) goto L6;
        t(r12, 1).J0();
        return;
    }

    public static final void o(InterfaceC0142y r02) {
        v(r02).B();
    }

    public static final void p(q0 r02) {
        v(r02).C();
    }

    public static final boolean q(F r32) {
        int r02 = AbstractC1756i.e(r32.f1053C.f1148c);
        if (r02 != 0) goto L5;
    L19:
        return false;
    L5:
        if (r02 != 1) goto L7;
        return true;
    L7:
        if (r02 == 2) goto L19;
        if (r02 != 3) goto L11;
        return true;
    L11:
        if (r02 != 4) goto L18;
        F r33 = r32.s();
        if (r33 == null) goto L16;
        return q(r33);
    L16:
        throw new IllegalArgumentException("no parent for idle node");
    L18:
        throw new I0.f();
    }

    public static final boolean r(F r12) {
        if (r12.f1064c == null) goto L12;
        F r02 = r12.s();
        if (r02 == null) goto L7;
        F r03 = r02.f1064c;
    L8:
        if (r03 != null) goto L10;
    L11:
        return true;
    L10:
        if (r12.f1053C.f1147b == false) goto L12;
    L7:
        r03 = null;
    L12:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(AbstractC1005p r22, B5.a r32) {
        g0 r02 = r22.f11174l;
        if (r02 != null) goto L5;
        r02 = new g0((f0) r22);
        r22.f11174l = r02;
    L5:
        ((E0.B) w(r22)).getSnapshotObserver().a(r02, C0123e.f1256f, r32);
    }

    public static final d0 t(InterfaceC0131m r22, int r32) {
        d0 r02 = ((AbstractC1005p) r22).f11168a.f11175m;
        kotlin.jvm.internal.l.d(r02);
        if (r02.D0() == r22) goto L6;
        return r02;
    L6:
        if (e0.h(r32) == false) goto L9;
        d0 r03 = r02.f1243r;
        kotlin.jvm.internal.l.d(r03);
        return r03;
    L9:
        return r02;
    }

    public static final d0 u(InterfaceC0131m r22) {
        if (((AbstractC1005p) r22).f11168a.f11180r == false) goto L9;
        d0 r23 = t(r22, 2);
        if (r23.D0().f11180r == false) goto L7;
        return r23;
    L7:
        D5.b.P("LayoutCoordinates is not attached.");
        throw null;
    L9:
        D5.b.P("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        throw null;
    }

    public static final F v(InterfaceC0131m r02) {
        d0 r03 = ((AbstractC1005p) r02).f11168a.f11175m;
        if (r03 != null) goto L5;
        D5.b.Q("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    L5:
        return r03.f1242q;
    }

    public static final j0 w(InterfaceC0131m r02) {
        E0.B r03 = v(r02).f1070n;
        if (r03 == null) goto L5;
        return r03;
    L5:
        D5.b.Q("This node does not have an owner.");
        throw null;
    }

    public static final View x(InterfaceC0131m r12) {
        if (((AbstractC1005p) r12).f11168a.f11180r == true) goto L5;
        D5.b.P("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    L5:
        return (View) I.a(v(r12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [B5.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void y(C1921j r11, B5.c r12) {
        AbstractC1005p r02 = r11.f11168a;
        if (r02.f11180r == false) goto L57;
        AbstractC1005p r03 = r02.f11172e;
        F r13 = v(r11);
    L5:
        if (r13 == null) goto L55;
        if ((((AbstractC1005p) r13.f1052B.f1205f).f11171d & 262144) == 0) goto L49;
    L8:
        if (r03 == null) goto L49;
        if ((r03.f11170c & 262144) == 0) goto L48;
        AbstractC0132n r22 = r03;
        ?? r52 = 0;
    L12:
        if (r22 == 0) goto L48;
        boolean r7 = true;
        if ((r22 instanceof t0) == true) goto L15;
        if ((r22.f11170c & 262144) == 0) goto L25;
        boolean r6 = true;
    L26:
        if (r6 == false) goto L47;
        if ((r22 instanceof AbstractC0132n) == false) goto L47;
        AbstractC1005p r62 = r22.f1296t;
        int r9 = 0;
        r22 = r22;
        r52 = r52;
    L30:
        if (r62 == null) goto L45;
        if ((r62.f11170c & 262144) == 0) goto L34;
        boolean r10 = true;
    L35:
        if (r10 == false) goto L44;
        r9 = r9 + 1;
        r52 = r52;
        if (r9 != 1) goto L39;
        r22 = r62;
        goto L44
    L39:
        if (r52 != 0) goto L41;
        r52 = new U.d(new AbstractC1005p[16]);
    L41:
        if (r22 == 0) goto L43;
        r52.b(r22);
        r22 = 0;
    L43:
        r52.b(r62);
    L44:
        r62 = r62.f11173f;
        r22 = r22;
        r52 = r52;
        goto L30
    L34:
        r10 = false;
        goto L35
    L45:
        if (r9 == 1) goto L12;
    L47:
        r22 = f(r52);
        goto L12
    L25:
        r6 = false;
        goto L26
    L15:
        t0 r23 = (t0) r22;
        if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(r23.o()) == true) goto L18;
    L20:
        if (r7 == true) goto L47;
        return;
    L18:
        if (AbstractC0990a.a(r11, r23) == false) goto L20;
        r7 = ((Boolean) r12.invoke(r23)).booleanValue();
    L48:
        r03 = r03.f11172e;
    L49:
        r13 = r13.s();
        if (r13 == null) goto L54;
        Y r04 = r13.f1052B;
        if (r04 == null) goto L54;
        r03 = (r0) r04.f1204e;
    L54:
        r03 = null;
        goto L5
    L55:
        return;
    L57:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [D0.t0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [B5.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void z(t0 r12, B5.c r13) {
        AbstractC1005p r02 = ((AbstractC1005p) r12).f11168a;
        if (r02.f11180r == false) goto L55;
        U.d r14 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r42 = r02.f11173f;
        if (r42 != null) goto L7;
        b(r14, r02);
    L9:
        if (r14.m() == false) goto L54;
        AbstractC1005p r03 = (AbstractC1005p) r14.o(r14.f6956c - 1);
        if ((r03.f11171d & 262144) == 0) goto L53;
        AbstractC1005p r52 = r03;
    L13:
        if (r52 == null) goto L53;
        if ((r52.f11170c & 262144) == 0) goto L52;
        ?? r8 = 0;
        AbstractC0132n r7 = r52;
    L17:
        if (r7 == 0) goto L52;
        if ((r7 instanceof t0) == true) goto L20;
        if ((r7.f11170c & 262144) == 0) goto L51;
        if ((r7 instanceof AbstractC0132n) == false) goto L51;
        AbstractC1005p r9 = r7.f1296t;
        int r10 = 0;
        r7 = r7;
        r8 = r8;
    L37:
        if (r9 == null) goto L49;
        if ((r9.f11170c & 262144) == 0) goto L48;
        r10 = r10 + 1;
        r8 = r8;
        if (r10 != 1) goto L43;
        r7 = r9;
        goto L48
    L43:
        if (r8 != 0) goto L45;
        r8 = new U.d(new AbstractC1005p[16]);
    L45:
        if (r7 == 0) goto L47;
        r8.b(r7);
        r7 = 0;
    L47:
        r8.b(r9);
    L48:
        r9 = r9.f11173f;
        r7 = r7;
        r8 = r8;
        goto L37
    L49:
        if (r10 == 1) goto L17;
    L51:
        r7 = f(r8);
        goto L17
    L20:
        t0 r72 = (t0) r7;
        if (kotlin.jvm.internal.l.c(r12.o(), r72.o()) == true) goto L23;
    L25:
        s0 r73 = s0.f1313a;
    L27:
        if (r73 == s0.f1315c) goto L28;
        if (r73 == s0.f1314b) goto L9;
    L28:
        return;
    L23:
        if (AbstractC0990a.a(r12, r72) == false) goto L25;
        r73 = (s0) r13.invoke(r72);
    L52:
        r52 = r52.f11173f;
    L53:
        b(r14, r03);
        goto L9
    L54:
        return;
    L7:
        r14.b(r42);
        goto L9
    L55:
        D5.b.P("visitSubtreeIf called on an unattached node");
        throw null;
    }
}
