package l4;

/* renamed from: l4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1305d {

    /* renamed from: a, reason: collision with root package name */
    public final float f13134a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13135b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13136c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13137d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13138e;

    public C1305d(float r12, float r22, float r32, float r42) {
        this.f13134a = r12;
        this.f13135b = r22;
        this.f13136c = r32;
        this.f13137d = r42;
        float r23 = r22 * r22;
        Math.sqrt(r23 + (r12 * r12));
        float r43 = r42 * r42;
        this.f13138e = (float) Math.sqrt(r43 + (r32 * r32));
    }
}
