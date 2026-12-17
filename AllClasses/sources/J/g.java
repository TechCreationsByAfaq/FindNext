package J;

import B0.AbstractC0053c;
import B0.C0062l;
import B0.E;
import B0.G;
import B0.O;
import D0.AbstractC0124f;
import D0.H;
import D0.InterfaceC0133o;
import D0.InterfaceC0142y;
import D0.Q;
import D0.q0;
import G.T;
import K0.i;
import K0.j;
import K0.r;
import K0.t;
import K0.u;
import K2.h;
import M0.B;
import M0.C0322a;
import M0.C0327f;
import M0.J;
import N0.y;
import T3.A;
import Y0.k;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import l0.AbstractC1288p;
import l0.C1292u;
import n0.AbstractC1390e;
import n0.C1392g;

/* loaded from: classes.dex */
public final class g extends AbstractC1005p implements InterfaceC0142y, InterfaceC0133o, q0 {

    /* renamed from: A, reason: collision with root package name */
    public d f3055A;

    /* renamed from: B, reason: collision with root package name */
    public f f3056B;

    /* renamed from: C, reason: collision with root package name */
    public e f3057C;

    /* renamed from: s, reason: collision with root package name */
    public String f3058s;

    /* renamed from: t, reason: collision with root package name */
    public J f3059t;

    /* renamed from: u, reason: collision with root package name */
    public R0.d f3060u;

    /* renamed from: v, reason: collision with root package name */
    public int f3061v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3062w;

    /* renamed from: x, reason: collision with root package name */
    public int f3063x;

    /* renamed from: y, reason: collision with root package name */
    public int f3064y;

    /* renamed from: z, reason: collision with root package name */
    public Map f3065z;

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean V() {
        return false;
    }

    @Override // D0.q0
    public final void X(j r9) {
        f r02 = this.f3056B;
        if (r02 != null) goto L5;
        r02 = new f(this, 0);
        this.f3056B = r02;
    L5:
        C0327f r12 = new C0327f(6, this.f3058s, null);
        I5.j[] r22 = t.f3427a;
        r9.k(r.f3420u, v0.c.W(r12));
        e r13 = this.f3057C;
        if (r13 == null) goto L8;
        boolean r23 = r13.f3051c;
        u r52 = r.f3422w;
        I5.j[] r6 = t.f3427a;
        I5.j r7 = r6[15];
        r52.a(r9, Boolean.valueOf(r23));
        C0327f r24 = new C0327f(6, r13.f3050b, null);
        u r14 = r.f3421v;
        I5.j r42 = r6[14];
        r14.a(r9, r24);
    L8:
        f r15 = new f(this, 1);
        r9.k(i.j, new K0.a(null, r15));
        f r16 = new f(this, 2);
        r9.k(i.f3350k, new K0.a(null, r16));
        B.J r17 = new B.J(this, 22);
        r9.k(i.f3351l, new K0.a(null, r17));
        t.c(r9, r02);
    }

