package a2;

import A.C0029x;
import S.C0480l;
import S.C0488p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import s5.AbstractC1693g;

/* renamed from: a2.e2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573e2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8261a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8262b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8263c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f8265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f8266f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N1 f8267l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f8268m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8269n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f8270o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f8271p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.X f8272q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f8273r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f8274s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0602m f8275t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S.X f8276u;

    public C0573e2(String r32, String r42, boolean r52, S.X r6, boolean r7, String r8, N1 r9, boolean r10, ArrayList r11, LinkedHashMap r12, int r13, S.X r14, boolean r15, boolean r16, C0602m r17, S.X r18) {
        this.f8261a = r32;
        this.f8262b = r42;
        this.f8263c = r52;
        this.f8264d = r6;
        this.f8265e = r7;
        this.f8266f = r8;
        this.f8267l = r9;
        this.f8268m = r10;
        this.f8269n = r11;
        this.f8270o = r12;
        this.f8271p = r13;
        this.f8272q = r14;
        this.f8273r = r15;
        this.f8274s = r16;
        this.f8275t = r17;
        this.f8276u = r18;
    }

    @Override // B5.f
    public final Object invoke(Object r21, Object r22, Object r23) {
        C0488p r15 = (C0488p) r22;
        int r52 = ((Number) r23).intValue();
        kotlin.jvm.internal.l.g((C0029x) r21, "$this$PageFrame");
        if ((r52 & 17) == 16) goto L5;
    L8:
        String r6 = S0.r.u(new StringBuilder(), this.f8262b, " · Private circle");
        C1628f r7 = v0.c.P();
        boolean r42 = this.f8263c;
        boolean r9 = !r42;
        r15.T(-255351483);
        Object r14 = C0480l.f6456a;
        final S.X r13 = this.f8264d;
        final S.X r12 = this.f8276u;
        if (r42 == false) goto L15;
        r15.T(-255351184);
        boolean r53 = r15.f(r13);
        Object r8 = r15.I();
        if (r53 == true) goto L13;
        if (r8 == r14) goto L13;
    L14:
        r15.p(false);
        B5.a r11 = (B5.a) r8;
    L16:
        r15.p(false);
        G2.j(this.f8261a, r6, r7, null, r9, false, r11, r15, 0, 40);
        r15.T(-255348912);
        ArrayList r132 = this.f8269n;
        N1 r142 = this.f8267l;
        LinkedHashMap r122 = this.f8270o;
        if (r42 == true) goto L19;
    L21:
        LinkedHashMap r17 = r122;
    L22:
        r15.p(false);
        if (r42 == false) goto L25;
        String r54 = "Family members";
    L26:
        G2.d(r54, r15, 0);
        Set r72 = r17.keySet();
        r15.T(-255340722);
        boolean r55 = r15.f(r13);
        Object r62 = r15.I();
        if (r55 == true) goto L29;
        if (r62 == r14) goto L29;
    L30:
        B5.a r92 = (B5.a) r62;
        r15.p(false);
        r15.T(-255340088);
        S.X r56 = this.f8272q;
        boolean r63 = r15.f(r56) | r15.f(r13);
        Object r82 = r15.I();
        if (r63 == true) goto L33;
        if (r82 == r14) goto L33;
    L34:
        r15.p(false);
        B5.c r10 = (B5.c) ((I5.e) r82);
        r15.T(-255339644);
        boolean r57 = r15.f(r13);
        Object r64 = r15.I();
        if (r57 == true) goto L37;
        if (r64 == r14) goto L37;
    L38:
        r15.p(false);
        G2.h(r142, r132, r72, this.f8268m, r92, r10, (B5.a) ((I5.e) r64), r15, 0);
        r15.T(-255337372);
        boolean r58 = r15.f(r13);
        Object r65 = r15.I();
        if (r58 == true) goto L41;
        if (r65 == r14) goto L41;
    L42:
        r15.p(false);
        B5.a r66 = (B5.a) ((I5.e) r65);
        r15.T(-255337008);
        boolean r59 = r15.f(r13);
        final boolean r73 = this.f8273r;
        boolean r510 = r59 | r15.g(r73);
        Object r83 = r15.I();
        if (r510 == true) goto L45;
        if (r83 == r14) goto L45;
    L46:
        r15.p(false);
        G2.b(r73, r66, (B5.a) r83, r15, 0);
        if (r42 == false) goto L53;
        r15.T(-255333749);
        C1628f r74 = I2.b.E();
        r15.T(-255331300);
        boolean r43 = r15.f(r13);
        Object r511 = r15.I();
        if (r43 == true) goto L51;
        if (r511 == r14) goto L51;
    L52:
        r15.p(false);
        G2.j("Find My Phone", "Locate a connected phone", r74, null, false, false, (B5.a) r511, r15, 54, 56);
        r15.p(false);
    L65:
        String r512 = this.f8275t.f8427e;
        if (r512 == null) goto L70;
        G2.f(r512, false, 0, r15, 0, 6);
    L70:
        return C1514n.f14137a;
    L51:
        r511 = new X1(r12, r13, 4);
        r15.c0(r511);
        goto L52
    L53:
        r15.T(674776762);
        G2.d("Circle settings", r15, 6);
        C1628f r75 = AbstractC1693g.G();
        r15.T(-255322095);
        boolean r44 = r15.f(r13);
        Object r513 = r15.I();
        if (r44 == true) goto L56;
        if (r513 == r14) goto L56;
    L57:
        r15.p(false);
        G2.j("Location sharing", "Manage what you share", r75, null, false, false, (B5.a) r513, r15, 54, 56);
        C1628f r16 = AbstractC1693g.f15465b;
        if (r16 != null) goto L61;
        C1627e r18 = new C1627e("Outlined.MyLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r32 = AbstractC1619G.f15121a;
        l0.U r33 = new l0.U(C1292u.f13066b);
        S.P0 r45 = new S.P0(4);
        r45.j(12.0f, 8.0f);
        r45.e(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r45.l(1.79f, 4.0f, 4.0f, 4.0f);
        r45.l(4.0f, -1.79f, 4.0f, -4.0f);
        r45.l(-1.79f, -4.0f, -4.0f, -4.0f);
        r45.c();
        r45.j(20.94f, 11.0f);
        r45.e(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        r45.h(13.0f, 1.0f);
        r45.g(-2.0f);
        r45.n(2.06f);
        r45.d(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
        r45.h(1.0f, 11.0f);
        r45.n(2.0f);
        r45.g(2.06f);
        r45.e(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        r45.h(11.0f, 23.0f);
        r45.g(2.0f);
        r45.n(-2.06f);
        r45.e(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
        r45.h(23.0f, 13.0f);
        r45.n(-2.0f);
        r45.g(-2.06f);
        r45.c();
        r45.j(12.0f, 19.0f);
        r45.e(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        r45.l(3.13f, -7.0f, 7.0f, -7.0f);
        r45.l(7.0f, 3.13f, 7.0f, 7.0f);
        r45.l(-3.13f, 7.0f, -7.0f, 7.0f);
        r45.c();
        C1627e.a(r18, r45.f6391b, r33);
        r16 = r18.b();
        AbstractC1693g.f15465b = r16;
    L61:
        G2.j("Circle name", this.f8261a, r16, null, false, false, null, r15, 6, 120);
        if (this.f8274s == false) goto L64;
        G2.f("You are the admin. Open a member profile to remove them.", false, 0, r15, 6, 6);
    L64:
        r15.p(false);
    L56:
        r513 = new X1(r12, r13, 5);
        r15.c0(r513);
    L45:
        r83 = new C0561b2(r73, r12, r13);
        r15.c0(r83);
    L41:
        r65 = new C0569d2(r12, r13, 1);
        r15.c0(r65);
    L37:
        r64 = new C0569d2(r12, r13, 0);
        r15.c0(r64);
    L33:
        r82 = new C0565c2(r56, r12, r13);
        r15.c0(r82);
    L29:
        r62 = new X1(r12, r13, 3);
        r15.c0(r62);
        goto L30
    L25:
        r54 = "Members";
        goto L26
    L19:
        if (this.f8265e == true) goto L21;
        r17 = r122;
        G2.c(this.f8266f, r142, this.f8268m, r132, r122, this.f8271p, r15, 0);
    L13:
        r8 = new X1(r12, r13, 2);
        r15.c0(r8);
        goto L14
    L15:
        r11 = null;
        goto L16
    L5:
        if (r15.z() == false) goto L8;
        r15.N();
        goto L70
    }
}
