package u;

import a.AbstractC0552a;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;
import o5.C1514n;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final g0 f15749b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final g0 f15750c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f15751d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final g0 f15752e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f15753f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final g0 f15754l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final g0 f15755m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final g0 f15756n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final g0 f15757o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final g0 f15758p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final g0 f15759q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final g0 f15760r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final g0 f15761s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final g0 f15762t = null;

    /* renamed from: u, reason: collision with root package name */
    public static final g0 f15763u = null;

    /* renamed from: v, reason: collision with root package name */
    public static final g0 f15764v = null;

    /* renamed from: w, reason: collision with root package name */
    public static final g0 f15765w = null;

    /* renamed from: x, reason: collision with root package name */
    public static final g0 f15766x = null;

    /* renamed from: y, reason: collision with root package name */
    public static final g0 f15767y = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15768a;

    static {
        f15749b = new g0(1, 0);
        f15750c = new g0(1, 1);
        f15751d = new g0(1, 2);
        f15752e = new g0(1, 3);
        f15753f = new g0(1, 4);
        f15754l = new g0(1, 5);
        f15755m = new g0(1, 6);
        f15756n = new g0(1, 7);
        f15757o = new g0(1, 8);
        f15758p = new g0(1, 9);
        f15759q = new g0(1, 10);
        f15760r = new g0(1, 11);
        f15761s = new g0(1, 12);
        f15762t = new g0(1, 13);
        f15763u = new g0(1, 14);
        f15764v = new g0(1, 15);
        f15765w = new g0(1, 16);
        f15766x = new g0(1, 17);
        f15767y = new g0(1, 18);
    }

    public /* synthetic */ g0(int r12, int r22) {
        this.f15768a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r7) {
        switch(this.f15768a) {
            case 0: goto L47;
            case 1: goto L45;
            case 2: goto L43;
            case 3: goto L42;
            case 4: goto L40;
            case 5: goto L38;
            case 6: goto L36;
            case 7: goto L33;
            case 8: goto L31;
            case 9: goto L29;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L14;
            case 14: goto L12;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L4;
        };
    L4:
        C1762o r72 = (C1762o) r7;
        return new C1246f(AbstractC0552a.r(r72.f15806a, r72.f15807b));
    L6:
        long r02 = ((C1246f) r7).f12886a;
        return new C1762o(C1246f.d(r02), C1246f.b(r02));
    L8:
        C1764q r73 = (C1764q) r7;
        return new C1244d(r73.f15811a, r73.f15812b, r73.f15813c, r73.f15814d);
    L10:
        C1244d r74 = (C1244d) r7;
        return new C1764q(r74.f12875a, r74.f12876b, r74.f12877c, r74.f12878d);
    L12:
        C1762o r75 = (C1762o) r7;
        return new C1243c(I2.b.j(r75.f15806a, r75.f15807b));
    L14:
        long r03 = ((C1243c) r7).f12873a;
        return new C1762o(C1243c.d(r03), C1243c.e(r03));
    L20:
        C1762o r76 = (C1762o) r7;
        int r04 = Math.round(r76.f15806a);
        int r12 = 0;
        if (r04 >= 0) goto L23;
        r04 = 0;
    L23:
        int r77 = Math.round(r76.f15807b);
        if (r77 < 0) goto L28;
        r12 = r77;
    L28:
        return new Y0.j(I2.b.g(r04, r12));
    L29:
        long r05 = ((Y0.j) r7).f7359a;
        return new C1762o((int) (r05 >> 32), (int) (r05 & 4294967295L));
    L31:
        C1762o r78 = (C1762o) r7;
        return new Y0.h(D5.b.a(Math.round(r78.f15806a), Math.round(r78.f15807b)));
    L33:
        long r06 = ((Y0.h) r7).f7353a;
        return new C1762o((int) (r06 >> 32), (int) (r06 & 4294967295L));
    L43:
        C1762o r79 = (C1762o) r7;
        float r07 = r79.f15806a;
        float r710 = r79.f15807b;
        return new Y0.f((Float.floatToRawIntBits(r07) << 32) | (Float.floatToRawIntBits(r710) & 4294967295L));
    L45:
        long r08 = ((Y0.f) r7).f7351a;
        return new C1762o(Float.intBitsToFloat((int) (r08 >> 32)), Float.intBitsToFloat((int) (r08 & 4294967295L)));
    L47:
        ((B5.a) r7).invoke();
        return C1514n.f14137a;
    L17:
        return Integer.valueOf((int) ((C1761n) r7).f15797a);
    L19:
        return new C1761n(((Number) r7).intValue());
    L36:
        return Float.valueOf(((C1761n) r7).f15797a);
    L38:
        return new C1761n(((Number) r7).floatValue());
    L40:
        return new Y0.e(((C1761n) r7).f15797a);
    L42:
        return new C1761n(((Y0.e) r7).f7350a);
    }
}
