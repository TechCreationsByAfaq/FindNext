package k0;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1242b {

    /* renamed from: a, reason: collision with root package name */
    public float f12869a;

    /* renamed from: b, reason: collision with root package name */
    public float f12870b;

    /* renamed from: c, reason: collision with root package name */
    public float f12871c;

    /* renamed from: d, reason: collision with root package name */
    public float f12872d;

    public final void a(float r22, float r32, float r42, float r52) {
        this.f12869a = Math.max(r22, this.f12869a);
        this.f12870b = Math.max(r32, this.f12870b);
        this.f12871c = Math.min(r42, this.f12871c);
        this.f12872d = Math.min(r52, this.f12872d);
    }

    public final boolean b() {
        if (this.f12869a < this.f12871c) goto L5;
    L8:
        return true;
    L5:
        if (this.f12870b >= this.f12872d) goto L8;
        return false;
    }

    public final String toString() {
        return "MutableRect(" + D5.b.R(this.f12869a) + ", " + D5.b.R(this.f12870b) + ", " + D5.b.R(this.f12871c) + ", " + D5.b.R(this.f12872d) + ')';
    }
}