    @Override // D0.InterfaceC0142y
    public final int a(Q r12, E r22, int r32) {
        return T.k(v0(r12).d(r12.getLayoutDirection()).a());
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(H r12) {
        if (this.f11180r == true) goto L5;
        return;
    L5:
        d r02 = v0(r12);
        C0322a r13 = r02.j;
        if (r13 == null) goto L40;
        l0.r r122 = r12.f1091a.f13598b.o();
        boolean r8 = r02.f3041k;
        if (r8 == false) goto L41;
        long r22 = r02.f3042l;
        r122.p();
        r122.h(0.0f, 0.0f, (int) (r22 >> 32), (int) (r22 & 4294967295L), 1);
    L41:
        B r03 = this.f3059t.f3716a;     // Catch: Throwable -> L20
        X0.j r23 = r03.f3683m;     // Catch: Throwable -> L20
        if (r23 != null) goto L13;
        r23 = X0.j.f7273b;     // Catch: Throwable -> L20
    L13:
        X0.j r6 = r23;
        l0.Q r24 = r03.f3684n;     // Catch: Throwable -> L20
        if (r24 != null) goto L16;
        r24 = l0.Q.f13018d;     // Catch: Throwable -> L20
    L16:
        l0.Q r52 = r24;
        AbstractC1390e r25 = r03.f3686p;     // Catch: Throwable -> L20
        if (r25 != null) goto L19;
        r25 = C1392g.f13602a;     // Catch: Throwable -> L20
    L19:
        AbstractC1390e r7 = r25;
        AbstractC1288p r32 = r03.f3673a.d();     // Catch: Throwable -> L20
        if (r32 == null) goto L25;
        r13.g(r122, r32, this.f3059t.f3716a.f3673a.a(), r52, r6, r7);     // Catch: Throwable -> L20
    L33:
        if (r8 == false) goto L42;
        r122.m();
        return;
    L42:
        return;
    L25:
        long r26 = C1292u.g;     // Catch: Throwable -> L20
        if (r26 == 16) goto L29;
    L32:
        r13.f(r122, r26, r52, r6, r7);     // Catch: Throwable -> L20
        goto L33
    L29:
        if (this.f3059t.b() == 16) goto L31;
        r26 = this.f3059t.b();     // Catch: Throwable -> L20
        goto L32
    L31:
        r26 = C1292u.f13066b;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        if (r8 == false) goto L38;
        r122.m();
    L38:
        throw th;
    L40:
        throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f3055A + ", textSubstitution=" + this.f3057C + ')').toString());
    }

    @Override // D0.InterfaceC0142y
    public final int d(Q r12, E r22, int r32) {
        return v0(r12).a(r32, r12.getLayoutDirection());
    }

    @Override // D0.InterfaceC0142y
    public final int f(Q r12, E r22, int r32) {
        return T.k(v0(r12).d(r12.getLayoutDirection()).j());
    }

    @Override // D0.InterfaceC0142y
    public final G g(B0.H r23, E r24, long r25) {
        d r12 = v0(r23);
        k r22 = r23.getLayoutDirection();
        if (r12.g <= 1) goto L43;
        b r32 = r12.f3043m;
        J r52 = r12.f3034b;
        Y0.b r6 = r12.f3040i;
        l.d(r6);
        R0.d r7 = r12.f3035c;
        if (r32 != null) goto L7;
    L15:
        r32 = b.f3024h;
        if (r32 != null) goto L18;
    L26:
        r32 = new b(r22, h.N(r52, r22), new Y0.c(r6.b(), r6.n()), r7);
        b.f3024h = r32;
    L27:
        r12.f3043m = r32;
        int r53 = r12.g;
        float r62 = r32.g;
        float r72 = r32.f3030f;
        int r9 = 0;
        if (Float.isNaN(r62) == false) goto L30;
    L31:
        String r10 = c.f3031a;
        long r122 = AbstractC0552a.l(0, 0, 15);
        Y0.c r73 = r32.f3027c;
        float r8 = D5.b.e(r10, r32.f3029e, r122, r73, r32.f3028d, 1, 96).b();
        r72 = D5.b.e(c.f3032b, r32.f3029e, AbstractC0552a.l(0, 0, 15), r73, r32.f3028d, 2, 96).b() - r8;
        r32.g = r8;
        r32.f3030f = r72;
        r62 = r8;
    L33:
        if (r53 == 1) goto L41;
        int r33 = Math.round((r72 * (r53 - 1)) + r62);
        if (r33 < 0) goto L38;
        r9 = r33;
    L38:
        int r34 = Y0.a.g(r25);
        if (r9 <= r34) goto L42;
        r9 = r34;
    L42:
        long r54 = AbstractC0552a.k(Y0.a.j(r25), Y0.a.h(r25), r9, Y0.a.g(r25));
    L44:
        C0322a r35 = r12.j;
        if (r35 == null) goto L79;
        M0.r r123 = r12.f3044n;
        if (r123 == null) goto L79;
        if (r123.c() == true) goto L79;
        if (r22 != r12.f3045o) goto L79;
        if (Y0.a.b(r54, r12.f3046p) == true) goto L68;
        if (Y0.a.h(r54) != Y0.a.h(r12.f3046p)) goto L79;
        if (Y0.a.g(r54) < r35.b()) goto L79;
        if (r35.f3724d.f4109c == true) goto L79;
    L68:
        if (Y0.a.b(r54, r12.f3046p) == true) goto L78;
        C0322a r26 = r12.j;
        l.d(r26);
        r12.f3042l = AbstractC0552a.z(r54, I2.b.g(T.k(Math.min(r26.f3721a.f6978n.b(), r26.d())), T.k(r26.b())));
        if (A.u(r12.f3036d, 3) == false) goto L72;
    L76:
        boolean r27 = false;
    L77:
        r12.f3041k = r27;
        r12.f3046p = r54;
        goto L78
    L72:
        if (((int) (r12 >> 32)) >= r26.d()) goto L74;
    L75:
        r27 = true;
        goto L77
    L74:
        if (((int) (r12 & 4294967295L)) >= r26.b()) goto L76;
    L78:
        boolean r28 = false;
    L88:
        M0.r r36 = r12.f3044n;
        if (r36 == null) goto L91;
        r36.c();
    L91:
        C0322a r37 = r12.j;
        l.d(r37);
        long r55 = r12.f3042l;
        if (r28 == false) goto L97;
        AbstractC0124f.t(this, 2).J0();
        Map r29 = this.f3065z;
        if (r29 != null) goto L96;
        r29 = new LinkedHashMap(2);
    L96:
        C0062l r13 = AbstractC0053c.f453a;
        y r38 = r37.f3724d;
        r29.put(r13, Integer.valueOf(Math.round(r38.d(0))));
        r29.put(AbstractC0053c.f454b, Integer.valueOf(Math.round(r38.d(r38.f4112f - 1))));
        this.f3065z = r29;
    L97:
        int r14 = (int) (r55 >> 32);
        int r210 = (int) (r55 & 4294967295L);
        int r42 = Math.min(r14, 262142);
        int r56 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r14 != Integer.MAX_VALUE) goto L100;
        int r39 = Integer.MAX_VALUE;
    L101:
        if (r39 != Integer.MAX_VALUE) goto L103;
        int r63 = r42;
    L104:
        int r64 = AbstractC0552a.t(r63);
        if (r210 == Integer.MAX_VALUE) goto L108;
        r56 = Math.min(r64, r210);
    L108:
        O r310 = r24.a(AbstractC0552a.k(r42, r39, Math.min(r64, r210), r56));
        Map r43 = this.f3065z;
        l.d(r43);
        return r23.i(r14, r210, r43, new A.B(r310, 6));
    L103:
        r63 = r39;
        goto L104
    L100:
        r39 = Math.min(r14, 262142);
    L79:
        C0322a r211 = r12.b(r54, r22);
        r12.f3046p = r54;
        r12.f3042l = AbstractC0552a.z(r54, I2.b.g(T.k(r211.d()), T.k(r211.b())));
        if (A.u(r12.f3036d, 3) == false) goto L82;
    L86:
        boolean r311 = false;
    L87:
        r12.f3041k = r311;
        r12.j = r211;
        r28 = true;
        goto L88
    L82:
        if (((int) (r5 >> 32)) >= r211.d()) goto L84;
    L85:
        r311 = true;
        goto L87
    L84:
        if (((int) (r5 & 4294967295L)) >= r211.b()) goto L86;
    L41:
        r9 = Y0.a.i(r25);
        goto L42
    L30:
        if (Float.isNaN(r72) == false) goto L33;
    L18:
        if (r22 != r32.f3025a) goto L26;
        if (l.c(r52, r32.f3026b) == false) goto L26;
        if (r6.b() != r32.f3027c.f7345a) goto L26;
        if (r7 != r32.f3028d) goto L26;
    L7:
        if (r22 != r32.f3025a) goto L15;
        if (l.c(r52, r32.f3026b) == false) goto L15;
        if (r6.b() != r32.f3027c.f7345a) goto L15;
        if (r7 != r32.f3028d) goto L15;
    L43:
        r54 = r25;
        goto L44
    }

    @Override // D0.InterfaceC0142y
    public final int h(Q r12, E r22, int r32) {
        return v0(r12).a(r32, r12.getLayoutDirection());
    }

    public final d u0() {
        if (this.f3055A != null) goto L5;
        this.f3055A = new d(this.f3058s, this.f3059t, this.f3060u, this.f3061v, this.f3062w, this.f3063x, this.f3064y);
    L5:
        d r02 = this.f3055A;
        l.d(r02);
        return r02;
    }

    public final d v0(Y0.b r32) {
        e r02 = this.f3057C;
        if (r02 != null) goto L5;
    L10:
        d r03 = u0();
        r03.c(r32);
        return r03;
    L5:
        if (r02.f3051c == false) goto L10;
        d r04 = r02.f3052d;
        if (r04 == null) goto L10;
        r04.c(r32);
        return r04;
    }
}
