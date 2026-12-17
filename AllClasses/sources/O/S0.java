package o;

/* loaded from: classes.dex */
public final class S0 {

    /* renamed from: a, reason: collision with root package name */
    public int f13741a;

    /* renamed from: b, reason: collision with root package name */
    public int f13742b;

    /* renamed from: c, reason: collision with root package name */
    public int f13743c;

    /* renamed from: d, reason: collision with root package name */
    public int f13744d;

    /* renamed from: e, reason: collision with root package name */
    public int f13745e;

    /* renamed from: f, reason: collision with root package name */
    public int f13746f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13747h;

    public final void a(int r32, int r42) {
        this.f13743c = r32;
        this.f13744d = r42;
        this.f13747h = true;
        if (this.g == false) goto L8;
        if (r42 == Integer.MIN_VALUE) goto L6;
        this.f13741a = r42;
    L6:
        if (r32 == Integer.MIN_VALUE) goto L13;
        this.f13742b = r32;
        return;
    L13:
        return;
    L8:
        if (r32 == Integer.MIN_VALUE) goto L10;
        this.f13741a = r32;
    L10:
        if (r42 == Integer.MIN_VALUE) goto L15;
        this.f13742b = r42;
        return;
    }
}
