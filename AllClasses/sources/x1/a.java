package x1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f16793a;

    /* renamed from: b, reason: collision with root package name */
    public int f16794b;

    /* renamed from: c, reason: collision with root package name */
    public float f16795c;

    /* renamed from: d, reason: collision with root package name */
    public float f16796d;

    /* renamed from: e, reason: collision with root package name */
    public long f16797e;

    /* renamed from: f, reason: collision with root package name */
    public long f16798f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public float f16799h;

    /* renamed from: i, reason: collision with root package name */
    public int f16800i;

    public final float a(long r9) {
        if (r9 >= this.f16797e) goto L5;
        return 0.0f;
    L5:
        long r42 = this.g;
        if (r42 < 0) goto L13;
        if (r9 < r42) goto L13;
        float r02 = this.f16799h;
        return (g.b((r9 - r42) / this.f16800i, 0.0f, 1.0f) * r02) + (1.0f - r02);
    L13:
        return g.b((r9 - r0) / this.f16793a, 0.0f, 1.0f) * 0.5f;
    }
}
