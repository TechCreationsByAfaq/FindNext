package d2;

/* loaded from: classes.dex */
public final class d implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f11059a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f11060b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f11061c = null;

    static {
        f11059a = new d();
        f11060b = p3.c.b("clientType");
        f11061c = p3.c.b("androidClientInfo");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r32, Object r42) {
        p3.e r43 = (p3.e) r42;
        k r33 = (k) ((r) r32);
        r33.getClass();
        q r02 = q.f11107a;
        r43.add(f11060b, r02);
        i r34 = r33.f11091a;
        r43.add(f11061c, r34);
    }
}
