package m0;

/* renamed from: m0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351r {

    /* renamed from: a, reason: collision with root package name */
    public final double f13386a;

    /* renamed from: b, reason: collision with root package name */
    public final double f13387b;

    /* renamed from: c, reason: collision with root package name */
    public final double f13388c;

    /* renamed from: d, reason: collision with root package name */
    public final double f13389d;

    /* renamed from: e, reason: collision with root package name */
    public final double f13390e;

    /* renamed from: f, reason: collision with root package name */
    public final double f13391f;
    public final double g;

    public /* synthetic */ C1351r(double r16, double r18, double r20, double r22, double r24) {
        this(r16, r18, r20, r22, r24, 0.0d, 0.0d);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1351r) == true) goto L8;
        return false;
    L8:
        C1351r r82 = (C1351r) r8;
        double r32 = r82.f13386a;
        if (Double.compare(this.f13386a, r32) == 0) goto L12;
        return false;
    L12:
        if (Double.compare(this.f13387b, r82.f13387b) == 0) goto L15;
        return false;
    L15:
        if (Double.compare(this.f13388c, r82.f13388c) == 0) goto L18;
        return false;
    L18:
        if (Double.compare(this.f13389d, r82.f13389d) == 0) goto L21;
        return false;
    L21:
        if (Double.compare(this.f13390e, r82.f13390e) == 0) goto L24;
        return false;
    L24:
        if (Double.compare(this.f13391f, r82.f13391f) == 0) goto L27;
        return false;
    L27:
        if (Double.compare(this.g, r82.g) == 0) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        long r02 = Double.doubleToLongBits(this.f13386a);
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        long r32 = Double.doubleToLongBits(this.f13387b);
        int r04 = (r03 + ((int) (r32 ^ (r32 >>> 32)))) * 31;
        long r33 = Double.doubleToLongBits(this.f13388c);
        int r05 = (r04 + ((int) (r33 ^ (r33 >>> 32)))) * 31;
        long r34 = Double.doubleToLongBits(this.f13389d);
        int r06 = (r05 + ((int) (r34 ^ (r34 >>> 32)))) * 31;
        long r35 = Double.doubleToLongBits(this.f13390e);
        int r07 = (r06 + ((int) (r35 ^ (r35 >>> 32)))) * 31;
        long r36 = Double.doubleToLongBits(this.f13391f);
        int r08 = (r07 + ((int) (r36 ^ (r36 >>> 32)))) * 31;
        long r37 = Double.doubleToLongBits(this.g);
        return r08 + ((int) ((r37 >>> 32) ^ r37));
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f13386a + ", a=" + this.f13387b + ", b=" + this.f13388c + ", c=" + this.f13389d + ", d=" + this.f13390e + ", e=" + this.f13391f + ", f=" + this.g + ')';
    }

    public C1351r(double r22, double r42, double r6, double r8, double r10, double r12, double r14) {
        this.f13386a = r22;
        this.f13387b = r42;
        this.f13388c = r6;
        this.f13389d = r8;
        this.f13390e = r10;
        this.f13391f = r12;
        this.g = r14;
        if (Double.isNaN(r42) == true) goto L60;
        if (Double.isNaN(r6) == true) goto L60;
        if (Double.isNaN(r8) == true) goto L60;
        if (Double.isNaN(r10) == true) goto L60;
        if (Double.isNaN(r12) == true) goto L60;
        if (Double.isNaN(r14) == true) goto L60;
        if (Double.isNaN(r22) == true) goto L60;
        if (r10 < 0.0d) goto L58;
        if (r10 > 1.0d) goto L58;
        if (r10 != 0.0d) goto L30;
        if (r42 == 0.0d) goto L28;
        if (r22 != 0.0d) goto L30;
    L28:
        throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
    L30:
        if (r10 < 1.0d) goto L37;
        if (r8 != 0.0d) goto L37;
        throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
    L37:
        if (r42 == 0.0d) goto L42;
        if (r22 == 0.0d) goto L42;
    L47:
        if (r8 < 0.0d) goto L56;
        if (r42 < 0.0d) goto L54;
        if (r22 < 0.0d) goto L54;
        return;
    L54:
        throw new IllegalArgumentException("The transfer function must be positive or increasing");
    L56:
        throw new IllegalArgumentException("The transfer function must be increasing");
    L42:
        if (r8 != 0.0d) goto L47;
        throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
    L58:
        throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + r10);
    L60:
        throw new IllegalArgumentException("Parameters cannot be NaN");
    }
}
