package d2;

/* loaded from: classes.dex */
public final class g implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final g f11076a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f11077b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f11078c = null;

    static {
        f11076a = new g();
        f11077b = p3.c.b("networkType");
        f11078c = p3.c.b("mobileSubtype");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r32, Object r42) {
        p3.e r43 = (p3.e) r42;
        o r33 = (o) ((w) r32);
        v r02 = r33.f11105a;
        r43.add(f11077b, r02);
        r43.add(f11078c, r33.f11106b);
    }
}
