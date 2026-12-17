package j0;

import C.C0110l;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.F;
import D0.InterfaceC0130l;
import D0.Y;
import D0.d0;
import D0.f0;
import D0.r0;
import E0.B;
import K.K;
import e0.AbstractC1005p;
import kotlin.jvm.internal.x;
import r.z;

/* loaded from: classes.dex */
public final class r extends AbstractC1005p implements InterfaceC0130l, f0, C0.d {

    /* renamed from: s, reason: collision with root package name */
    public boolean f12660s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12661t;

    /* renamed from: u, reason: collision with root package name */
    public q f12662u;

    public static final boolean w0(r r11) {
        AbstractC1005p r112 = r11.f11168a;
        if (r112.f11180r == false) goto L57;
        U.d r02 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r112.f11173f;
        if (r32 != null) goto L7;
        AbstractC0124f.b(r02, r112);
    L9:
        if (r02.m() == false) goto L56;
        AbstractC1005p r113 = (AbstractC1005p) r02.o(r02.f6956c - 1);
        if ((r113.f11171d & 1024) == 0) goto L55;
        AbstractC1005p r52 = r113;
    L13:
        if (r52 == null) goto L55;
        if ((r52.f11170c & 1024) == 0) goto L54;
        U.d r7 = null;
        AbstractC1005p r6 = r52;
    L17:
        if (r6 == null) goto L54;
        if ((r6 instanceof r) == true) goto L20;
        if ((r6.f11170c & 1024) == 0) goto L53;
        if ((r6 instanceof AbstractC0132n) == false) goto L53;
        AbstractC1005p r8 = ((AbstractC0132n) r6).f1296t;
        int r9 = 0;
    L39:
        if (r8 == null) goto L51;
        if ((r8.f11170c & 1024) == 0) goto L50;
        r9 = r9 + 1;
        if (r9 != 1) goto L45;
        r6 = r8;
        goto L50
    L45:
        if (r7 != null) goto L47;
        r7 = new U.d(new AbstractC1005p[16]);
    L47:
        if (r6 == null) goto L49;
        r7.b(r6);
        r6 = null;
    L49:
        r7.b(r8);
    L50:
        r8 = r8.f11173f;
        goto L39
    L51:
        if (r9 == 1) goto L17;
    L53:
        r6 = AbstractC0124f.f(r7);
        goto L17
    L20:
        r r62 = (r) r6;
        if (r62.f12662u == null) goto L53;
        int r114 = r62.v0().ordinal();
        if (r114 == 0) goto L33;
        if (r114 == 1) goto L33;
        if (r114 == 2) goto L33;
        if (r114 != 3) goto L31;
        return false;
    L31:
        throw new I0.f();
    L33:
        return true;
    L54:
        r52 = r52.f11173f;
    L55:
        AbstractC0124f.b(r02, r113);
        goto L9
    L56:
        return false;
    L7:
        r02.b(r32);
        goto L9
    L57:
        D5.b.P("visitSubtreeIf called on an unattached node");
        throw null;
    }

