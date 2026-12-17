package Q3;

/* loaded from: classes.dex */
public final class a implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5846a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f5847b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f5848c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final p3.c f5849d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final p3.c f5850e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final p3.c f5851f = null;

    static {
        f5846a = new a();
        f5847b = p3.c.b("rolloutId");
        f5848c = p3.c.b("variantId");
        f5849d = p3.c.b("parameterKey");
        f5850e = p3.c.b("parameterValue");
        f5851f = p3.c.b("templateVersion");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r42, Object r52) {
        p3.e r53 = (p3.e) r52;
        c r43 = (c) ((e) r42);
        String r02 = r43.f5858b;
        r53.add(f5847b, r02);
        String r03 = r43.f5859c;
        r53.add(f5848c, r03);
        r53.add(f5849d, r43.f5860d);
        r53.add(f5850e, r43.f5861e);
        r53.add(f5851f, r43.f5862f);
    }
}
