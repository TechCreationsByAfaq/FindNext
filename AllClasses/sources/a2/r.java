package a2;

import S.C0488p;
import a.AbstractC0552a;
import e0.C1003n;
import java.util.ArrayList;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r0.C1632j;
import r0.C1635m;
import r0.C1636n;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class r implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final r f8521b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final r f8522c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final r f8523d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final r f8524e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final r f8525f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final r f8526l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final r f8527m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final r f8528n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final r f8529o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final r f8530p = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8531a;

    static {
        f8521b = new r(0);
        f8522c = new r(1);
        f8523d = new r(2);
        f8524e = new r(3);
        f8525f = new r(4);
        f8526l = new r(5);
        f8527m = new r(6);
        f8528n = new r(7);
        f8529o = new r(8);
        f8530p = new r(9);
    }

    public /* synthetic */ r(int r12) {
        this.f8531a = r12;
    }

    @Override // B5.e
    public final Object invoke(Object r48, Object r49) {
        C1514n r12 = C1514n.f14137a;
        switch(this.f8531a) {
            case 0: goto L84;
            case 1: goto L76;
            case 2: goto L64;
            case 3: goto L56;
            case 4: goto L48;
            case 5: goto L40;
            case 6: goto L28;
            case 7: goto L20;
            case 8: goto L12;
            default: goto L4;
        };
    L4:
        C0488p r22 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L7;
    L10:
        P.r1.b("+923001234567", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r22, 6, 0, 131070);
    L11:
        return r12;
    L7:
        if (r22.z() == false) goto L10;
        r22.N();
        goto L11
    L12:
        C0488p r43 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L15;
    L18:
        P.r1.b("My number with country code", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r43, 6, 0, 131070);
    L19:
        return r12;
    L15:
        if (r43.z() == false) goto L18;
        r43.N();
        goto L19
    L20:
        C0488p r21 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L23;
    L26:
        P.r1.b("Map pin", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r21, 6, 0, 131070);
    L27:
        return r12;
    L23:
        if (r21.z() == false) goto L26;
        r21.N();
        goto L27
    L28:
        C0488p r30 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L31;
    L34:
        C1628f r23 = AbstractC1693g.f15464a;
        if (r23 == null) goto L37;
        C1628f r25 = r23;
    L38:
        P.Z.a(r25, "Back", androidx.compose.foundation.layout.c.i(C1003n.f11167a, 32), X0.f8099a, r30, 3504, 0);
    L39:
        return r12;
    L37:
        C1627e r24 = new C1627e("Outlined.ChevronLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r52 = AbstractC1619G.f15121a;
        l0.U r53 = new l0.U(C1292u.f13066b);
        ArrayList r6 = new ArrayList(32);
        r6.add(new C1636n(15.41f, 7.41f));
        r6.add(new C1635m(14.0f, 6.0f));
        r6.add(new r0.u(-6.0f, 6.0f));
        r6.add(new r0.u(6.0f, 6.0f));
        r6.add(new r0.u(1.41f, -1.41f));
        r6.add(new C1635m(10.83f, 12.0f));
        r6.add(new r0.u(4.58f, -4.59f));
        r6.add(C1632j.f15217c);
        C1627e.a(r24, r6, r53);
        C1628f r02 = r24.b();
        AbstractC1693g.f15464a = r02;
        r25 = r02;
        goto L38
    L31:
        if (r30.z() == false) goto L34;
        r30.N();
        goto L39
    L40:
        C0488p r212 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L43;
    L46:
        P.r1.b("Enter 20-character code", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r212, 6, 0, 131070);
    L47:
        return r12;
    L43:
        if (r212.z() == false) goto L46;
        r212.N();
        goto L47
    L48:
        C0488p r42 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L51;
    L54:
        P.r1.b("This removes their membership and shared location. This account cannot rejoin with the same circle code.", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r42, 6, 0, 131070);
    L55:
        return r12;
    L51:
        if (r42.z() == false) goto L54;
        r42.N();
        goto L55
    L56:
        C0488p r213 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L59;
    L62:
        P.r1.b("Place name", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r213, 6, 0, 131070);
    L63:
        return r12;
    L59:
        if (r213.z() == false) goto L62;
        r213.N();
        goto L63
    L64:
        C0488p r302 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L67;
    L70:
        C1628f r26 = AbstractC0552a.f7631f;
        if (r26 == null) goto L73;
        C1628f r252 = r26;
    L74:
        P.Z.a(r252, null, null, 0, r302, 48, 12);
    L75:
        return r12;
    L73:
        C1627e r27 = new C1627e("Outlined.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r44 = AbstractC1619G.f15121a;
        l0.U r45 = new l0.U(C1292u.f13066b);
        S.P0 r54 = new S.P0(4);
        r54.j(15.5f, 14.0f);
        r54.g(-0.79f);
        r54.i(-0.28f, -0.27f);
        r54.d(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        r54.d(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        r54.k(3.0f, 5.91f, 3.0f, 9.5f);
        r54.k(5.91f, 16.0f, 9.5f, 16.0f);
        r54.e(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        r54.i(0.27f, 0.28f);
        r54.n(0.79f);
        r54.i(5.0f, 4.99f);
        r54.h(20.49f, 19.0f);
        r54.i(-4.99f, -5.0f);
        r54.c();
        r54.j(9.5f, 14.0f);
        r54.d(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        r54.k(7.01f, 5.0f, 9.5f, 5.0f);
        r54.k(14.0f, 7.01f, 14.0f, 9.5f);
        r54.k(11.99f, 14.0f, 9.5f, 14.0f);
        r54.c();
        C1627e.a(r27, r54.f6391b, r45);
        C1628f r03 = r27.b();
        AbstractC0552a.f7631f = r03;
        r252 = r03;
        goto L74
    L67:
        if (r302.z() == false) goto L70;
        r302.N();
        goto L75
    L76:
        C0488p r214 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L79;
    L82:
        P.r1.b("Search country or code", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r214, 6, 0, 131070);
    L83:
        return r12;
    L79:
        if (r214.z() == false) goto L82;
        r214.N();
        goto L83
    L84:
        C0488p r422 = (C0488p) r48;
        if ((((Number) r49).intValue() & 3) == 2) goto L87;
    L90:
        P.r1.b("Enter mobile number", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r422, 6, 0, 131070);
    L91:
        return r12;
    L87:
        if (r422.z() == false) goto L90;
        r422.N();
        goto L91
    }
}