    public static final boolean x0(r r9) {
        AbstractC1005p r02 = r9.f11168a;
        if (r02.f11180r == false) goto L59;
        AbstractC1005p r03 = r02.f11172e;
        F r92 = AbstractC0124f.v(r9);
    L6:
        if (r92 == null) goto L57;
        if ((((AbstractC1005p) r92.f1052B.f1205f).f11171d & 1024) == 0) goto L51;
    L9:
        if (r03 == null) goto L51;
        if ((r03.f11170c & 1024) == 0) goto L50;
        AbstractC1005p r22 = r03;
        U.d r42 = null;
    L13:
        if (r22 == null) goto L50;
        if ((r22 instanceof r) == true) goto L16;
        if ((r22.f11170c & 1024) == 0) goto L49;
        if ((r22 instanceof AbstractC0132n) == false) goto L49;
        AbstractC1005p r52 = ((AbstractC0132n) r22).f1296t;
        int r7 = 0;
    L35:
        if (r52 == null) goto L47;
        if ((r52.f11170c & 1024) == 0) goto L46;
        r7 = r7 + 1;
        if (r7 != 1) goto L41;
        r22 = r52;
        goto L46
    L41:
        if (r42 != null) goto L43;
        r42 = new U.d(new AbstractC1005p[16]);
    L43:
        if (r22 == null) goto L45;
        r42.b(r22);
        r22 = null;
    L45:
        r42.b(r52);
    L46:
        r52 = r52.f11173f;
        goto L35
    L47:
        if (r7 == 1) goto L13;
    L49:
        r22 = AbstractC0124f.f(r42);
        goto L13
    L16:
        r r23 = (r) r22;
        if (r23.f12662u == null) goto L49;
        int r93 = r23.v0().ordinal();
        if (r93 == 0) goto L82;
        if (r93 == 1) goto L29;
        if (r93 != 2) goto L24;
        return false;
    L24:
        if (r93 != 3) goto L27;
        return false;
    L27:
        throw new I0.f();
    L29:
        return true;
    L82:
        return false;
    L50:
        r03 = r03.f11172e;
    L51:
        r92 = r92.s();
        if (r92 == null) goto L56;
        Y r04 = r92.f1052B;
        if (r04 == null) goto L56;
        r03 = (r0) r04.f1204e;
    L56:
        r03 = null;
        goto L6
    L57:
        return false;
    L59:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    @Override // D0.f0
    public final void A() {
        q r02 = v0();
        y0();
        if (r02 == v0()) goto L6;
        AbstractC1215d.A(this);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [B5.a, kotlin.jvm.internal.m] */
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
    @Override // C0.f
    public final Object I(C0.g r10) {
        AbstractC1005p r02 = this.f11168a;
        boolean r12 = r02.f11180r;
        if (r12 == false) goto L51;
        if (r12 == false) goto L50;
        AbstractC1005p r03 = r02.f11172e;
        F r13 = AbstractC0124f.v(this);
    L6:
        if (r13 == null) goto L48;
        if ((((AbstractC1005p) r13.f1052B.f1205f).f11171d & 32) == 0) goto L41;
    L9:
        if (r03 == null) goto L41;
        if ((r03.f11170c & 32) == 0) goto L40;
        AbstractC0132n r32 = r03;
        ?? r42 = 0;
    L13:
        if (r32 == 0) goto L40;
        if ((r32 instanceof C0.d) == true) goto L16;
        if ((r32.f11170c & 32) == 0) goto L39;
        if ((r32 instanceof AbstractC0132n) == false) goto L39;
        AbstractC1005p r52 = r32.f1296t;
        int r6 = 0;
        r32 = r32;
        r42 = r42;
    L25:
        if (r52 == null) goto L37;
        if ((r52.f11170c & 32) == 0) goto L36;
        r6 = r6 + 1;
        r42 = r42;
        if (r6 != 1) goto L31;
        r32 = r52;
        goto L36
    L31:
        if (r42 != 0) goto L33;
        r42 = new U.d(new AbstractC1005p[16]);
    L33:
        if (r32 == 0) goto L35;
        r42.b(r32);
        r32 = 0;
    L35:
        r42.b(r52);
    L36:
        r52 = r52.f11173f;
        r32 = r32;
        r42 = r42;
        goto L25
    L37:
        if (r6 == 1) goto L13;
    L39:
        r32 = AbstractC0124f.f(r42);
        goto L13
    L16:
        C0.d r33 = (C0.d) r32;
        if (r33.j().A(r10) == false) goto L39;
        return r33.j().L(r10);
    L40:
        r03 = r03.f11172e;
    L41:
        r13 = r13.s();
        if (r13 == null) goto L46;
        Y r04 = r13.f1052B;
        if (r04 == null) goto L46;
        r03 = (r0) r04.f1204e;
    L46:
        r03 = null;
        goto L6
    L48:
        return r10.f888a.invoke();
    L50:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L51:
        D5.b.O("ModifierLocal accessed from an unattached node");
        throw null;
    }

    @Override // C0.d
    public final /* synthetic */ v0.c j() {
        return C0.b.f881e;
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        int r02 = v0().ordinal();
        if (r02 == 0) goto L18;
        if (r02 != 1) goto L6;
        K r03 = AbstractC1215d.F(this);
    L12:
        th = move-exception;
        K.b(r03);
        throw th;
    L10:
        if (r03.f3186b == false) goto L14;
        K.a(r03);     // Catch: Throwable -> L12
    L14:
        r03.f3186b = true;     // Catch: Throwable -> L12
        z0(q.f12658c);     // Catch: Throwable -> L12
        K.b(r03);
    L19:
        this.f12662u = null;
        return;
    L6:
        if (r02 != 2) goto L19;
    L18:
        ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(this)).getFocusOwner()).a(8, true, false);
        AbstractC1215d.q(this);
        goto L19
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [U.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [U.d] */
    public final C1221j u0() {
        C1221j r02 = new C1221j();
        r02.f12642a = true;
        n r22 = n.f12652b;
        r02.f12643b = r22;
        r02.f12644c = r22;
        r02.f12645d = r22;
        r02.f12646e = r22;
        r02.f12647f = r22;
        r02.g = r22;
        r02.f12648h = r22;
        r02.f12649i = r22;
        r02.j = C1219h.f12637c;
        r02.f12650k = C1219h.f12638d;
        AbstractC1005p r23 = this.f11168a;
        if (r23.f11180r == false) goto L51;
        F r32 = AbstractC0124f.v(this);
        AbstractC1005p r42 = r23;
    L5:
        if (r32 == null) goto L49;
        if ((((AbstractC1005p) r32.f1052B.f1205f).f11171d & 3072) == 0) goto L43;
    L8:
        if (r42 == null) goto L43;
        int r52 = r42.f11170c;
        if ((r52 & 3072) == 0) goto L42;
        if (r42 == r23) goto L16;
        if ((r52 & 1024) != 0) goto L49;
    L16:
        if ((r52 & 2048) == 0) goto L42;
        AbstractC0132n r53 = r42;
        ?? r7 = 0;
    L18:
        if (r53 == 0) goto L42;
        if ((r53 instanceof InterfaceC1223l) == true) goto L21;
        if ((r53.f11170c & 2048) == 0) goto L41;
        if ((r53 instanceof AbstractC0132n) == false) goto L41;
        AbstractC1005p r8 = r53.f1296t;
        int r9 = 0;
        r53 = r53;
        r7 = r7;
    L27:
        if (r8 == null) goto L39;
        if ((r8.f11170c & 2048) == 0) goto L38;
        r9 = r9 + 1;
        r7 = r7;
        if (r9 != 1) goto L33;
        r53 = r8;
        goto L38
    L33:
        if (r7 != 0) goto L35;
        r7 = new U.d(new AbstractC1005p[16]);
    L35:
        if (r53 == 0) goto L37;
        r7.b(r53);
        r53 = 0;
    L37:
        r7.b(r8);
    L38:
        r8 = r8.f11173f;
        r53 = r53;
        r7 = r7;
        goto L27
    L39:
        if (r9 == 1) goto L18;
    L41:
        r53 = AbstractC0124f.f(r7);
        goto L18
    L21:
        ((InterfaceC1223l) r53).R(r02);
    L42:
        r42 = r42.f11172e;
    L43:
        r32 = r32.s();
        if (r32 == null) goto L48;
        Y r43 = r32.f1052B;
        if (r43 == null) goto L48;
        r42 = (r0) r43.f1204e;
    L48:
        r42 = null;
    L49:
        return r02;
    L51:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    public final q v0() {
        d0 r02 = this.f11168a.f11175m;
        if (r02 == null) goto L11;
        F r03 = r02.f1242q;
        if (r03 == null) goto L11;
        B r04 = r03.f1070n;
        if (r04 == null) goto L11;
        InterfaceC1218g r05 = r04.getFocusOwner();
        if (r05 == null) goto L11;
        K r06 = ((androidx.compose.ui.focus.b) r05).f9068h;
    L12:
        if (r06 == null) goto L15;
        q r07 = (q) ((z) r06.f3187c).e(this);
        if (r07 == null) goto L15;
        return r07;
    L15:
        q r08 = this.f12662u;
        if (r08 == null) goto L18;
        return r08;
    L18:
        return q.f12658c;
    L11:
        r06 = null;
        goto L12
    }

    public final void y0() {
        q r02 = this.f12662u;
        if (r02 != null) goto L23;
        if (r02 != null) goto L22;
        K r03 = AbstractC1215d.F(this);
    L9:
        th = move-exception;
        K.b(r03);
        throw th;
    L7:
        if (r03.f3186b == false) goto L11;
        K.a(r03);     // Catch: Throwable -> L9
    L11:
        r03.f3186b = true;     // Catch: Throwable -> L9
        if (x0(this) == true) goto L14;
    L16:
        q r22 = q.f12658c;     // Catch: Throwable -> L9
    L17:
        z0(r22);     // Catch: Throwable -> L9
        K.b(r03);
        goto L23
    L14:
        if (w0(this) == false) goto L16;
        r22 = q.f12657b;     // Catch: Throwable -> L9
        goto L17
    L22:
        throw new IllegalStateException("Re-initializing focus target node.");
    L23:
        int r04 = v0().ordinal();
        if (r04 != 0) goto L26;
    L28:
        x r05 = new x();
        AbstractC0124f.s(this, new C0110l(21, r05, this));
        Object r06 = r05.f12981a;
        if (r06 != null) goto L31;
        kotlin.jvm.internal.l.l("focusProperties");
        throw null;
    L31:
        if (((InterfaceC1220i) r06).a() == true) goto L38;
        ((androidx.compose.ui.focus.b) ((B) AbstractC0124f.w(this)).getFocusOwner()).a(8, true, true);
        return;
    L38:
        return;
    L26:
        if (r04 == 2) goto L28;
    }

    public final void z0(q r22) {
        ((z) AbstractC1215d.F(this).f3187c).i(this, r22);
    }
}
