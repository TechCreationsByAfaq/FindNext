package D0;

import o5.C1514n;

/* renamed from: D0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123e extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0123e f1252b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0123e f1253c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0123e f1254d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0123e f1255e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0123e f1256f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C0123e f1257l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final C0123e f1258m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final C0123e f1259n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final C0123e f1260o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final C0123e f1261p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final C0123e f1262q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final C0123e f1263r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final C0123e f1264s = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1265a;

    static {
        f1252b = new C0123e(1, 0);
        f1253c = new C0123e(1, 1);
        f1254d = new C0123e(1, 2);
        f1255e = new C0123e(1, 3);
        f1256f = new C0123e(1, 4);
        f1257l = new C0123e(1, 5);
        f1258m = new C0123e(1, 6);
        f1259n = new C0123e(1, 7);
        f1260o = new C0123e(1, 8);
        f1261p = new C0123e(1, 9);
        f1262q = new C0123e(1, 10);
        f1263r = new C0123e(1, 11);
        f1264s = new C0123e(1, 12);
    }

    public /* synthetic */ C0123e(int r12, int r22) {
        this.f1265a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r7) {
        switch(this.f1265a) {
            case 0: goto L83;
            case 1: goto L78;
            case 2: goto L73;
            case 3: goto L46;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L34;
            case 7: goto L29;
            case 8: goto L24;
            case 9: goto L19;
            case 10: goto L14;
            case 11: goto L9;
            default: goto L4;
        };
    L4:
        F r72 = (F) r7;
        if (r72.E() == false) goto L8;
        r72.C();
    L8:
        return C1514n.f14137a;
    L9:
        F r73 = (F) r7;
        if (r73.E() == false) goto L13;
        F.T(r73, false, 7);
    L13:
        return C1514n.f14137a;
    L14:
        F r74 = (F) r7;
        if (r74.E() == false) goto L18;
        F.R(r74, false, 7);
    L18:
        return C1514n.f14137a;
    L19:
        F r75 = (F) r7;
        if (r75.E() == false) goto L23;
        r75.Q(false);
    L23:
        return C1514n.f14137a;
    L24:
        F r76 = (F) r7;
        if (r76.E() == false) goto L28;
        r76.Q(false);
    L28:
        return C1514n.f14137a;
    L29:
        F r77 = (F) r7;
        if (r77.E() == false) goto L33;
        r77.S(false);
    L33:
        return C1514n.f14137a;
    L34:
        F r78 = (F) r7;
        if (r78.E() == false) goto L38;
        r78.S(false);
    L38:
        return C1514n.f14137a;
    L39:
        kotlin.jvm.internal.l.e(r7, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
        return Boolean.valueOf(!((k0) r7).u());
    L41:
        g0 r79 = (g0) r7;
        if (r79.u() == false) goto L45;
        r79.f1270a.A();
    L45:
        return C1514n.f14137a;
    L46:
        d0 r710 = (d0) r7;
        if (r710.u() == false) goto L72;
        C0140w r02 = r710.f1237E;
        if (r02 != null) goto L51;
        r710.Z0(true);
        goto L72
    L51:
        C0140w r22 = d0.f1232K;
        r22.getClass();
        r22.f1322a = r02.f1322a;
        r22.f1323b = r02.f1323b;
        r22.f1324c = r02.f1324c;
        r22.f1325d = r02.f1325d;
        r710.Z0(true);
        if (r22.f1322a == r02.f1322a) goto L54;
    L60:
        F r711 = r710.f1242q;
        N r03 = r711.f1053C;
        if (r03.f1157n > 0) goto L63;
    L68:
        E0.B r04 = r711.f1070n;
        if (r04 == null) goto L72;
        ((U.d) r04.M.f1190e.f2902b).b(r711);
        r711.f1061K = true;
        r04.H(null);
        goto L72
    L63:
        if (r03.f1156m == false) goto L65;
    L66:
        r711.S(false);
    L67:
        r03.f1161r.j0();
        goto L68
    L65:
        if (r03.f1155l == false) goto L67;
    L54:
        if (r22.f1323b != r02.f1323b) goto L60;
        if (r22.f1324c != r02.f1324c) goto L60;
        if (r22.f1325d != r02.f1325d) goto L60;
    L72:
        return C1514n.f14137a;
    L73:
        i0 r712 = ((d0) r7).f1241I;
        if (r712 == null) goto L77;
        r712.invalidate();
    L77:
        return C1514n.f14137a;
    L78:
        n0 r713 = (n0) r7;
        if (r713.u() == false) goto L82;
        r713.f1298b.g0(r713);
    L82:
        return C1514n.f14137a;
    L83:
        ((C0121c) r7).w0();
        return C1514n.f14137a;
    }
}
