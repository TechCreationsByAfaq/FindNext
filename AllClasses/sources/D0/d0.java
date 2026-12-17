package D0;

import A.C0016j;
import B0.InterfaceC0066p;
import E0.G0;
import E0.J0;
import E0.X0;
import E0.l1;
import E0.m1;
import a.AbstractC0552a;
import android.os.Build;
import android.view.View;
import c0.AbstractC0782g;
import d4.AbstractC0984a;
import e0.AbstractC1005p;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import k0.C1242b;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;
import o0.C1485b;
import p5.AbstractC1544j;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public abstract class d0 extends Q implements B0.E, InterfaceC0066p, k0 {

    /* renamed from: J, reason: collision with root package name */
    public static final l0.O f1231J = null;

    /* renamed from: K, reason: collision with root package name */
    public static final C0140w f1232K = null;
    public static final float[] L = null;
    public static final C0122d M = null;
    public static final C0122d N = null;

    /* renamed from: A, reason: collision with root package name */
    public LinkedHashMap f1233A;

    /* renamed from: B, reason: collision with root package name */
    public long f1234B;

    /* renamed from: C, reason: collision with root package name */
    public float f1235C;

    /* renamed from: D, reason: collision with root package name */
    public C1242b f1236D;

    /* renamed from: E, reason: collision with root package name */
    public C0140w f1237E;

    /* renamed from: F, reason: collision with root package name */
    public final C0016j f1238F;

    /* renamed from: G, reason: collision with root package name */
    public final B.J f1239G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f1240H;

    /* renamed from: I, reason: collision with root package name */
    public i0 f1241I;

    /* renamed from: q, reason: collision with root package name */
    public final F f1242q;

    /* renamed from: r, reason: collision with root package name */
    public d0 f1243r;

    /* renamed from: s, reason: collision with root package name */
    public d0 f1244s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1245t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1246u;

    /* renamed from: v, reason: collision with root package name */
    public B5.c f1247v;

    /* renamed from: w, reason: collision with root package name */
    public Y0.b f1248w;

    /* renamed from: x, reason: collision with root package name */
    public Y0.k f1249x;

    /* renamed from: y, reason: collision with root package name */
    public float f1250y;

    /* renamed from: z, reason: collision with root package name */
    public B0.G f1251z;

    static {
        l0.O r02 = new l0.O();
        r02.f13002b = 1.0f;
        r02.f13003c = 1.0f;
        r02.f13004d = 1.0f;
        long r12 = l0.D.f12987a;
        r02.f13006f = r12;
        r02.f13007l = r12;
        r02.f13008m = 8.0f;
        r02.f13009n = l0.W.f13035b;
        r02.f13010o = l0.M.f12997a;
        r02.f13012q = 9205357640488583168L;
        r02.f13013r = AbstractC0984a.a();
        r02.f13014s = Y0.k.f7360a;
        f1231J = r02;
        f1232K = new C0140w();
        L = l0.G.a();
        M = new C0122d(1);
        N = new C0122d(2);
    }

    public d0(F r32) {
        this.f1242q = r32;
        this.f1248w = r32.f1079w;
        this.f1249x = r32.f1080x;
        this.f1250y = 0.8f;
        this.f1234B = 0;
        this.f1238F = new C0016j(this, 5);
        this.f1239G = new B.J(this, 8);
    }

    public static d0 U0(InterfaceC0066p r12) {
        if ((r12 instanceof B0.D) == false) goto L5;
        B0.D r02 = (B0.D) r12;
    L6:
        if (r02 == null) goto L9;
        d0 r03 = r02.f414a.f1177q;
        if (r03 == null) goto L9;
        return r03;
    L9:
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (d0) r12;
    L5:
        r02 = null;
        goto L6
    }

    @Override // B0.InterfaceC0066p
    public final long A(long r22) {
        if (D0().f11180r == false) goto L6;
        long r23 = ((E0.B) I.a(this.f1242q)).I(r22);
        return L0(B0.W.g(this), r23);
    L6:
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final long A0(long r6) {
        long r02 = this.f1234B;
        long r62 = I2.b.j(C1243c.d(r6) - ((int) (r02 >> 32)), C1243c.e(r6) - ((int) (r02 & 4294967295L)));
        i0 r03 = this.f1241I;
        if (r03 != null) goto L5;
        return r62;
    L5:
        return r03.a(r62, true);
    }

    public abstract S B0();

    public final long C0() {
        return this.f1248w.O(this.f1242q.f1081y.g());
    }

    public abstract AbstractC1005p D0();

    @Override // B0.InterfaceC0066p
    public final boolean E() {
        return D0().f11180r;
    }

    public final AbstractC1005p E0(int r42) {
        boolean r02 = e0.h(r42);
        AbstractC1005p r12 = D0();
        if (r02 == true) goto L8;
        r12 = r12.f11172e;
        if (r12 != null) goto L8;
        return null;
    L8:
        AbstractC1005p r03 = F0(r02);
    L9:
        if (r03 == null) goto L23;
        if ((r03.f11171d & r42) == 0) goto L24;
        if ((r03.f11170c & r42) != 0) goto L14;
        if (r03 == r12) goto L25;
        r03 = r03.f11173f;
        goto L9
    L25:
        return null;
    L14:
        return r03;
    L24:
        return null;
    L23:
        return null;
    }

    public final AbstractC1005p F0(boolean r32) {
        Y r02 = this.f1242q.f1052B;
        if (((d0) r02.f1203d) != this) goto L6;
        return (AbstractC1005p) r02.f1205f;
    L6:
        if (r32 == false) goto L13;
        d0 r33 = this.f1244s;
        if (r33 == null) goto L19;
        AbstractC1005p r34 = r33.D0();
        if (r34 == null) goto L19;
        return r34.f11173f;
    L19:
        return null;
    L13:
        d0 r35 = this.f1244s;
        if (r35 == null) goto L19;
        return r35.D0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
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
    public final void G0(AbstractC1005p r13, C0122d r14, long r15, C0136s r17, boolean r18, boolean r19) {
        if (r13 != null) goto L5;
        I0(r14, r15, r17, r18, r19);
        return;
    L5:
        r17.e(r13, -1.0f, r19, new b0(this, r13, r14, r15, r17, r18, r19));
        d0 r02 = r13.f11175m;
        if (r02 == null) goto L68;
        AbstractC1005p r03 = r02.F0(e0.h(16));
        if (r03 != null) goto L11;
    L50:
        r17.f1312e = false;
        return;
    L11:
        if (r03.f11180r == false) goto L50;
        AbstractC1005p r04 = r03.f11168a;
        if (r04.f11180r == true) goto L15;
        D5.b.P("visitLocalDescendants called on an unattached node");
        throw null;
    L15:
        if ((r04.f11171d & 16) == 0) goto L50;
    L16:
        if (r04 == null) goto L50;
        if ((r04.f11170c & 16) == 0) goto L47;
        AbstractC0132n r32 = r04;
        ?? r52 = 0;
    L20:
        if (r32 == 0) goto L47;
        if ((r32 instanceof o0) == true) goto L24;
        if ((r32.f11170c & 16) == 0) goto L46;
        if ((r32 instanceof AbstractC0132n) == false) goto L46;
        AbstractC1005p r6 = r32.f1296t;
        int r7 = 0;
        r32 = r32;
        r52 = r52;
    L32:
        if (r6 == null) goto L44;
        if ((r6.f11170c & 16) == 0) goto L43;
        r7 = r7 + 1;
        r52 = r52;
        if (r7 != 1) goto L38;
        r32 = r6;
        goto L43
    L38:
        if (r52 != 0) goto L40;
        r52 = new U.d(new AbstractC1005p[16]);
    L40:
        if (r32 == 0) goto L42;
        r52.b(r32);
        r32 = 0;
    L42:
        r52.b(r6);
    L43:
        r6 = r6.f11173f;
        r32 = r32;
        r52 = r52;
        goto L32
    L44:
        if (r7 == 1) goto L20;
    L46:
        r32 = AbstractC0124f.f(r52);
        goto L20
    L24:
        if (((o0) r32).N() == false) goto L46;
        return;
    L47:
        r04 = r04.f11173f;
        goto L16
    }

    public final void H0(C0122d r18, long r19, C0136s r21, boolean r22, boolean r23) {
        AbstractC1005p r14 = E0(r18.a());
        if (I2.b.G(r19) == false) goto L12;
        i0 r02 = this.f1241I;
        if (r02 != null) goto L8;
    L26:
        if (r14 != null) goto L28;
        I0(r18, r19, r21, r22, r23);
        return;
    L28:
        float r03 = C1243c.d(r19);
        float r12 = C1243c.e(r19);
        if (r03 >= 0.0f) goto L31;
    L37:
        if (r22 == true) goto L40;
        float r04 = Float.POSITIVE_INFINITY;
    L39:
        float r15 = r04;
        if (Float.isInfinite(r15) == false) goto L44;
    L51:
        T0(r14, r18, r19, r21, r22, r23, r15);
        return;
    L44:
        if (Float.isNaN(r15) == true) goto L51;
        if (r21.f1310c != AbstractC1546l.d0(r21)) goto L49;
    L50:
        r21.e(r14, r15, r23, new c0(this, r14, r18, r19, r21, r22, r23, r15, 0));
        return;
    L49:
        if (AbstractC0124f.h(r21.c(), AbstractC0124f.a(r15, r23)) <= 0) goto L51;
    L40:
        r04 = u0(r19, C0());
        goto L39
    L31:
        if (r12 < 0.0f) goto L37;
        if (r03 >= Y()) goto L37;
        if (r12 >= X()) goto L37;
        G0(r14, r18, r19, r21, r22, r23);
        return;
    L8:
        if (this.f1246u == false) goto L26;
        if (r02.l(r19) == true) goto L26;
    L12:
        if (r22 == false) goto L53;
        float r13 = u0(r19, C0());
        if (Float.isInfinite(r13) == false) goto L16;
        return;
    L16:
        if (Float.isNaN(r13) == false) goto L18;
        return;
    L18:
        if (r21.f1310c != AbstractC1546l.d0(r21)) goto L21;
    L22:
        boolean r152 = false;
        if (r14 != null) goto L25;
        I0(r18, r19, r21, r22, false);
        return;
    L25:
        r21.e(r14, r13, false, new c0(this, r14, r18, r19, r21, r22, r152, r13, 0));
        return;
    L21:
        if (AbstractC0124f.h(r21.c(), AbstractC0124f.a(r13, false)) > 0) goto L22;
        return;
    }

    @Override // B0.InterfaceC0066p
    public final void I(float[] r52) {
        j0 r02 = I.a(this.f1242q);
        X0(U0(B0.W.g(this)), r52);
        E0.B r03 = (E0.B) r02;
        r03.F();
        l0.G.g(r52, r03.f1738R);
        float r12 = C1243c.d(r03.f1742V);
        float r22 = C1243c.e(r03.f1742V);
        float[] r04 = r03.f1737Q;
        l0.G.d(r04);
        l0.G.h(r04, r12, r22);
        E0.Y.x(r52, r04);
    }

    public void I0(C0122d r8, long r9, C0136s r11, boolean r12, boolean r13) {
        d0 r02 = this.f1243r;
        if (r02 == null) goto L6;
        r02.H0(r8, r02.A0(r9), r11, r12, r13);
        return;
    }

    public final void J0() {
        i0 r02 = this.f1241I;
        if (r02 == null) goto L5;
        r02.invalidate();
        return;
    L5:
        d0 r03 = this.f1244s;
        if (r03 == null) goto L10;
        r03.J0();
        return;
    }

    public final boolean K0() {
        if (this.f1241I != null) goto L5;
    L8:
        d0 r02 = this.f1244s;
        if (r02 != null) goto L11;
        return false;
    L11:
        return r02.K0();
    L5:
        if (this.f1250y > 0.0f) goto L8;
        return true;
    }

    public final long L0(InterfaceC0066p r32, long r42) {
        if ((r32 instanceof B0.D) == false) goto L6;
        ((B0.D) r32).f414a.f1177q.M0();
        B0.D r33 = (B0.D) r32;
        return r33.b(this, r42 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
    L6:
        d0 r34 = U0(r32);
        r34.M0();
        d0 r02 = z0(r34);
    L7:
        if (r34 == r02) goto L10;
        r42 = r34.V0(r42);
        r34 = r34.f1244s;
        kotlin.jvm.internal.l.d(r34);
        goto L7
    L10:
        return s0(r02, r42);
    }

    public final void M0() {
        N r02 = this.f1242q.f1053C;
        int r12 = r02.f1146a.f1053C.f1148c;
        if (r12 == 3) goto L6;
        if (r12 == 4) goto L6;
    L9:
        if (r12 != 4) goto L17;
        K r13 = r02.f1162s;
        if (r13 != null) goto L13;
    L15:
        r02.f(true);
        return;
    L13:
        if (r13.f1114y != true) goto L15;
        r02.g(true);
        return;
    L17:
        return;
    L6:
        if (r02.f1161r.f1117B == false) goto L8;
        r02.e(true);
        goto L9
    L8:
        r02.d(true);
        goto L9
    }

    @Override // B0.InterfaceC0066p
    public final long N() {
        return this.f425c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v7, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void N0() {
        AbstractC1005p r12 = F0(e0.h(128));
        if (r12 != null) goto L5;
        return;
    L5:
        if ((r12.f11168a.f11171d & 128) == 0) goto L76;
        AbstractC0782g r13 = c0.r.c();
        if (r13 == null) goto L9;
        B5.c r32 = r13.f();
    L10:
        AbstractC0782g r42 = c0.r.d(r13);
        boolean r52 = e0.h(128);     // Catch: Throwable -> L14
        if (r52 == false) goto L16;
        AbstractC1005p r6 = D0();     // Catch: Throwable -> L14
    L19:
        AbstractC1005p r53 = F0(r52);     // Catch: Throwable -> L14
    L20:
        if (r53 == null) goto L54;
        if ((r53.f11171d & 128) == 0) goto L54;
        if ((r53.f11170c & 128) == 0) goto L51;
        ?? r8 = 0;
        AbstractC0132n r7 = r53;
    L26:
        if (r7 == 0) goto L51;
        if ((r7 instanceof InterfaceC0141x) == true) goto L29;
        if ((r7.f11170c & 128) == 0) goto L50;
        if ((r7 instanceof AbstractC0132n) == false) goto L50;
        AbstractC1005p r9 = r7.f1296t;     // Catch: Throwable -> L14
        int r10 = 0;
        r7 = r7;
        r8 = r8;
    L36:
        if (r9 == null) goto L48;
        if ((r9.f11170c & 128) == 0) goto L47;
        r10 = r10 + 1;     // Catch: Throwable -> L14
        r8 = r8;
        if (r10 != 1) goto L42;
        r7 = r9;
        goto L47
    L42:
        if (r8 != 0) goto L44;
        r8 = new U.d(new AbstractC1005p[16]);     // Catch: Throwable -> L14
    L44:
        if (r7 == 0) goto L46;
        r8.b(r7);     // Catch: Throwable -> L14
        r7 = 0;
    L46:
        r8.b(r9);     // Catch: Throwable -> L14
    L47:
        r9 = r9.f11173f;     // Catch: Throwable -> L14
        r7 = r7;
        r8 = r8;
        goto L36
    L48:
        if (r10 == 1) goto L26;
    L50:
        r7 = AbstractC0124f.f(r8);     // Catch: Throwable -> L14
        goto L26
    L29:
        ((InterfaceC0141x) r7).p(this.f425c);     // Catch: Throwable -> L14
    L51:
        if (r53 == r6) goto L54;
        r53 = r53.f11173f;     // Catch: Throwable -> L14
    L54:
        c0.r.g(r13, r42, r32);
        return;
    L16:
        r6 = D0().f11172e;     // Catch: Throwable -> L14
        if (r6 != null) goto L19;
    L14:
        th = move-exception;
        c0.r.g(r13, r42, r32);
        throw th;
    L9:
        r32 = null;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    public final void O0() {
        boolean r12 = e0.h(128);
        AbstractC1005p r22 = D0();
        if (r12 == true) goto L8;
        r22 = r22.f11172e;
        if (r22 != null) goto L8;
        return;
    L8:
        AbstractC1005p r13 = F0(r12);
    L9:
        if (r13 == null) goto L58;
        if ((r13.f11171d & 128) == 0) goto L59;
        if ((r13.f11170c & 128) == 0) goto L40;
        AbstractC0132n r42 = r13;
        ?? r52 = 0;
    L15:
        if (r42 == 0) goto L40;
        if ((r42 instanceof InterfaceC0141x) == true) goto L18;
        if ((r42.f11170c & 128) == 0) goto L39;
        if ((r42 instanceof AbstractC0132n) == false) goto L39;
        AbstractC1005p r6 = r42.f1296t;
        int r7 = 0;
        r42 = r42;
        r52 = r52;
    L25:
        if (r6 == null) goto L37;
        if ((r6.f11170c & 128) == 0) goto L36;
        r7 = r7 + 1;
        r52 = r52;
        if (r7 != 1) goto L31;
        r42 = r6;
        goto L36
    L31:
        if (r52 != 0) goto L33;
        r52 = new U.d(new AbstractC1005p[16]);
    L33:
        if (r42 == 0) goto L35;
        r52.b(r42);
        r42 = 0;
    L35:
        r52.b(r6);
    L36:
        r6 = r6.f11173f;
        r42 = r42;
        r52 = r52;
        goto L25
    L37:
        if (r7 == 1) goto L15;
    L39:
        r42 = AbstractC0124f.f(r52);
        goto L15
    L18:
        ((InterfaceC0141x) r42).d0(this);
    L40:
        if (r13 == r22) goto L60;
        r13 = r13.f11173f;
        goto L9
    L60:
        return;
    L59:
        return;
    }

    @Override // B0.InterfaceC0066p
    public final long P(long r22) {
        if (D0().f11180r == false) goto L8;
        M0();
        d0 r02 = this;
    L5:
        if (r02 == null) goto L7;
        r22 = r02.V0(r22);
        r02 = r02.f1244s;
        goto L5
    L7:
        return r22;
    L8:
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public abstract void P0(l0.r r12, C1485b r22);

    public final void Q0(long r32, float r52, B5.c r6) {
        Y0(r6, false);
        if (Y0.h.a(this.f1234B, r32) == true) goto L13;
        this.f1234B = r32;
        F r62 = this.f1242q;
        r62.f1053C.f1161r.j0();
        i0 r02 = this.f1241I;
        if (r02 == null) goto L7;
        r02.i(r32);
    L10:
        Q.p0(this);
        E0.B r33 = r62.f1070n;
        if (r33 == null) goto L13;
        r33.B(r62);
        goto L13
    L7:
        d0 r34 = this.f1244s;
        if (r34 == null) goto L10;
        r34.J0();
    L13:
        this.f1235C = r52;
        if (this.f1173m == true) goto L17;
        g0(new n0(m0(), this));
        return;
    }

    public final void R0(C1242b r11, boolean r12, boolean r13) {
        i0 r02 = this.f1241I;
        if (r02 != null) goto L5;
    L14:
        long r122 = this.f1234B;
        float r03 = (int) (r122 >> 32);
        r11.f12869a += r03;
        r11.f12871c += r03;
        float r123 = (int) (r122 & 4294967295L);
        r11.f12870b += r123;
        r11.f12872d += r123;
        return;
    L5:
        if (this.f1246u == false) goto L13;
        if (r13 == false) goto L8;
        long r124 = C0();
        float r42 = C1246f.d(r124) / 2.0f;
        float r125 = C1246f.b(r124) / 2.0f;
        long r6 = this.f425c;
        r11.a(-r42, -r125, ((int) (r6 >> 32)) + r42, ((int) (r6 & 4294967295L)) + r125);
    L11:
        if (r11.b() == false) goto L13;
        return;
    L8:
        if (r12 == false) goto L11;
        long r126 = this.f425c;
        r11.a(0.0f, 0.0f, (int) (r126 >> 32), (int) (r126 & 4294967295L));
    L13:
        r02.d(r11, false);
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void S0(B0.G r13) {
        B0.G r02 = this.f1251z;
        if (r13 == r02) goto L92;
        this.f1251z = r13;
        F r12 = this.f1242q;
        if (r02 != null) goto L7;
    L10:
        int r03 = r13.o();
        int r22 = r13.g();
        i0 r32 = this.f1241I;
        if (r32 == null) goto L14;
        r32.b(I2.b.g(r03, r22));
    L18:
        b0(I2.b.g(r03, r22));
        if (this.f1247v == null) goto L21;
        Z0(false);
    L21:
        boolean r33 = e0.h(4);
        AbstractC1005p r42 = D0();
        if (r33 == true) goto L27;
        r42 = r42.f11172e;
        if (r42 != null) goto L27;
    L61:
        E0.B r04 = r12.f1070n;
        if (r04 == null) goto L64;
        r04.B(r12);
    L64:
        LinkedHashMap r05 = this.f1233A;
        if (r05 == null) goto L69;
        if (r05.isEmpty() == true) goto L69;
    L71:
        if (kotlin.jvm.internal.l.c(r13.p(), this.f1233A) == true) goto L94;
        r12.f1053C.f1161r.f1141y.f();
        LinkedHashMap r06 = this.f1233A;
        if (r06 != null) goto L75;
        r06 = new LinkedHashMap();
        this.f1233A = r06;
    L75:
        r06.clear();
        r06.putAll(r13.p());
        return;
    L94:
        return;
    L69:
        if (r13.p().isEmpty() == false) goto L71;
        return;
    L27:
        AbstractC1005p r34 = F0(r33);
    L28:
        if (r34 == null) goto L61;
        if ((r34.f11171d & 4) == 0) goto L61;
        if ((r34.f11170c & 4) == 0) goto L59;
        AbstractC0132n r6 = r34;
        ?? r7 = 0;
    L34:
        if (r6 == 0) goto L59;
        if ((r6 instanceof InterfaceC0133o) == true) goto L37;
        if ((r6.f11170c & 4) == 0) goto L58;
        if ((r6 instanceof AbstractC0132n) == false) goto L58;
        AbstractC1005p r8 = r6.f1296t;
        int r9 = 0;
        r6 = r6;
        r7 = r7;
    L44:
        if (r8 == null) goto L56;
        if ((r8.f11170c & 4) == 0) goto L55;
        r9 = r9 + 1;
        r7 = r7;
        if (r9 != 1) goto L50;
        r6 = r8;
        goto L55
    L50:
        if (r7 != 0) goto L52;
        r7 = new U.d(new AbstractC1005p[16]);
    L52:
        if (r6 == 0) goto L54;
        r7.b(r6);
        r6 = 0;
    L54:
        r7.b(r8);
    L55:
        r8 = r8.f11173f;
        r6 = r6;
        r7 = r7;
        goto L44
    L56:
        if (r9 == 1) goto L34;
    L58:
        r6 = AbstractC0124f.f(r7);
        goto L34
    L37:
        ((InterfaceC0133o) r6).a0();
    L59:
        if (r34 == r42) goto L61;
        r34 = r34.f11173f;
        goto L28
    L14:
        if (r12.F() == false) goto L18;
        d0 r35 = this.f1244s;
        if (r35 == null) goto L18;
        r35.J0();
        goto L18
    L7:
        if (r13.o() != r02.o()) goto L10;
        if (r13.g() == r02.g()) goto L64;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [U.d] */
    public final void T0(AbstractC1005p r17, C0122d r18, long r19, C0136s r21, boolean r22, boolean r23, float r24) {
        if (r17 != null) goto L6;
        I0(r18, r19, r21, r22, r23);
        return;
    L6:
        switch(r18.f1230a) {
            case 1: goto L8;
            default: goto L7;
        };
    L7:
        boolean r02 = false;
    L36:
        if (r02 == false) goto L48;
        c0 r15 = new c0(this, r17, r18, r19, r21, r22, r23, r24, 1);
        if (r21.f1310c != AbstractC1546l.d0(r21)) goto L42;
        r21.e(r17, r24, r23, r15);
        if ((r21.f1310c + 1) != AbstractC1546l.d0(r21)) goto L63;
        r21.k();
        return;
    L63:
        return;
    L42:
        long r03 = r21.c();
        int r25 = r21.f1310c;
        r21.f1310c = AbstractC1546l.d0(r21);
        r21.e(r17, r24, r23, r15);
        if ((r21.f1310c + 1) < AbstractC1546l.d0(r21)) goto L45;
    L47:
        r21.k();
        r21.f1310c = r25;
        return;
    L45:
        if (AbstractC0124f.h(r03, r21.c()) <= 0) goto L47;
        int r04 = r21.f1310c + 1;
        int r12 = r25 + 1;
        Object[] r32 = r21.f1308a;
        AbstractC1544j.Y(r32, r12, r32, r04, r21.f1311d);
        long[] r33 = r21.f1309b;
        System.arraycopy(r33, r04, r33, r12, r21.f1311d - r04);
        r21.f1310c = ((r21.f1311d + r25) - r21.f1310c) - 1;
        goto L47
    L48:
        T0(AbstractC0124f.e(r17, r18.a()), r18, r19, r21, r22, r23, r24);
        return;
    L8:
        ?? r26 = 0;
        AbstractC0132n r13 = r17;
    L9:
        int r42 = 0;
        if (r13 == 0) goto L35;
        if ((r13 instanceof o0) == true) goto L13;
        if ((r13.f11170c & 16) == 0) goto L34;
        if ((r13 instanceof AbstractC0132n) == false) goto L34;
        AbstractC1005p r52 = r13.f1296t;
        r13 = r13;
        r26 = r26;
    L20:
        if (r52 == null) goto L32;
        if ((r52.f11170c & 16) == 0) goto L31;
        r42 = r42 + 1;
        r26 = r26;
        if (r42 != 1) goto L26;
        r13 = r52;
        goto L31
    L26:
        if (r26 != 0) goto L28;
        r26 = new U.d(new AbstractC1005p[16]);
    L28:
        if (r13 == 0) goto L30;
        r26.b(r13);
        r13 = 0;
    L30:
        r26.b(r52);
    L31:
        r52 = r52.f11173f;
        r13 = r13;
        r26 = r26;
        goto L20
    L32:
        if (r42 == 1) goto L9;
    L34:
        r13 = AbstractC0124f.f(r26);
        goto L9
    L13:
        ((o0) r13).b0();
        goto L34
    L35:
        r02 = false;
        goto L36
    }

    public final long V0(long r6) {
        i0 r02 = this.f1241I;
        if (r02 == null) goto L5;
        r6 = r02.a(r6, false);
    L5:
        long r03 = this.f1234B;
        return I2.b.j(C1243c.d(r6) + ((int) (r03 >> 32)), C1243c.e(r6) + ((int) (r03 & 4294967295L)));
    }

    public final void W0(d0 r6, float[] r7) {
        if (kotlin.jvm.internal.l.c(r6, this) == true) goto L11;
        d0 r02 = this.f1244s;
        kotlin.jvm.internal.l.d(r02);
        r02.W0(r6, r7);
        if (Y0.h.a(this.f1234B, 0) == true) goto L7;
        float[] r62 = L;
        l0.G.d(r62);
        long r03 = this.f1234B;
        l0.G.h(r62, -((int) (r03 >> 32)), -((int) (r03 & 4294967295L)));
        l0.G.g(r7, r62);
    L7:
        i0 r63 = this.f1241I;
        if (r63 == null) goto L12;
        r63.g(r7);
        return;
    L12:
        return;
    }

    public final void X0(d0 r8, float[] r9) {
        d0 r02 = this;
    L4:
        if (r02.equals(r8) == true) goto L12;
        i0 r12 = r02.f1241I;
        if (r12 == null) goto L9;
        r12.e(r9);
    L9:
        if (Y0.h.a(r02.f1234B, 0) == true) goto L11;
        float[] r32 = L;
        l0.G.d(r32);
        l0.G.h(r32, (int) (r1 >> 32), (int) (r1 & 4294967295L));
        l0.G.g(r9, r32);
    L11:
        r02 = r02.f1244s;
        kotlin.jvm.internal.l.d(r02);
        goto L4
    }

    public final void Y0(B5.c r12, boolean r13) {
        F r22 = this.f1242q;
        if (r13 == false) goto L5;
    L12:
        boolean r132 = true;
    L13:
        this.f1248w = r22.f1079w;
        this.f1249x = r22.f1080x;
        boolean r32 = r22.E();
        B.J r10 = this.f1239G;
        if (r32 == false) goto L58;
        if (r12 == null) goto L58;
        this.f1247v = r12;
        if (this.f1241I != null) goto L56;
        E0.B r7 = (E0.B) I.a(r22);
        C0016j r8 = this.f1238F;
    L19:
        I.v r122 = r7.f1780u0;
        Reference r133 = ((ReferenceQueue) r122.f2903c).poll();
        U.d r123 = (U.d) r122.f2902b;
        if (r133 == null) goto L22;
        r123.n(r133);
    L22:
        if (r133 != null) goto L19;
    L24:
        if (r123.m() == false) goto L28;
        Object r134 = ((Reference) r123.o(r123.f6956c - 1)).get();
        if (r134 == null) goto L24;
    L29:
        i0 r135 = (i0) r134;
        if (r135 == null) goto L33;
        r135.k(r8, r10);
    L55:
        r135.b(this.f425c);
        r135.i(this.f1234B);
        this.f1241I = r135;
        Z0(true);
        r22.f1056F = true;
        r10.invoke();
        return;
    L33:
        if (r7.isHardwareAccelerated() == false) goto L38;
        if (Build.VERSION.SDK_INT == 28) goto L38;
        r135 = new J0(r7.getGraphicsContext().g(), r7.getGraphicsContext(), r7, r8, r10);
    L38:
        if (r7.isHardwareAccelerated() == false) goto L45;
        if (r7.f1743W == false) goto L45;
        r135 = new X0(r7, r8, r10);     // Catch: Throwable -> L43
    L43:
        r7.f1743W = false;
    L45:
        if (r7.f1733J == null) goto L47;
    L54:
        G0 r124 = r7.f1733J;
        kotlin.jvm.internal.l.d(r124);
        r135 = new l1(r7, r124, r8, r10);
        goto L55
    L47:
        if (l1.f2073x == true) goto L50;
        E0.Y.B(new View(r7.getContext()));
    L50:
        if (l1.f2074y == false) goto L52;
        G0 r125 = new G0(r7.getContext());
    L53:
        r7.f1733J = r125;
        r7.addView(r125, -1);
        goto L54
    L52:
        r125 = new m1(r7.getContext());
        goto L53
    L28:
        r134 = null;
        goto L29
    L56:
        if (r132 == false) goto L77;
        Z0(true);
        return;
    L77:
        return;
    L58:
        this.f1247v = null;
        i0 r136 = this.f1241I;
        if (r136 == null) goto L65;
        r136.h();
        r22.f1056F = true;
        r10.invoke();
        if (D0().f11180r == false) goto L65;
        E0.B r137 = r22.f1070n;
        if (r137 == null) goto L65;
        r137.B(r22);
    L65:
        this.f1241I = null;
        this.f1240H = false;
        return;
    L5:
        if (this.f1247v != r12) goto L12;
        if (kotlin.jvm.internal.l.c(this.f1248w, r22.f1079w) == false) goto L12;
        if (this.f1249x != r22.f1080x) goto L12;
        r132 = false;
        goto L13
    }

    public final void Z0(boolean r9) {
        i0 r02 = this.f1241I;
        if (r02 == null) goto L30;
        B5.c r22 = this.f1247v;
        if (r22 == null) goto L27;
        l0.O r32 = f1231J;
        r32.d(1.0f);
        r32.f(1.0f);
        r32.a(1.0f);
        r32.g(0.0f);
        long r42 = l0.D.f12987a;
        r32.c(r42);
        r32.j(r42);
        if (r32.f13008m == 8.0f) goto L10;
        r32.f13001a |= 2048;
        r32.f13008m = 8.0f;
    L10:
        r32.k(l0.W.f13035b);
        r32.h(l0.M.f12997a);
        if (r32.f13011p == false) goto L14;
        r32.f13001a |= 16384;
        r32.f13011p = false;
    L14:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L17;
        r32.f13001a |= 131072;
    L17:
        if (l0.M.o(0) == true) goto L19;
        r32.f13001a |= 32768;
    L19:
        r32.f13012q = 9205357640488583168L;
        r32.f13015t = null;
        r32.f13001a = 0;
        F r12 = this.f1242q;
        r32.f13013r = r12.f1079w;
        r32.f13014s = r12.f1080x;
        r32.f13012q = I2.b.V(this.f425c);
        ((E0.B) I.a(r12)).getSnapshotObserver().a(this, C0123e.f1255e, new B.J(r22, 9));
        C0140w r23 = this.f1237E;
        if (r23 != null) goto L22;
        r23 = new C0140w();
        this.f1237E = r23;
    L22:
        r23.f1322a = r32.f13002b;
        r23.f1323b = r32.f13003c;
        r23.f1324c = r32.f13008m;
        r23.f1325d = r32.f13009n;
        r02.c(r32);
        this.f1246u = r32.f13011p;
        this.f1250y = r32.f13004d;
        if (r9 == false) goto L31;
        E0.B r92 = r12.f1070n;
        if (r92 == null) goto L34;
        r92.B(r12);
        return;
    L34:
        return;
    L31:
        return;
    L27:
        D5.b.Q("updateLayerParameters requires a non-null layerBlock");
        throw null;
    L30:
        if (this.f1247v == null) goto L36;
        D5.b.P("null layer with a non-null layerBlock");
        throw null;
    }

    @Override // Y0.b
    public final float b() {
        return this.f1242q.f1079w.b();
    }

    @Override // B0.InterfaceC0066p
    public final long d(InterfaceC0066p r12, long r22) {
        return L0(r12, r22);
    }

    @Override // B0.InterfaceC0066p
    public final long f(long r42) {
        if (D0().f11180r == false) goto L6;
        InterfaceC0066p r02 = B0.W.g(this);
        E0.B r12 = (E0.B) I.a(this.f1242q);
        r12.F();
        return L0(r02, C1243c.h(l0.G.b(r42, r12.f1739S), r02.P(0)));
    L6:
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // B0.InterfaceC0066p
    public final void g(InterfaceC0066p r22, float[] r32) {
        d0 r23 = U0(r22);
        r23.M0();
        d0 r02 = z0(r23);
        l0.G.d(r32);
        r23.X0(r02, r32);
        W0(r02, r32);
    }

    @Override // B0.InterfaceC0063m
    public final Y0.k getLayoutDirection() {
        return this.f1242q.f1080x;
    }

    @Override // B0.InterfaceC0066p
    public final long h(long r22) {
        long r23 = P(r22);
        E0.B r02 = (E0.B) I.a(this.f1242q);
        r02.F();
        return l0.G.b(r23, r02.f1738R);
    }

    @Override // D0.Q
    public final Q i0() {
        return this.f1243r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    @Override // B0.O, B0.E
    public final Object j() {
        F r02 = this.f1242q;
        if (r02.f1052B.f(64) == false) goto L36;
        D0();
        AbstractC1005p r03 = (r0) r02.f1052B.f1204e;
        Object r12 = null;
    L5:
        if (r03 == null) goto L35;
        if ((r03.f11170c & 64) == 0) goto L34;
        AbstractC0132n r42 = r03;
        ?? r52 = 0;
    L9:
        if (r42 == 0) goto L34;
        if ((r42 instanceof m0) == true) goto L12;
        if ((r42.f11170c & 64) == 0) goto L33;
        if ((r42 instanceof AbstractC0132n) == false) goto L33;
        AbstractC1005p r6 = r42.f1296t;
        int r7 = 0;
        r42 = r42;
        r52 = r52;
    L19:
        if (r6 == null) goto L31;
        if ((r6.f11170c & 64) == 0) goto L30;
        r7 = r7 + 1;
        r52 = r52;
        if (r7 != 1) goto L25;
        r42 = r6;
        goto L30
    L25:
        if (r52 != 0) goto L27;
        r52 = new U.d(new AbstractC1005p[16]);
    L27:
        if (r42 == 0) goto L29;
        r52.b(r42);
        r42 = 0;
    L29:
        r52.b(r6);
    L30:
        r6 = r6.f11173f;
        r42 = r42;
        r52 = r52;
        goto L19
    L31:
        if (r7 == 1) goto L9;
    L33:
        r42 = AbstractC0124f.f(r52);
        goto L9
    L12:
        r12 = ((m0) r42).Z(r12);
    L34:
        r03 = r03.f11172e;
        goto L5
    L35:
        return r12;
    L36:
        return null;
    }

    @Override // B0.InterfaceC0066p
    public final InterfaceC0066p k() {
        if (D0().f11180r == false) goto L6;
        M0();
        return ((d0) this.f1242q.f1052B.f1203d).f1244s;
    L6:
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // D0.Q
    public final boolean k0() {
        if (this.f1251z == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // D0.Q
    public final F l0() {
        return this.f1242q;
    }

    @Override // B0.InterfaceC0066p
    public final C1244d m(InterfaceC0066p r8, boolean r9) {
        if (D0().f11180r == true) goto L5;
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    L5:
        if (r8.E() == false) goto L18;
        d0 r02 = U0(r8);
        r02.M0();
        d0 r12 = z0(r02);
        C1242b r22 = this.f1236D;
        if (r22 != null) goto L9;
        r22 = new C1242b();
        r22.f12869a = 0.0f;
        r22.f12870b = 0.0f;
        r22.f12871c = 0.0f;
        r22.f12872d = 0.0f;
        this.f1236D = r22;
    L9:
        r22.f12869a = 0.0f;
        r22.f12870b = 0.0f;
        r22.f12871c = (int) (r8.N() >> 32);
        r22.f12872d = (int) (r8.N() & 4294967295L);
    L10:
        if (r02 == r12) goto L16;
        r02.R0(r22, r9, false);
        if (r22.b() == true) goto L14;
        r02 = r02.f1244s;
        kotlin.jvm.internal.l.d(r02);
        goto L10
    L14:
        return C1244d.f12874e;
    L16:
        r0(r12, r22, r9);
        return new C1244d(r22.f12869a, r22.f12870b, r22.f12871c, r22.f12872d);
    L18:
        D5.b.P("LayoutCoordinates " + r8 + " is not attached!");
        throw null;
    }

    @Override // D0.Q
    public final B0.G m0() {
        B0.G r02 = this.f1251z;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // Y0.b
    public final float n() {
        return this.f1242q.f1079w.n();
    }

    @Override // D0.Q
    public final Q n0() {
        return this.f1244s;
    }

    @Override // D0.Q
    public final long o0() {
        return this.f1234B;
    }

    @Override // D0.Q
    public final void q0() {
        a0(this.f1234B, this.f1235C, this.f1247v);
    }

    public final void r0(d0 r7, C1242b r8, boolean r9) {
        if (r7 != this) goto L4;
        return;
    L4:
        d0 r02 = this.f1244s;
        if (r02 == null) goto L7;
        r02.r0(r7, r8, r9);
    L7:
        long r03 = this.f1234B;
        float r22 = (int) (r03 >> 32);
        r8.f12869a -= r22;
        r8.f12871c -= r22;
        float r04 = (int) (r03 & 4294967295L);
        r8.f12870b -= r04;
        r8.f12872d -= r04;
        i0 r05 = this.f1241I;
        if (r05 == null) goto L14;
        r05.d(r8, true);
        if (this.f1246u == false) goto L15;
        if (r9 == false) goto L16;
        long r06 = this.f425c;
        r8.a(0.0f, 0.0f, (int) (r06 >> 32), (int) (r06 & 4294967295L));
        return;
    L16:
        return;
    L15:
        return;
    }

    public final long s0(d0 r32, long r42) {
        if (r32 != this) goto L4;
        return r42;
    L4:
        d0 r02 = this.f1244s;
        if (r02 == null) goto L12;
        if (kotlin.jvm.internal.l.c(r32, r02) == true) goto L12;
        return A0(r02.s0(r32, r42));
    L12:
        return A0(r42);
    }

    public final long t0(long r32) {
        return AbstractC0552a.r(Math.max(0.0f, (C1246f.d(r32) - Y()) / 2.0f), Math.max(0.0f, (C1246f.b(r32) - X()) / 2.0f));
    }

    @Override // D0.k0
    public final boolean u() {
        if (this.f1241I != null) goto L5;
    L9:
        return false;
    L5:
        if (this.f1245t == true) goto L9;
        if (this.f1242q.E() == false) goto L9;
        return true;
    }

    public final float u0(long r52, long r7) {
        if (Y() >= C1246f.d(r7)) goto L5;
    L7:
        long r72 = t0(r7);
        float r02 = C1246f.d(r72);
        float r73 = C1246f.b(r72);
        float r8 = C1243c.d(r52);
        if (r8 >= 0.0f) goto L10;
        float r82 = -r8;
    L11:
        float r83 = Math.max(0.0f, r82);
        float r53 = C1243c.e(r52);
        if (r53 >= 0.0f) goto L14;
        float r54 = -r53;
    L15:
        long r55 = I2.b.j(r83, Math.max(0.0f, r54));
        if (r02 > 0.0f) goto L20;
        if (r73 > 0.0f) goto L20;
        return Float.POSITIVE_INFINITY;
    L20:
        if (C1243c.d(r55) <= r02) goto L22;
        return Float.POSITIVE_INFINITY;
    L22:
        if (C1243c.e(r55) > r73) goto L27;
        float r74 = Float.intBitsToFloat((int) (r55 >> 32));
        float r56 = Float.intBitsToFloat((int) (r55 & 4294967295L));
        return (r56 * r56) + (r74 * r74);
    L27:
        return Float.POSITIVE_INFINITY;
    L14:
        r54 = r53 - X();
        goto L15
    L10:
        r82 = r8 - Y();
        goto L11
    L5:
        if (X() < C1246f.b(r7)) goto L7;
        return Float.POSITIVE_INFINITY;
    }

    public final void v0(l0.r r6, C1485b r7) {
        i0 r02 = this.f1241I;
        if (r02 == null) goto L5;
        r02.f(r6, r7);
        return;
    L5:
        long r03 = this.f1234B;
        float r22 = (int) (r03 >> 32);
        float r04 = (int) (r03 & 4294967295L);
        r6.i(r22, r04);
        x0(r6, r7);
        r6.i(-r22, -r04);
    }

    public final void w0(l0.r r8, O5.K r9) {
        long r12 = this.f425c;
        r8.c(new C1244d(0.5f, 0.5f, ((int) (r12 >> 32)) - 0.5f, ((int) (r12 & 4294967295L)) - 0.5f), r9);
    }

    public final void x0(l0.r r15, C1485b r16) {
        AbstractC1005p r02 = E0(4);
        if (r02 != null) goto L5;
        P0(r15, r16);
        return;
    L5:
        F r12 = this.f1242q;
        r12.getClass();
        H r9 = ((E0.B) I.a(r12)).getSharedDrawScope();
        long r10 = I2.b.V(this.f425c);
        r9.getClass();
        U.d r13 = null;
    L6:
        if (r02 == null) goto L44;
        if ((r02 instanceof InterfaceC0133o) == true) goto L9;
        if ((r02.f11170c & 4) == 0) goto L30;
        if ((r02 instanceof AbstractC0132n) == false) goto L30;
        AbstractC1005p r14 = ((AbstractC0132n) r02).f1296t;
        int r22 = 0;
    L16:
        if (r14 == null) goto L28;
        if ((r14.f11170c & 4) == 0) goto L27;
        r22 = r22 + 1;
        if (r22 != 1) goto L22;
        r02 = r14;
        goto L27
    L22:
        if (r13 != null) goto L24;
        r13 = new U.d(new AbstractC1005p[16]);
    L24:
        if (r02 == null) goto L26;
        r13.b(r02);
        r02 = null;
    L26:
        r13.b(r14);
    L27:
        r14 = r14.f11173f;
        goto L16
    L28:
        if (r22 == 1) goto L6;
    L30:
        r02 = AbstractC0124f.f(r13);
        goto L6
    L9:
        r9.c(r15, r10, this, (InterfaceC0133o) r02, r16);
        goto L30
    }

    public abstract void y0();

    public final d0 z0(d0 r6) {
        F r02 = r6.f1242q;
        F r12 = this.f1242q;
        if (r02 != r12) goto L17;
        AbstractC1005p r03 = r6.D0();
        AbstractC1005p r13 = D0().f11168a;
        if (r13.f11180r == false) goto L14;
        AbstractC1005p r14 = r13.f11172e;
    L7:
        if (r14 == null) goto L13;
        if ((r14.f11170c & 2) == 0) goto L12;
        if (r14 != r03) goto L12;
        return r6;
    L12:
        r14 = r14.f11172e;
        goto L7
    L13:
        return this;
    L14:
        D5.b.P("visitLocalAncestors called on an unattached node");
        throw null;
    L17:
        if (r02.f1072p <= r12.f1072p) goto L19;
        r02 = r02.s();
        kotlin.jvm.internal.l.d(r02);
        goto L17
    L19:
        F r22 = r12;
    L21:
        if (r22.f1072p <= r02.f1072p) goto L23;
        r22 = r22.s();
        kotlin.jvm.internal.l.d(r22);
    L23:
        if (r02 == r22) goto L30;
        r02 = r02.s();
        r22 = r22.s();
        if (r02 == null) goto L29;
        if (r22 != null) goto L23;
    L29:
        throw new IllegalArgumentException("layouts are not part of the same hierarchy");
    L30:
        if (r22 != r12) goto L33;
        return this;
    L33:
        if (r02 != r6.f1242q) goto L36;
        return r6;
    L36:
        return (C0138u) r02.f1052B.f1202c;
    }

    @Override // D0.Q
    public final InterfaceC0066p j0() {
        return this;
    }
}
