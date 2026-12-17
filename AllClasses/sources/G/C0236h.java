package G;

import S0.C0510g;
import java.util.List;
import o5.C1514n;
import x.EnumC1865P;

/* renamed from: G.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0236h extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0236h f2473b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0236h f2474c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0236h f2475d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0236h f2476e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0236h f2477f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C0236h f2478l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final C0236h f2479m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final C0236h f2480n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final C0236h f2481o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final C0236h f2482p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final C0236h f2483q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final C0236h f2484r = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2485a;

    static {
        f2473b = new C0236h(1, 0);
        f2474c = new C0236h(1, 1);
        f2475d = new C0236h(1, 2);
        f2476e = new C0236h(1, 3);
        f2477f = new C0236h(1, 4);
        f2478l = new C0236h(1, 5);
        f2479m = new C0236h(1, 6);
        f2480n = new C0236h(1, 7);
        f2481o = new C0236h(1, 8);
        f2482p = new C0236h(1, 9);
        f2483q = new C0236h(1, 10);
        f2484r = new C0236h(1, 11);
    }

    public /* synthetic */ C0236h(int r12, int r22) {
        this.f2485a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        C1514n r02 = C1514n.f14137a;
        switch(this.f2485a) {
            case 0: goto L40;
            case 1: goto L38;
            case 2: goto L36;
            case 3: goto L34;
            case 4: goto L32;
            case 5: goto L30;
            case 6: goto L26;
            case 7: goto L22;
            case 8: goto L18;
            case 9: goto L14;
            case 10: goto L10;
            default: goto L4;
        };
    L4:
        List r102 = (List) r10;
        Object r12 = r102.get(1);
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r12).booleanValue() == false) goto L7;
        EnumC1865P r13 = EnumC1865P.f16471a;
    L8:
        Object r103 = r102.get(0);
        kotlin.jvm.internal.l.e(r103, "null cannot be cast to non-null type kotlin.Float");
        return new w0(r13, ((Float) r103).floatValue());
    L7:
        r13 = EnumC1865P.f16472b;
        goto L8
    L10:
        K.L r104 = (K.L) r10;
        Integer r03 = r104.b();
        if (r03 == null) goto L42;
        int r04 = r03.intValue();
        long r52 = r104.f3194f;
        int r105 = M0.I.f3713c;
        return new C0510g(0, r04 - ((int) (4294967295L & r52)));
    L42:
        return null;
    L14:
        K.L r106 = (K.L) r10;
        Integer r05 = r106.c();
        if (r05 == null) goto L43;
        int r06 = r05.intValue();
        long r53 = r106.f3194f;
        int r107 = M0.I.f3713c;
        return new C0510g(((int) (4294967295L & r53)) - r06, 0);
    L43:
        return null;
    L18:
        K.L r108 = (K.L) r10;
        Integer r07 = r108.d();
        if (r07 == null) goto L44;
        int r08 = r07.intValue();
        long r54 = r108.f3194f;
        int r109 = M0.I.f3713c;
        return new C0510g(0, r08 - ((int) (4294967295L & r54)));
    L44:
        return null;
    L22:
        K.L r1010 = (K.L) r10;
        Integer r09 = r1010.e();
        if (r09 == null) goto L45;
        int r010 = r09.intValue();
        long r55 = r1010.f3194f;
        int r1011 = M0.I.f3713c;
        return new C0510g(((int) (4294967295L & r55)) - r010, 0);
    L45:
        return null;
    L26:
        K.L r1012 = (K.L) r10;
        String r011 = r1012.g.f3739a;
        long r56 = r1012.f3194f;
        int r7 = M0.I.f3713c;
        int r012 = T.m((int) (r56 & 4294967295L), r011);
        if (r012 != (-1)) goto L29;
        return null;
    L29:
        return new C0510g(0, r012 - ((int) (4294967295L & r1012.f3194f)));
    L30:
        K.L r1013 = (K.L) r10;
        long r57 = r1013.f3194f;
        int r14 = M0.I.f3713c;
        int r22 = (int) (4294967295L & r57);
        return new C0510g(((int) (r57 & 4294967295L)) - T.p(r22, r1013.g.f3739a), 0);
    L32:
        u.L r1014 = (u.L) r10;
        r1014.f15630a = 1000;
        r1014.a(Float.valueOf(1.0f), 0);
        r1014.a(Float.valueOf(1.0f), 499);
        r1014.a(Float.valueOf(0.0f), 500);
        r1014.a(Float.valueOf(0.0f), 999);
        return r02;
    L34:
        S0.B r1015 = (S0.B) r10;
        return r02;
    L36:
        B0.N r1016 = (B0.N) r10;
        return r02;
    L38:
        B0.N r1017 = (B0.N) r10;
        return r02;
    L40:
        M0.G r1018 = (M0.G) r10;
        return r02;
    }
}
