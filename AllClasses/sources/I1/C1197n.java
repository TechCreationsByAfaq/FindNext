package i1;

/* renamed from: i1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1197n {

    /* renamed from: k, reason: collision with root package name */
    public static final C1197n f12521k = null;

    /* renamed from: a, reason: collision with root package name */
    public final float f12522a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12523b;

    /* renamed from: c, reason: collision with root package name */
    public final float f12524c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12525d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12526e;

    /* renamed from: f, reason: collision with root package name */
    public final float f12527f;
    public final float[] g;

    /* renamed from: h, reason: collision with root package name */
    public final float f12528h;

    /* renamed from: i, reason: collision with root package name */
    public final float f12529i;
    public final float j;

    static {
        float[] r42 = AbstractC1185b.f12499c;
        float r52 = (float) ((AbstractC1185b.k() * 63.66197723675813d) / 100.0d);
        float[][] r6 = AbstractC1185b.f12497a;
        float r9 = r42[0];
        float[] r10 = r6[0];
        float r11 = r10[0] * r9;
        float r12 = r42[1];
        float r13 = (r10[1] * r12) + r11;
        float r112 = r42[2];
        float r102 = (r10[2] * r112) + r13;
        float[] r132 = r6[1];
        float r133 = (r132[2] * r112) + ((r132[1] * r12) + (r132[0] * r9));
        float[] r62 = r6[2];
        float r113 = (r112 * r62[2]) + ((r12 * r62[1]) + (r9 * r62[0]));
        if (1.0f < 0.9d) goto L6;
        float r92 = 0.69f;
    L5:
        float r19 = r92;
        float r93 = (1.0f - (((float) Math.exp(((-r52) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double r14 = r93;
        if (r14 <= 1.0d) goto L11;
        r93 = 1.0f;
    L13:
        float[] r94 = {(((100.0f / r102) * r93) + 1.0f) - r93, (((100.0f / r133) * r93) + 1.0f) - r93, (((100.0f / r113) * r93) + 1.0f) - r93};
        float r142 = 1.0f / ((5.0f * r52) + 1.0f);
        float r15 = ((r142 * r142) * r142) * r142;
        float r122 = 1.0f - r15;
        float r02 = (((0.1f * r122) * r122) * ((float) Math.cbrt(r52 * 5.0d))) + (r15 * r52);
        float r152 = AbstractC1185b.k() / r42[1];
        double r43 = r152;
        float r24 = ((float) Math.sqrt(r43)) + 1.48f;
        float r44 = 0.725f / ((float) Math.pow(r43, 0.2d));
        float[] r103 = {(float) Math.pow(((r94[0] * r02) * r102) / 100.0d, 0.42d), (float) Math.pow(((r94[1] * r02) * r133) / 100.0d, 0.42d), (float) Math.pow(((r94[2] * r02) * r113) / 100.0d, 0.42d)};
        float r22 = r103[0];
        float r8 = (r22 * 400.0f) / (r22 + 27.13f);
        float r23 = r103[1];
        float r134 = (r23 * 400.0f) / (r23 + 27.13f);
        float r25 = r103[2];
        float[] r26 = {r8, r134, (400.0f * r25) / (r25 + 27.13f)};
        f12521k = new C1197n(r152, ((r26[2] * 0.05f) + ((r26[0] * 2.0f) + r26[1])) * r44, r44, r44, r19, 1.0f, r94, r02, (float) Math.pow(r02, 0.25d), r24);
        return;
    L11:
        if (r14 >= 0.0d) goto L13;
        r93 = 0.0f;
        goto L13
    L6:
        r92 = 0.655f;
        goto L5
    }

    public C1197n(float r12, float r22, float r32, float r42, float r52, float r6, float[] r7, float r8, float r9, float r10) {
        this.f12527f = r12;
        this.f12522a = r22;
        this.f12523b = r32;
        this.f12524c = r42;
        this.f12525d = r52;
        this.f12526e = r6;
        this.g = r7;
        this.f12528h = r8;
        this.f12529i = r9;
        this.j = r10;
    }
}
