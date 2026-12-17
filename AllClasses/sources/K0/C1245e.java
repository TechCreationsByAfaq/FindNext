package k0;

import S0.r;

/* renamed from: k0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1245e {

    /* renamed from: a, reason: collision with root package name */
    public final float f12879a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12880b;

    /* renamed from: c, reason: collision with root package name */
    public final float f12881c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12882d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12883e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12884f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12885h;

    static {
        long r02 = AbstractC1241a.f12867a;
        v0.c.a(AbstractC1241a.b(r02), AbstractC1241a.c(r02));
    }

    public C1245e(float r12, float r22, float r32, float r42, long r52, long r7, long r9, long r11) {
        this.f12879a = r12;
        this.f12880b = r22;
        this.f12881c = r32;
        this.f12882d = r42;
        this.f12883e = r52;
        this.f12884f = r7;
        this.g = r9;
        this.f12885h = r11;
    }

    public final float a() {
        return this.f12882d - this.f12880b;
    }

    public final float b() {
        return this.f12881c - this.f12879a;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1245e) == true) goto L8;
        return false;
    L8:
        C1245e r82 = (C1245e) r8;
        float r12 = r82.f12879a;
        if (Float.compare(this.f12879a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f12880b, r82.f12880b) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f12881c, r82.f12881c) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f12882d, r82.f12882d) == 0) goto L21;
        return false;
    L21:
        if (AbstractC1241a.a(this.f12883e, r82.f12883e) == true) goto L24;
        return false;
    L24:
        if (AbstractC1241a.a(this.f12884f, r82.f12884f) == true) goto L27;
        return false;
    L27:
        if (AbstractC1241a.a(this.g, r82.g) == true) goto L30;
        return false;
    L30:
        if (AbstractC1241a.a(this.f12885h, r82.f12885h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f12879a) * 31;
        int r03 = f5.f.o(this.f12880b, r02, 31);
        int r04 = f5.f.o(this.f12881c, r03, 31);
        int r05 = f5.f.o(this.f12882d, r04, 31);
        long r22 = this.f12883e;
        int r23 = (((int) (r22 ^ (r22 >>> 32))) + r05) * 31;
        long r52 = this.f12884f;
        int r06 = (((int) (r52 ^ (r52 >>> 32))) + r23) * 31;
        long r24 = this.g;
        int r25 = (((int) (r24 ^ (r24 >>> 32))) + r06) * 31;
        long r07 = this.f12885h;
        return ((int) (r07 ^ (r07 >>> 32))) + r25;
    }

    public final String toString() {
        String r02 = D5.b.R(this.f12879a) + ", " + D5.b.R(this.f12880b) + ", " + D5.b.R(this.f12881c) + ", " + D5.b.R(this.f12882d);
        long r12 = this.f12883e;
        long r32 = this.f12884f;
        boolean r52 = AbstractC1241a.a(r12, r32);
        long r8 = this.g;
        long r10 = this.f12885h;
        if (r52 == true) goto L5;
    L14:
        StringBuilder r03 = r.v("RoundRect(rect=", r02, ", topLeft=");
        r03.append(AbstractC1241a.d(r12));
        r03.append(", topRight=");
        r03.append(AbstractC1241a.d(r32));
        r03.append(", bottomRight=");
        r03.append(AbstractC1241a.d(r8));
        r03.append(", bottomLeft=");
        r03.append(AbstractC1241a.d(r10));
        r03.append(')');
        return r03.toString();
    L5:
        if (AbstractC1241a.a(r32, r8) == false) goto L14;
        if (AbstractC1241a.a(r8, r10) == false) goto L14;
        if (AbstractC1241a.b(r12) != AbstractC1241a.c(r12)) goto L12;
        StringBuilder r04 = r.v("RoundRect(rect=", r02, ", radius=");
        r04.append(D5.b.R(AbstractC1241a.b(r12)));
        r04.append(')');
        return r04.toString();
    L12:
        StringBuilder r05 = r.v("RoundRect(rect=", r02, ", x=");
        r05.append(D5.b.R(AbstractC1241a.b(r12)));
        r05.append(", y=");
        r05.append(D5.b.R(AbstractC1241a.c(r12)));
        r05.append(')');
        return r05.toString();
    }
}
