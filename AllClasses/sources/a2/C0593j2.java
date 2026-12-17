package a2;

import A.AbstractC0005b;
import A.AbstractC0028w;
import A.C0029x;
import S.C0480l;
import S.C0488p;
import a.AbstractC0552a;
import android.text.format.DateUtils;
import e0.C1003n;
import java.util.Locale;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;

/* renamed from: a2.j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0593j2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8362c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O1 f8363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0571e0 f8364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f8365f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f8366l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0598l f8367m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f8368n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.X f8369o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.X f8370p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Q5.c f8371q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B5.c f8372r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ S.X f8373s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ S.X f8374t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S.X f8375u;

    public C0593j2(boolean r32, boolean r42, String r52, O1 r6, C0571e0 r7, String r8, int r9, C0598l r10, boolean r11, S.X r12, S.X r13, Q5.c r14, B5.c r15, S.X r16, S.X r17, S.X r18) {
        this.f8360a = r32;
        this.f8361b = r42;
        this.f8362c = r52;
        this.f8363d = r6;
        this.f8364e = r7;
        this.f8365f = r8;
        this.f8366l = r9;
        this.f8367m = r10;
        this.f8368n = r11;
        this.f8369o = r12;
        this.f8370p = r13;
        this.f8371q = r14;
        this.f8372r = r15;
        this.f8373s = r16;
        this.f8374t = r17;
        this.f8375u = r18;
    }

    @Override // B5.f
    public final Object invoke(Object r25, Object r26, Object r27) {
        C0029x r6 = (C0029x) r25;
        C0488p r15 = (C0488p) r26;
        int r7 = ((Number) r27).intValue();
        kotlin.jvm.internal.l.g(r6, "$this$PageFrame");
        if ((r7 & 6) != 0) goto L10;
        if (r15.f(r6) == false) goto L7;
        int r8 = 4;
    L8:
        r7 = r7 | r8;
        goto L10
    L7:
        r8 = 2;
    L10:
        if ((r7 & 19) == 18) goto L12;
    L15:
        r15.T(49600951);
        String r14 = this.f8362c;
        boolean r13 = this.f8361b;
        boolean r11 = this.f8360a;
        C0571e0 r10 = this.f8364e;
        if (r11 == true) goto L20;
        if (r13 == true) goto L20;
        C0571e0 r22 = r10;
        boolean r222 = r11;
        boolean r20 = true;
        boolean r23 = r13;
        String r21 = r14;
        C0488p r52 = r15;
        boolean r12 = false;
    L31:
        r52.p(r12);
        if (r22 == null) goto L42;
        r52.T(1537958920);
        int r32 = this.f8366l;
        if (r222 == true) goto L38;
        if (r23 == true) goto L38;
        r32 = (int) (r32 * 1.2f);
    L38:
        AbstractC0623r1.f(this.f8365f, this.f8364e, r21, r32, r52, 0);
        r52.T(49616677);
        if (r222 == false) goto L41;
        G2.d("Shared location", r52, 6);
    L41:
        r52.p(r12);
        G2.j("Last shared location", DateUtils.getRelativeTimeSpanString(r22.f8253d, System.currentTimeMillis(), 60000).toString(), AbstractC0552a.J(), null, false, false, null, r52, 6, 120);
        r52.p(r12);
    L47:
        Object r33 = C0480l.f6456a;
        S.X r42 = this.f8374t;
        C0598l r142 = this.f8367m;
        if (r222 == false) goto L70;
        if (r142 == null) goto L70;
        r52.T(1538476930);
        if (r22 == null) goto L53;
        String r24 = r22.f8254e;
    L54:
        r52.T(49629581);
        if (r24 == null) goto L58;
        G2.f(f5.f.s("Shared number: ", r24, " (unverified)"), false, 0, r52, 0, 6);
    L58:
        r52.p(r12);
        r52.T(49632189);
        if (this.f8368n == false) goto L65;
        boolean r102 = !T3.A.g(r42);
        r52.T(49634359);
        S.X r28 = this.f8369o;
        boolean r43 = r52.f(r28);
        Object r62 = r52.I();
        if (r43 == true) goto L63;
        if (r62 == r33) goto L63;
    L64:
        r52.p(r12);
        G2.a("Remove member", null, true, r102, null, (B5.a) r62, r52, 390, 18);
    L63:
        r62 = new A0(r28, 8);
        r52.c0(r62);
    L65:
        r52.p(r12);
        r52.T(49637682);
        S.X r29 = this.f8370p;
        boolean r44 = r52.f(r29);
        Object r63 = r52.I();
        if (r44 == true) goto L68;
        if (r63 == r33) goto L68;
    L69:
        r52.p(r12);
        G2.a("View Phone Location", null, true, false, null, (B5.a) r63, r52, 390, 26);
        r52.p(r12);
    L81:
        return C1514n.f14137a;
    L68:
        r63 = new X1(this.f8375u, r29, 10);
        r52.c0(r63);
        goto L69
    L53:
        r24 = null;
    L70:
        r52.T(1538832531);
        G2.f("Location can be viewed only while the device permits sharing.", false, 0, r52, 6, 6);
        AbstractC0005b.b(r52, AbstractC0028w.y(r6, C1003n.f11167a, 1.0f));
        if (T3.A.g(r42) == true) goto L74;
        if (r142 == null) goto L74;
        boolean r103 = r20;
    L75:
        r52.T(49647974);
        boolean r210 = r52.h(r22);
        Q5.c r152 = this.f8371q;
        boolean r211 = (r210 | r52.h(r152)) | r52.h(this.f8372r);
        Object r45 = r52.I();
        if (r211 == true) goto L78;
        if (r45 == r33) goto L78;
    L79:
        r52.p(r12);
        G2.a("Refresh Location", null, false, r103, null, (B5.a) ((I5.e) r45), r52, 6, 22);
        r52.p(r12);
    L78:
        r45 = new C0589i2(this.f8364e, this.f8372r, this.f8375u, r152, this.f8374t);
        r52.c0(r45);
    L74:
        r103 = r12;
        goto L75
    L42:
        r52.T(49622666);
        C1628f r46 = T3.A.f6877e;
        if (r46 == null) goto L45;
        C1628f r9 = r46;
    L46:
        G2.j("Location unavailable", "No shared location is available for this member.", r9, null, false, false, null, r52, 54, 120);
        r52.p(r12);
        goto L47
    L45:
        C1627e r47 = new C1627e("Outlined.LocationOff", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r72 = AbstractC1619G.f15121a;
        l0.U r73 = new l0.U(C1292u.f13066b);
        S.P0 r82 = new S.P0(4);
        r82.j(12.0f, 4.0f);
        r82.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        r82.e(0.0f, 1.06f, -0.39f, 2.32f, -1.0f, 3.62f);
        r82.i(1.49f, 1.49f);
        r82.d(18.37f, 12.36f, 19.0f, 10.57f, 19.0f, 9.0f);
        r82.e(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        r82.e(-1.84f, 0.0f, -3.5f, 0.71f, -4.75f, 1.86f);
        r82.i(1.43f, 1.43f);
        r82.d(9.56f, 4.5f, 10.72f, 4.0f, 12.0f, 4.0f);
        r82.c();
        r82.j(12.0f, 6.5f);
        r82.e(-0.59f, 0.0f, -1.13f, 0.21f, -1.56f, 0.56f);
        r82.i(3.5f, 3.5f);
        r82.e(0.35f, -0.43f, 0.56f, -0.97f, 0.56f, -1.56f);
        r82.e(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        r82.c();
        r82.j(3.41f, 2.86f);
        r82.h(2.0f, 4.27f);
        r82.i(3.18f, 3.18f);
        r82.d(5.07f, 7.95f, 5.0f, 8.47f, 5.0f, 9.0f);
        r82.e(0.0f, 5.25f, 7.0f, 13.0f, 7.0f, 13.0f);
        r82.l(1.67f, -1.85f, 3.38f, -4.35f);
        r82.h(18.73f, 21.0f);
        r82.i(1.41f, -1.41f);
        r82.h(3.41f, 2.86f);
        r82.c();
        r82.j(12.0f, 18.88f);
        r82.e(-2.01f, -2.58f, -4.8f, -6.74f, -4.98f, -9.59f);
        r82.i(6.92f, 6.92f);
        r82.e(-0.65f, 0.98f, -1.33f, 1.89f, -1.94f, 2.67f);
        r82.c();
        C1627e.a(r47, r82.f6391b, r73);
        C1628f r34 = r47.b();
        T3.A.f6877e = r34;
        r9 = r34;
    L20:
        if (r13 == false) goto L22;
        String r74 = S0.r.q(this.f8363d.b((String) this.f8373s.getValue()), " · ");
    L23:
        if (r10 == null) goto L25;
        String r83 = "Location sharing on";
    L26:
        String r84 = S0.r.q(r74, r83);
        String r92 = K5.f.B0(1, r14).toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r92, "toUpperCase(...)");
        if (r10 == null) goto L29;
        boolean r16 = true;
    L30:
        r12 = false;
        r22 = r10;
        r222 = r11;
        r20 = true;
        r23 = r13;
        r21 = r14;
        r52 = r15;
        G2.j(r14, r84, null, r92, false, r16, null, r15, 0, 84);
        goto L31
    L29:
        r16 = false;
        goto L30
    L25:
        r83 = "Location unavailable";
        goto L26
    L22:
        r74 = "";
        goto L23
    L12:
        if (r15.z() == false) goto L15;
        r15.N();
        goto L81
    }
}
