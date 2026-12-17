package a2;

import S.C0480l;
import S.C0488p;
import java.util.Iterator;
import o5.C1514n;

/* loaded from: classes.dex */
public final class I implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f7784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f7786c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0622r0 f7787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.a f7788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0602m f7789f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0575f0 f7790l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f7791m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B5.c f7792n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B5.c f7793o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B5.c f7794p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c3 f7795q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f7796r;

    public I(d3 r12, String r22, B5.c r32, C0622r0 r42, B5.a r52, C0602m r6, C0575f0 r7, String r8, B5.c r9, B5.c r10, B5.c r11, c3 r122, String r13) {
        this.f7784a = r12;
        this.f7785b = r22;
        this.f7786c = r32;
        this.f7787d = r42;
        this.f7788e = r52;
        this.f7789f = r6;
        this.f7790l = r7;
        this.f7791m = r8;
        this.f7792n = r9;
        this.f7793o = r10;
        this.f7794p = r11;
        this.f7795q = r122;
        this.f7796r = r13;
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        C0488p r112 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L5;
    L8:
        d3 r122 = this.f7784a;
        if (r122 != null) goto L11;
        int r123 = -1;
    L12:
        Object r22 = C0480l.f6456a;
        C0602m r32 = this.f7789f;
        C0575f0 r42 = this.f7790l;
        c3 r52 = this.f7795q;
        Object r6 = null;
        String r7 = this.f7785b;
        B5.c r8 = this.f7786c;
        switch(r123) {
            case -1: goto L67;
            case 0: goto L14;
            case 1: goto L62;
            case 2: goto L53;
            case 3: goto L48;
            case 4: goto L39;
            case 5: goto L21;
            case 6: goto L16;
            default: goto L14;
        };
    L14:
        r112.T(-1909058439);
        r112.p(false);
        throw new I0.f();
    L16:
        r112.T(-1909010531);
        r112.T(-1909009725);
        boolean r124 = r112.f(r8);
        Object r02 = r112.I();
        if (r124 == true) goto L19;
        if (r02 == r22) goto L19;
    L20:
        r112.p(false);
        K2.h.a(r7, (B5.a) r02, r112, 0, 0);
        r112.p(false);
    L91:
        return C1514n.f14137a;
    L19:
        r02 = new G(r8, 4);
        r112.c0(r02);
        goto L20
    L21:
        r112.T(-1909037580);
        Iterator r125 = r32.f8426d.iterator();
    L22:
        boolean r03 = r125.hasNext();
        String r13 = this.f7796r;
        if (r03 == false) goto L27;
        Object r04 = r125.next();
        if (((C0598l) r04).f8398a.equals(r13) == false) goto L22;
    L28:
        C0598l r05 = (C0598l) r04;
        Iterator r126 = r42.f8280a.iterator();
    L30:
        if (r126.hasNext() == false) goto L34;
        Object r33 = r126.next();
        if (kotlin.jvm.internal.l.c(((C0571e0) r33).f8250a, r13) == false) goto L30;
        r6 = r33;
    L34:
        C0571e0 r14 = (C0571e0) r6;
        r112.T(-1909029489);
        boolean r127 = r112.f(r8) | r112.f(r52);
        Object r34 = r112.I();
        if (r127 == true) goto L37;
        if (r34 == r22) goto L37;
    L38:
        B5.a r43 = (B5.a) r34;
        r112.p(false);
        AbstractC0619q0.a(r05, r14, this.f7785b, this.f7794p, r43, r112, 0);
        r112.p(false);
    L37:
        r34 = new C0566d(r8, r52, 1);
        r112.c0(r34);
        goto L38
    L27:
        r04 = null;
        goto L28
    L39:
        r112.T(-1909046032);
        r112.T(-1909041560);
        B5.c r128 = this.f7793o;
        boolean r06 = r112.f(r128);
        Object r15 = r112.I();
        if (r06 == true) goto L42;
        if (r15 == r22) goto L42;
    L43:
        B5.a r53 = (B5.a) r15;
        r112.p(false);
        r112.T(-1909039709);
        boolean r129 = r112.f(r8);
        Object r07 = r112.I();
        if (r129 == true) goto L46;
        if (r07 == r22) goto L46;
    L47:
        r112.p(false);
        String r1210 = r32.f8425c;
        AbstractC0619q0.b(r32.f8426d, r42, this.f7791m, r1210, this.f7792n, r53, (B5.a) r07, r112, 24576);
        r112.p(false);
    L46:
        r07 = new G(r8, 9);
        r112.c0(r07);
    L42:
        r15 = new G(r128, 8);
        r112.c0(r15);
        goto L43
    L48:
        r112.T(-1909049024);
        r112.T(-1909048404);
        boolean r1211 = r112.f(r8);
        Object r08 = r112.I();
        if (r1211 == true) goto L51;
        if (r08 == r22) goto L51;
    L52:
        r112.p(false);
        I2.b.k((B5.a) r08, r112, 0);
        r112.p(false);
    L51:
        r08 = new G(r8, 7);
        r112.c0(r08);
        goto L52
    L53:
        r112.T(-1909055626);
        r112.T(-1909053231);
        boolean r1212 = r112.f(r8);
        Object r09 = r112.I();
        if (r1212 == true) goto L56;
        if (r09 == r22) goto L56;
    L57:
        B5.a r1213 = (B5.a) r09;
        r112.p(false);
        r112.T(-1909051101);
        boolean r010 = r112.f(r8);
        Object r16 = r112.I();
        if (r010 == true) goto L60;
        if (r16 == r22) goto L60;
    L61:
        r112.p(false);
        I2.b.n(this.f7787d, this.f7788e, r1213, (B5.a) r16, r112, 0);
        r112.p(false);
    L60:
        r16 = new G(r8, 6);
        r112.c0(r16);
    L56:
        r09 = new G(r8, 5);
        r112.c0(r09);
        goto L57
    L62:
        r112.T(-1909058373);
        r112.T(-1909057629);
        boolean r1214 = r112.f(r8);
        Object r011 = r112.I();
        if (r1214 == true) goto L65;
        if (r011 == r22) goto L65;
    L66:
        r112.p(false);
        I2.b.i(r7, (B5.a) r011, r112, 0);
        r112.p(false);
    L65:
        r011 = new G(r8, 0);
        r112.c0(r011);
        goto L66
    L67:
        r112.T(949732643);
        int r1215 = r52.ordinal();
        if (r1215 == 2) goto L88;
        if (r1215 == 3) goto L71;
        r112.T(-1909012557);
        r112.p(false);
    L89:
        r112.p(false);
        goto L91
    L71:
        r112.T(-1909022576);
        r112.T(-1909021108);
        boolean r1216 = r112.f(r8);
        Object r012 = r112.I();
        if (r1216 == true) goto L74;
        if (r012 == r22) goto L74;
    L75:
        B5.a r013 = (B5.a) r012;
        r112.p(false);
        r112.T(-1909018931);
        boolean r1217 = r112.f(r8);
        Object r17 = r112.I();
        if (r1217 == true) goto L78;
        if (r17 == r22) goto L78;
    L79:
        B5.a r18 = (B5.a) r17;
        r112.p(false);
        r112.T(-1909016660);
        boolean r1218 = r112.f(r8);
        Object r35 = r112.I();
        if (r1218 == true) goto L82;
        if (r35 == r22) goto L82;
    L83:
        B5.a r1219 = (B5.a) r35;
        r112.p(false);
        r112.T(-1909014486);
        boolean r36 = r112.f(r8);
        Object r44 = r112.I();
        if (r36 == true) goto L86;
        if (r44 == r22) goto L86;
    L87:
        r112.p(false);
        I2.b.f(r013, r18, r1219, (B5.a) r44, r112, 0);
        r112.p(false);
    L86:
        r44 = new G(r8, 3);
        r112.c0(r44);
    L82:
        r35 = new G(r8, 2);
        r112.c0(r35);
    L78:
        r17 = new G(r8, 1);
        r112.c0(r17);
    L74:
        r012 = new G(r8, 10);
        r112.c0(r012);
        goto L75
    L88:
        r112.T(-1909024920);
        K2.h.a(r7, null, r112, 0, 2);
        r112.p(false);
        goto L89
    L11:
        r123 = H.f7776a[r122.ordinal()];
        goto L12
    L5:
        if (r112.z() == false) goto L8;
        r112.N();
        goto L91
    }
}
