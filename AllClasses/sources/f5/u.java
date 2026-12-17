package f5;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Y5.g f12101a;

    /* renamed from: b, reason: collision with root package name */
    public int f12102b;

    /* renamed from: c, reason: collision with root package name */
    public int f12103c;

    public u(Y5.g r12, int r22) {
        this.f12101a = r12;
        this.f12102b = r22;
    }

    public final void a(byte[] r22, int r32, int r42) {
        this.f12101a.G(r22, r32, r42);
        this.f12102b -= r42;
        this.f12103c += r42;
    }
}
