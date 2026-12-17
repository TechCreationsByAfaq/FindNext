package u;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public float f15646a;

    /* renamed from: b, reason: collision with root package name */
    public double f15647b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15648c;

    /* renamed from: d, reason: collision with root package name */
    public double f15649d;

    /* renamed from: e, reason: collision with root package name */
    public double f15650e;

    /* renamed from: f, reason: collision with root package name */
    public double f15651f;
    public float g;

    public final long a(float r17, float r18, long r19) {
        if (this.f15648c == false) goto L6;
    L16:
        float r22 = r17 - this.f15646a;
        double r52 = r19 / 1000.0d;
        float r7 = this.g;
        if (r7 <= 1.0f) goto L20;
        double r23 = r22;
        double r72 = this.f15650e;
        double r9 = ((r72 * r23) - r18) / (r72 - this.f15649d);
        double r24 = r23 - r9;
        double r11 = (Math.exp(this.f15649d * r52) * r9) + (Math.exp(r72 * r52) * r24);
        double r73 = this.f15650e;
        double r74 = Math.exp(r73 * r52) * (r24 * r73);
        double r12 = this.f15649d;
        double r13 = (Math.exp(r12 * r52) * (r9 * r12)) + r74;
    L24:
        return (Float.floatToRawIntBits((float) (r11 + this.f15646a)) << 32) | (Float.floatToRawIntBits((float) r13) & 4294967295L);
    L20:
        if (r7 != 1.0f) goto L22;
        double r75 = this.f15647b;
        double r14 = r22;
        double r92 = (r75 * r14) + r18;
        double r32 = (r92 * r52) + r14;
        r11 = Math.exp((-r75) * r52) * r32;
        double r15 = Math.exp((-this.f15647b) * r52) * r32;
        double r33 = -this.f15647b;
        r13 = (r15 * r33) + (Math.exp(r33 * r52) * r92);
        goto L24
    L22:
        double r34 = 1 / this.f15651f;
        double r10 = this.f15647b;
        double r122 = r22;
        double r8 = (((r7 * r10) * r122) + r18) * r34;
        double r16 = Math.exp(((-r7) * r10) * r52) * ((Math.sin(this.f15651f * r52) * r8) + (Math.cos(this.f15651f * r52) * r122));
        double r35 = this.f15647b;
        double r102 = ((-r35) * r16) * this.g;
        double r36 = Math.exp(((-r7) * r35) * r52);
        double r142 = this.f15651f;
        double r123 = Math.sin(r142 * r52) * ((-r142) * r122);
        double r110 = this.f15651f;
        r13 = (((Math.cos(r110 * r52) * (r8 * r110)) + r123) * r36) + r102;
        r11 = r16;
        goto L24
    L6:
        if (this.f15646a == Float.MAX_VALUE) goto L26;
        float r25 = this.g;
        double r53 = r25;
        double r54 = r53 * r53;
        if (r25 <= 1.0f) goto L11;
        double r93 = this.f15647b;
        double r55 = r54 - 1;
        this.f15649d = (Math.sqrt(r55) * r93) + ((-r25) * r93);
        double r76 = -this.g;
        double r94 = this.f15647b;
        this.f15650e = (r76 * r94) - (Math.sqrt(r55) * r94);
    L15:
        this.f15648c = true;
        goto L16
    L11:
        if (r25 < 0.0f) goto L15;
        if (r25 >= 1.0f) goto L15;
        this.f15651f = Math.sqrt(1 - r54) * this.f15647b;
        goto L15
    L26:
        throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
    }
}
