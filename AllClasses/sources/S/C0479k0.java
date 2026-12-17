package S;

/* renamed from: S.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0479k0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0477j0 f6450a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6451b;

    /* renamed from: c, reason: collision with root package name */
    public final F0 f6452c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6453d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f6454e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6455f;

    public C0479k0(AbstractC0477j0 r12, Object r22, boolean r32, F0 r42, boolean r52) {
        this.f6450a = r12;
        this.f6451b = r32;
        this.f6452c = r42;
        this.f6453d = r52;
        this.f6454e = r22;
        this.f6455f = true;
    }

    public final Object a() {
        if (this.f6451b == true) goto L11;
        Object r02 = this.f6454e;
        if (r02 != null) goto L8;
        C0464d.y("Unexpected form of a provided value");
        throw null;
    L8:
        return r02;
    L11:
        return null;
    }
}
