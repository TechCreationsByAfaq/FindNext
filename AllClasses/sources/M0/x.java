package M0;

import b0.C0714b;
import java.util.ArrayList;
import java.util.List;
import k0.C1243c;
import l0.C1292u;
import l0.M;
import l0.Q;
import p5.AbstractC1546l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: A, reason: collision with root package name */
    public static final x f3794A = null;

    /* renamed from: B, reason: collision with root package name */
    public static final x f3795B = null;

    /* renamed from: b, reason: collision with root package name */
    public static final x f3796b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final x f3797c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final x f3798d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final x f3799e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final x f3800f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final x f3801l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final x f3802m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final x f3803n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final x f3804o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final x f3805p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final x f3806q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final x f3807r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final x f3808s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final x f3809t = null;

    /* renamed from: u, reason: collision with root package name */
    public static final x f3810u = null;

    /* renamed from: v, reason: collision with root package name */
    public static final x f3811v = null;

    /* renamed from: w, reason: collision with root package name */
    public static final x f3812w = null;

    /* renamed from: x, reason: collision with root package name */
    public static final x f3813x = null;

    /* renamed from: y, reason: collision with root package name */
    public static final x f3814y = null;

    /* renamed from: z, reason: collision with root package name */
    public static final x f3815z = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3816a;

    static {
        f3796b = new x(2, 0);
        f3797c = new x(2, 1);
        f3798d = new x(2, 2);
        f3799e = new x(2, 3);
        f3800f = new x(2, 4);
        f3801l = new x(2, 5);
        f3802m = new x(2, 6);
        f3803n = new x(2, 7);
        f3804o = new x(2, 8);
        f3805p = new x(2, 9);
        f3806q = new x(2, 10);
        f3807r = new x(2, 11);
        f3808s = new x(2, 12);
        f3809t = new x(2, 13);
        f3810u = new x(2, 14);
        f3811v = new x(2, 15);
        f3812w = new x(2, 16);
        f3813x = new x(2, 17);
        f3814y = new x(2, 18);
        f3815z = new x(2, 19);
        f3794A = new x(2, 20);
        f3795B = new x(2, 21);
    }

    public /* synthetic */ x(int r12, int r22) {
        this.f3816a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r17, Object r18) {
        int r52 = 0;
        switch(this.f3816a) {
            case 0: goto L89;
            case 1: goto L85;
            case 2: goto L53;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L44;
            case 6: goto L42;
            case 7: goto L40;
            case 8: goto L36;
            case 9: goto L34;
            case 10: goto L29;
            case 11: goto L27;
            case 12: goto L25;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L13;
            case 19: goto L8;
            case 20: goto L6;
            default: goto L4;
        };
    L4:
        C0714b r02 = (C0714b) r17;
        String r03 = ((L) r18).f3720a;
        I.v r12 = A.f3655a;
        return r03;
    L6:
        C0714b r04 = (C0714b) r17;
        String r05 = ((K) r18).f3719a;
        I.v r13 = A.f3655a;
        return r05;
    L8:
        C0714b r06 = (C0714b) r17;
        long r07 = ((Y0.m) r18).f7366a;
        if (Y0.m.a(r07, Y0.m.f7365c) == true) goto L96;
        Float r22 = Float.valueOf(Y0.m.c(r07));
        I.v r7 = A.f3655a;
        return AbstractC1546l.b0(new Object[]{r22, new Y0.n(Y0.m.b(r07))});
    L96:
        return Boolean.FALSE;
    L13:
        C0714b r08 = (C0714b) r17;
        long r09 = ((I) r18).f3714a;
        int r23 = I.f3713c;
        Integer r24 = Integer.valueOf((int) (r09 >> 32));
        I.v r72 = A.f3655a;
        return AbstractC1546l.b0(new Integer[]{r24, Integer.valueOf((int) (r09 & 4294967295L))});
    L15:
        C0714b r010 = (C0714b) r17;
        H r73 = (H) r18;
        B r8 = r73.f3708a;
        I.v r9 = A.f3661h;
        return AbstractC1546l.b0(new Object[]{A.a(r8, r9, r010), A.a(r73.f3709b, r9, r010), A.a(r73.f3710c, r9, r010), A.a(r73.f3711d, r9, r010)});
    L17:
        C0714b r011 = (C0714b) r17;
        X0.p r14 = (X0.p) r18;
        Y0.m r25 = new Y0.m(r14.f7285a);
        z r74 = A.f3669q;
        return AbstractC1546l.b0(new Object[]{A.a(r25, r74, r011), A.a(new Y0.m(r14.f7286b), r74, r011)});
    L19:
        C0714b r012 = (C0714b) r17;
        X0.o r013 = (X0.o) r18;
        return AbstractC1546l.b0(new Float[]{Float.valueOf(r013.f7282a), Float.valueOf(r013.f7283b)});
    L21:
        C0714b r014 = (C0714b) r17;
        return Integer.valueOf(((X0.j) r18).f7276a);
    L23:
        C0714b r75 = (C0714b) r17;
        B r82 = (B) r18;
        C1292u r11 = new C1292u(r82.f3673a.b());
        z r92 = A.f3668p;
        Object r10 = A.a(r11, r92, r75);
        Y0.m r112 = new Y0.m(r82.f3674b);
        z r122 = A.f3669q;
        Object r113 = A.a(r112, r122, r75);
        R0.k r132 = R0.k.f6244b;
        Object r133 = A.a(r82.f3675c, A.f3665m, r75);
        Object r015 = A.a(new Y0.m(r82.f3679h), r122, r75);
        Object r15 = A.a(r82.f3680i, A.f3666n, r75);
        Object r123 = A.a(r82.j, A.f3663k, r75);
        T0.b r152 = T0.b.f6861c;
        Object r26 = A.a(r82.f3681k, A.f3671s, r75);
        Object r32 = A.a(new C1292u(r82.f3682l), r92, r75);
        Object r42 = A.a(r82.f3683m, A.j, r75);
        Q r93 = Q.f13018d;
        Object r76 = A.a(r82.f3684n, A.f3667o, r75);
        String r94 = r82.g;
        return AbstractC1546l.b0(new Object[]{r10, r113, r133, r82.f3676d, r82.f3677e, -1, r94, r015, r15, r123, r26, r32, r42, r76});
    L25:
        C0714b r016 = (C0714b) r17;
        Q r16 = (Q) r18;
        return AbstractC1546l.b0(new Object[]{A.a(new C1292u(r16.f13019a), A.f3668p, r016), A.a(new C1243c(r16.f13020b), A.f3670r, r016), Float.valueOf(r16.f13021c)});
    L27:
        C0714b r017 = (C0714b) r17;
        s r19 = (s) r18;
        X0.i r33 = new X0.i(r19.f3779a);
        I.v r27 = A.f3655a;
        X0.k r28 = new X0.k(r19.f3780b);
        Object r43 = A.a(new Y0.m(r19.f3781c), A.f3669q, r017);
        X0.p r6 = X0.p.f7284c;
        return AbstractC1546l.b0(new Object[]{r33, r28, r43, A.a(r19.f3782d, A.f3664l, r017)});
    L29:
        C0714b r018 = (C0714b) r17;
        long r019 = ((C1243c) r18).f12873a;
        if (C1243c.b(r019, 9205357640488583168L) == true) goto L97;
        Float r29 = Float.valueOf(C1243c.d(r019));
        I.v r34 = A.f3655a;
        return AbstractC1546l.b0(new Float[]{r29, Float.valueOf(C1243c.e(r019))});
    L97:
        return Boolean.FALSE;
    L34:
        C0714b r020 = (C0714b) r17;
        return ((T0.a) r18).f6860a.toLanguageTag();
    L36:
        C0714b r021 = (C0714b) r17;
        List r110 = ((T0.b) r18).f6862a;
        ArrayList r210 = new ArrayList(r110.size());
        int r35 = r110.size();
    L37:
        if (r52 >= r35) goto L39;
        r210.add(A.a((T0.a) r110.get(r52), A.f3672t, r021));
        r52 = r52 + 1;
        goto L37
    L39:
        return r210;
    L40:
        C0332k r111 = (C0332k) r18;
        String r211 = r111.f3754a;
        I.v r36 = A.f3662i;
        return AbstractC1546l.b0(new Object[]{r211, A.a(r111.f3755b, r36, (C0714b) r17)});
    L42:
        C0714b r022 = (C0714b) r17;
        return Integer.valueOf(((R0.k) r18).f6251a);
    L44:
        C0714b r023 = (C0714b) r17;
        long r024 = ((C1292u) r18).f13072a;
        if (r024 != 16) goto L48;
        return Boolean.FALSE;
    L48:
        return Integer.valueOf(M.D(r024));
    L49:
        C0331j r114 = (C0331j) r18;
        String r212 = r114.f3752a;
        I.v r37 = A.f3662i;
        return AbstractC1546l.b0(new Object[]{r212, A.a(r114.f3753b, r37, (C0714b) r17)});
    L51:
        C0714b r025 = (C0714b) r17;
        return Float.valueOf(((X0.a) r18).f7256a);
    L53:
        C0714b r026 = (C0714b) r17;
        C0325d r115 = (C0325d) r18;
        Object r213 = r115.f3735a;
        if ((r213 instanceof s) == false) goto L57;
        EnumC0329h r214 = EnumC0329h.f3744a;
    L72:
        int r38 = r214.ordinal();
        Object r44 = r115.f3735a;
        switch(r38) {
            case 0: goto L82;
            case 1: goto L81;
            case 2: goto L80;
            case 3: goto L79;
            case 4: goto L78;
            case 5: goto L77;
            case 6: goto L76;
            default: goto L75;
        };
    L76:
        I.v r027 = A.f3655a;
    L84:
        return AbstractC1546l.b0(new Object[]{r214, r44, Integer.valueOf(r115.f3736b), Integer.valueOf(r115.f3737c), r115.f3738d});
    L77:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
        r44 = A.a((C0331j) r44, A.f3660f, r026);
        goto L84
    L78:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        r44 = A.a((C0332k) r44, A.f3659e, r026);
        goto L84
    L79:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
        r44 = A.a((K) r44, A.f3658d, r026);
        goto L84
    L80:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
        r44 = A.a((L) r44, A.f3657c, r026);
        goto L84
    L81:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
        r44 = A.a((B) r44, A.f3661h, r026);
        goto L84
    L82:
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
        r44 = A.a((s) r44, A.g, r026);
        goto L84
    L75:
        throw new I0.f();
    L57:
        if ((r213 instanceof B) == false) goto L60;
        r214 = EnumC0329h.f3745b;
        goto L72
    L60:
        if ((r213 instanceof L) == false) goto L63;
        r214 = EnumC0329h.f3746c;
        goto L72
    L63:
        if ((r213 instanceof K) == false) goto L66;
        r214 = EnumC0329h.f3747d;
        goto L72
    L66:
        if ((r213 instanceof C0332k) == false) goto L69;
        r214 = EnumC0329h.f3748e;
        goto L72
    L69:
        if ((r213 instanceof C0331j) == false) goto L71;
        r214 = EnumC0329h.f3749f;
        goto L72
    L71:
        r214 = EnumC0329h.f3750l;
        goto L72
    L85:
        C0714b r028 = (C0714b) r17;
        List r116 = (List) r18;
        ArrayList r215 = new ArrayList(r116.size());
        int r39 = r116.size();
    L86:
        if (r52 >= r39) goto L88;
        r215.add(A.a((C0325d) r116.get(r52), A.f3656b, r028));
        r52 = r52 + 1;
        goto L86
    L88:
        return r215;
    L89:
        C0714b r029 = (C0714b) r17;
        C0327f r117 = (C0327f) r18;
        String r216 = r117.f3739a;
        I.v r310 = A.f3655a;
        List r311 = r117.a();
        I.v r45 = A.f3655a;
        Object r312 = A.a(r311, r45, r029);
        Object r62 = r117.f3741c;
        if (r62 != null) goto L93;
        r62 = C1553s.f14914a;
    L93:
        return AbstractC1546l.b0(new Object[]{r216, r312, A.a(r62, r45, r029), A.a(r117.f3742d, r45, r029)});
    }
}
