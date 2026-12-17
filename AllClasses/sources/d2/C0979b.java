package d2;

/* renamed from: d2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0979b implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0979b f11046a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f11047b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f11048c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final p3.c f11049d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final p3.c f11050e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final p3.c f11051f = null;
    public static final p3.c g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final p3.c f11052h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final p3.c f11053i = null;
    public static final p3.c j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final p3.c f11054k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final p3.c f11055l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final p3.c f11056m = null;

    static {
        f11046a = new C0979b();
        f11047b = p3.c.b("sdkVersion");
        f11048c = p3.c.b("model");
        f11049d = p3.c.b("hardware");
        f11050e = p3.c.b("device");
        f11051f = p3.c.b("product");
        g = p3.c.b("osBuild");
        f11052h = p3.c.b("manufacturer");
        f11053i = p3.c.b("fingerprint");
        j = p3.c.b("locale");
        f11054k = p3.c.b("country");
        f11055l = p3.c.b("mccMnc");
        f11056m = p3.c.b("applicationBuild");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r32, Object r42) {
        p3.e r43 = (p3.e) r42;
        i r33 = (i) ((AbstractC0978a) r32);
        Integer r02 = r33.f11080a;
        r43.add(f11047b, r02);
        String r03 = r33.f11081b;
        r43.add(f11048c, r03);
        String r04 = r33.f11082c;
        r43.add(f11049d, r04);
        String r05 = r33.f11083d;
        r43.add(f11050e, r05);
        String r06 = r33.f11084e;
        r43.add(f11051f, r06);
        String r07 = r33.f11085f;
        r43.add(g, r07);
        String r08 = r33.g;
        r43.add(f11052h, r08);
        String r09 = r33.f11086h;
        r43.add(f11053i, r09);
        String r010 = r33.f11087i;
        r43.add(j, r010);
        String r011 = r33.j;
        r43.add(f11054k, r011);
        String r012 = r33.f11088k;
        r43.add(f11055l, r012);
        String r34 = r33.f11089l;
        r43.add(f11056m, r34);
    }
}
