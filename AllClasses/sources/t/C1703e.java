package t;

/* renamed from: t.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1703e {

    /* renamed from: a, reason: collision with root package name */
    public final float f15479a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15480b;

    public C1703e(float r12, Y0.b r22) {
        this.f15479a = r12;
        float r13 = r22.b();
        float r23 = AbstractC1704f.f15481a;
        this.f15480b = ((r13 * 386.0878f) * 160.0f) * 0.84f;
    }

    public final C1702d a(float r10) {
        double r02 = b(r10);
        double r22 = AbstractC1704f.f15481a;
        double r42 = r22 - 1.0d;
        return new C1702d(r10, (float) (Math.exp((r22 / r42) * r02) * (this.f15479a * this.f15480b)), (long) (Math.exp(r02 / r42) * 1000.0d));
    }

    public final double b(float r6) {
        float[] r02 = AbstractC1700b.f15474a;
        return Math.log((Math.abs(r6) * 0.35f) / (this.f15479a * this.f15480b));
    }
}
