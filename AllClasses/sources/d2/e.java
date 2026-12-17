package d2;

/* loaded from: classes.dex */
public final class e implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final e f11062a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f11063b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f11064c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final p3.c f11065d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final p3.c f11066e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final p3.c f11067f = null;
    public static final p3.c g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final p3.c f11068h = null;

    static {
        f11062a = new e();
        f11063b = p3.c.b("eventTimeMs");
        f11064c = p3.c.b("eventCode");
        f11065d = p3.c.b("eventUptimeMs");
        f11066e = p3.c.b("sourceExtension");
        f11067f = p3.c.b("sourceExtensionJsonProto3");
        g = p3.c.b("timezoneOffsetSeconds");
        f11068h = p3.c.b("networkConnectionInfo");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r42, Object r52) {
        p3.e r53 = (p3.e) r52;
        l r43 = (l) ((s) r42);
        long r02 = r43.f11092a;
        r53.add(f11063b, r02);
        Integer r03 = r43.f11093b;
        r53.add(f11064c, r03);
        r53.add(f11065d, r43.f11094c);
        r53.add(f11066e, r43.f11095d);
        r53.add(f11067f, r43.f11096e);
        r53.add(g, r43.f11097f);
        r53.add(f11068h, r43.g);
    }
}
