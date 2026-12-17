package u;

import java.util.Arrays;
import m5.C1380c;

/* renamed from: u.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1766t {

    /* renamed from: s, reason: collision with root package name */
    public static float[] f15831s;

    /* renamed from: a, reason: collision with root package name */
    public final float f15832a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15833b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15834c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15835d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15836e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15837f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public float f15838h;

    /* renamed from: i, reason: collision with root package name */
    public float f15839i;
    public final float[] j;

    /* renamed from: k, reason: collision with root package name */
    public final float f15840k;

    /* renamed from: l, reason: collision with root package name */
    public final float f15841l;

    /* renamed from: m, reason: collision with root package name */
    public final float f15842m;

    /* renamed from: n, reason: collision with root package name */
    public final float f15843n;

    /* renamed from: o, reason: collision with root package name */
    public final float f15844o;

    /* renamed from: p, reason: collision with root package name */
    public final float f15845p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f15846q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f15847r;

    public C1766t(int r18, float r19, float r20, float r21, float r22, float r23, float r24) {
        float r42 = r21;
        this.f15832a = r19;
        this.f15833b = r20;
        this.f15834c = r42;
        this.f15835d = r22;
        this.f15836e = r23;
        this.f15837f = r24;
        float r8 = r23 - r42;
        float r9 = r24 - r22;
        int r10 = 1;
        if (r18 != 1) goto L5;
    L11:
        boolean r13 = true;
    L15:
        this.f15846q = r13;
        float r25 = r20 - r19;
        float r14 = 1 / r25;
        this.f15840k = r14;
        if (3 != r18) goto L18;
        boolean r12 = true;
    L20:
        if (r12 == true) goto L62;
        if (Math.abs(r8) < 0.001f) goto L62;
        if (Math.abs(r9) < 0.001f) goto L62;
        this.j = new float[101];
        if (r13 == false) goto L29;
        int r32 = -1;
    L30:
        this.f15841l = r32 * r8;
        if (r13 == false) goto L33;
        int r33 = 1;
    L34:
        this.f15842m = r9 * r33;
        if (r13 == false) goto L37;
        r42 = r23;
    L37:
        this.f15843n = r42;
        if (r13 == false) goto L40;
        float r34 = r22;
    L41:
        this.f15844o = r34;
        float r35 = r22 - r24;
        int r43 = C1380c.a().length;
        float r6 = 0.0f;
        float r7 = 0.0f;
        float r92 = 0.0f;
        int r52 = 0;
    L42:
        if (r52 >= r43) goto L48;
        double r11 = (float) Math.toRadians((r52 * 90.0d) / (C1380c.a().length - r10));
        float r132 = ((float) Math.sin(r11)) * r8;
        float r112 = ((float) Math.cos(r11)) * r35;
        if (r52 <= 0) goto L46;
        float r192 = r35;
        float r202 = r112;
        r6 = r6 + ((float) Math.hypot(r132 - r7, r112 - r92));
        C1380c.a()[r52] = r6;
    L47:
        r52 = r52 + 1;
        r35 = r192;
        r92 = r202;
        r7 = r132;
        r10 = 1;
        goto L42
    L46:
        r192 = r35;
        r202 = r112;
        goto L47
    L48:
        this.g = r6;
        int r26 = C1380c.a().length;
        int r36 = 0;
    L49:
        if (r36 >= r26) goto L51;
        float[] r44 = C1380c.a();
        r44[r36] = r44[r36] / r6;
        r36 = r36 + 1;
        goto L49
    L51:
        float[] r27 = this.j;
        int r37 = r27.length;
        int r45 = 0;
    L52:
        if (r45 >= r37) goto L61;
        float r53 = r45 / (r27.length - 1);
        float[] r62 = C1380c.a();
        int r63 = Arrays.binarySearch(r62, 0, r62.length, r53);
        if (r63 < 0) goto L57;
        r27[r45] = r63 / (C1380c.a().length - 1);
    L60:
        r45 = r45 + 1;
        goto L52
    L57:
        if (r63 != (-1)) goto L59;
        r27[r45] = 0.0f;
        goto L60
    L59:
        int r64 = -r63;
        int r113 = r64 - 2;
        r27[r45] = (((r53 - C1380c.a()[r113]) / (C1380c.a()[r64 - 1] - C1380c.a()[r113])) + r113) / (C1380c.a().length - 1);
        goto L60
    L61:
        this.f15845p = this.g * this.f15840k;
        boolean r102 = r12;
    L63:
        this.f15847r = r102;
        return;
    L40:
        r34 = r24;
        goto L41
    L33:
        r33 = -1;
        goto L34
    L29:
        r32 = 1;
    L62:
        float r15 = (float) Math.hypot(r9, r8);
        this.g = r15;
        this.f15845p = r15 * r14;
        this.f15843n = r8 / r25;
        this.f15844o = r9 / r25;
        this.j = new float[101];
        this.f15841l = Float.NaN;
        this.f15842m = Float.NaN;
        r102 = true;
        goto L63
    L18:
        r12 = false;
        goto L20
    L5:
        if (r18 == 4) goto L13;
        if (r18 == 5) goto L10;
    L8:
        r13 = false;
        goto L15
    L10:
        if (r9 >= 0.0f) goto L8;
    L13:
        if (r9 <= 0.0f) goto L8;
        goto L8
    }

    public final float a() {
        float r02 = this.f15841l * this.f15839i;
        float r22 = this.f15845p / ((float) Math.hypot(r02, (-this.f15842m) * this.f15838h));
        if (this.f15846q == false) goto L6;
        r02 = -r02;
    L6:
        return r02 * r22;
    }

    public final float b() {
        float r02 = this.f15841l * this.f15839i;
        float r12 = (-this.f15842m) * this.f15838h;
        float r22 = this.f15845p / ((float) Math.hypot(r02, r12));
        if (this.f15846q == false) goto L6;
        return (-r12) * r22;
    L6:
        return r12 * r22;
    }

    public final void c(float r52) {
        if (this.f15846q == false) goto L5;
        float r02 = this.f15833b - r52;
    L6:
        float r03 = r02 * this.f15840k;
        float r53 = 0.0f;
        if (r03 <= 0.0f) goto L13;
        r53 = 1.0f;
        if (r03 >= 1.0f) goto L13;
        float[] r54 = this.j;
        float r04 = r03 * (r54.length - 1);
        int r12 = (int) r04;
        float r22 = r54[r12];
        r53 = ((r54[r12 + 1] - r22) * (r04 - r12)) + r22;
    L13:
        double r05 = r53 * 1.5707964f;
        this.f15838h = (float) Math.sin(r05);
        this.f15839i = (float) Math.cos(r05);
        return;
    L5:
        r02 = r52 - this.f15832a;
        goto L6
    }

    static {
    }
}
