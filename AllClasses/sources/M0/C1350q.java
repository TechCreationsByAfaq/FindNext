package m0;

import java.util.Arrays;
import l0.M;

/* renamed from: m0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1350q extends AbstractC1336c {

    /* renamed from: r, reason: collision with root package name */
    public static final k3.o f13373r = null;

    /* renamed from: d, reason: collision with root package name */
    public final C1352s f13374d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13375e;

    /* renamed from: f, reason: collision with root package name */
    public final float f13376f;
    public final C1351r g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f13377h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f13378i;
    public final float[] j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC1342i f13379k;

    /* renamed from: l, reason: collision with root package name */
    public final C1349p f13380l;

    /* renamed from: m, reason: collision with root package name */
    public final C1346m f13381m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1342i f13382n;

    /* renamed from: o, reason: collision with root package name */
    public final C1349p f13383o;

    /* renamed from: p, reason: collision with root package name */
    public final C1346m f13384p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f13385q;

    static {
        f13373r = new k3.o(7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1350q(String r33, float[] r34, C1352s r35, float[] r36, InterfaceC1342i r37, InterfaceC1342i r38, float r39, float r40, C1351r r41, int r42) {
        int r10 = 0;
        int r15 = 1;
        super(r33, AbstractC1335b.f13322a, r42);
        this.f13374d = r35;
        this.f13375e = r39;
        this.f13376f = r40;
        this.g = r41;
        this.f13379k = r37;
        this.f13380l = new C1349p(this, r15);
        this.f13381m = new C1346m(this, r10);
        this.f13382n = r38;
        this.f13383o = new C1349p(this, r10);
        this.f13384p = new C1346m(this, r15);
        if (r34.length == 6) goto L10;
        if (r34.length == 9) goto L10;
        throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
    L10:
        if (r39 >= r40) goto L76;
        float[] r12 = new float[6];
        if (r34.length != 9) goto L14;
        float r13 = r34[0];
        float r14 = r34[1];
        float r22 = (r13 + r14) + r34[2];
        r12[0] = r13 / r22;
        r12[1] = r14 / r22;
        float r142 = r34[3];
        float r222 = r34[4];
        float r19 = (r142 + r222) + r34[5];
        r12[2] = r142 / r19;
        r12[3] = r222 / r19;
        float r132 = r34[6];
        float r223 = r34[7];
        float r143 = (r132 + r223) + r34[8];
        r12[4] = r132 / r143;
        r12[5] = r223 / r143;
    L15:
        this.f13377h = r12;
        if (r36 != null) goto L19;
        float r32 = r12[0];
        float r133 = r12[1];
        float r224 = r12[2];
        float r23 = r12[3];
        float r24 = r12[4];
        float r25 = r12[5];
        float r144 = 1;
        float r26 = (r144 - r32) / r133;
        float r27 = (r144 - r224) / r23;
        float r28 = (r144 - r24) / r25;
        float r9 = r35.f13392a;
        float r152 = r35.f13393b;
        float r145 = (r144 - r9) / r152;
        float r29 = r32 / r133;
        float r30 = (r224 / r23) - r29;
        float r92 = (r9 / r152) - r29;
        float r272 = r27 - r26;
        float r31 = (r24 / r25) - r29;
        float r146 = (((r145 - r26) * r30) - (r92 * r272)) / (((r28 - r26) * r30) - (r272 * r31));
        float r93 = (r92 - (r31 * r146)) / r30;
        float r153 = (1.0f - r93) - r146;
        float r262 = r153 / r133;
        float r273 = r93 / r23;
        float r282 = r146 / r25;
        this.f13378i = new float[]{r262 * r32, r153, ((1.0f - r32) - r133) * r262, r273 * r224, r93, ((1.0f - r224) - r23) * r273, r282 * r24, r146, ((1.0f - r24) - r25) * r282};
    L21:
        this.j = AbstractC1343j.g(this.f13378i);
        float r310 = AbstractC1343j.b(r12);
        float[] r94 = C1337d.f13330a;
        if ((r310 / AbstractC1343j.b(C1337d.f13331b)) <= 0.9f) goto L40;
        float[] r311 = C1337d.f13330a;
        float r11 = r12[0];
        float r134 = r311[0];
        float r154 = r12[1];
        float r16 = r311[1];
        float r17 = r12[2] - r311[2];
        float r225 = r12[3] - r311[3];
        float r20 = r12[4];
        float r232 = r311[4];
        float r242 = r12[5];
        float r252 = r311[5];
        float[] r95 = {r11 - r134, r154 - r16, r17, r225, r20 - r232, r242 - r252};
        if (AbstractC1343j.f(r95[0], r95[1], r134 - r232, r16 - r252) < 0.0f) goto L40;
        if (AbstractC1343j.f(r311[0] - r311[2], r311[1] - r311[3], r95[0], r95[1]) >= 0.0f) goto L29;
    L38:
        int r155 = 0;
    L41:
        int r312 = (r39 > 0.0f ? 1 : (r39 == 0.0f ? 0 : -1));
    L42:
        if (r42 != 0) goto L44;
        boolean r102 = 1;
    L71:
        this.f13385q = r102;
        return;
    L44:
        float[] r18 = C1337d.f13330a;
        if (r12 == r18) goto L56;
        int r313 = r155;
    L48:
        if (r313 >= 6) goto L56;
        if (Float.compare(r12[r313], r18[r313]) == 0) goto L54;
        if (Math.abs(r12[r313] - r18[r313]) <= 0.001f) goto L54;
    L53:
        r102 = r155;
    L54:
        r313 = r313 + 1;
    L56:
        if (AbstractC1343j.d(r35, AbstractC1343j.f13359d) == false) goto L53;
        if (r39 != 0.0f) goto L53;
        if (r40 != 1.0f) goto L53;
        float[] r110 = C1337d.f13330a;
        C1350q r111 = C1337d.f13332c;
        double r210 = 0.0d;
    L64:
        if (r210 > 1.0d) goto L70;
        if (Math.abs(r37.c(r210) - r111.f13379k.c(r210)) > 0.001d) goto L53;
        if (Math.abs(r38.c(r210) - r111.f13382n.c(r210)) > 0.001d) goto L53;
        r210 = r210 + 0.00392156862745098d;
        goto L64
    L70:
        r102 = 1;
        goto L71
    L29:
        if (AbstractC1343j.f(r95[2], r95[3], r311[2] - r311[0], r311[3] - r311[1]) < 0.0f) goto L38;
        if (AbstractC1343j.f(r311[2] - r311[4], r311[3] - r311[5], r95[2], r95[3]) < 0.0f) goto L38;
        if (AbstractC1343j.f(r95[4], r95[5], r311[4] - r311[2], r311[5] - r311[3]) < 0.0f) goto L38;
        r155 = 0;
        if (AbstractC1343j.f(r311[4] - r311[0], r311[5] - r311[1], r95[4], r95[5]) < 0.0f) goto L41;
    L40:
        r155 = 0;
        goto L41
    L19:
        if (r36.length != 9) goto L74;
        this.f13378i = r36;
        goto L21
    L74:
        throw new IllegalArgumentException("Transform must have 9 entries! Has " + r36.length);
    L14:
        System.arraycopy(r34, 0, r12, 0, 6);
        goto L15
    L76:
        throw new IllegalArgumentException("Invalid range: min=" + r39 + ", max=" + r40 + "; min must be strictly < max");
    }

    @Override // m0.AbstractC1336c
    public final float a(int r12) {
        return this.f13376f;
    }

    @Override // m0.AbstractC1336c
    public final float b(int r12) {
        return this.f13375e;
    }

    @Override // m0.AbstractC1336c
    public final boolean c() {
        return this.f13385q;
    }

    @Override // m0.AbstractC1336c
    public final long d(float r52, float r6, float r7) {
        double r02 = r52;
        C1346m r53 = this.f13384p;
        float r03 = (float) r53.c(r02);
        float r62 = (float) r53.c(r6);
        float r54 = (float) r53.c(r7);
        float[] r72 = this.f13378i;
        float r12 = (r72[6] * r54) + ((r72[3] * r62) + (r72[0] * r03));
        float r63 = (r72[7] * r54) + ((r72[4] * r62) + (r72[1] * r03));
        return (Float.floatToRawIntBits(r63) & 4294967295L) | (Float.floatToRawIntBits(r12) << 32);
    }

    @Override // m0.AbstractC1336c
    public final float e(float r42, float r52, float r6) {
        double r02 = r42;
        C1346m r43 = this.f13384p;
        float r03 = (float) r43.c(r02);
        float r53 = (float) r43.c(r52);
        float r44 = (float) r43.c(r6);
        float[] r62 = this.f13378i;
        return (r62[8] * r44) + ((r62[5] * r53) + (r62[2] * r03));
    }

    @Override // m0.AbstractC1336c
    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
        return false;
    L8:
        if (C1350q.class == r52.getClass()) goto L11;
        return false;
    L11:
        if (super.equals(r52) == true) goto L13;
        return false;
    L13:
        C1350q r53 = (C1350q) r52;
        if (Float.compare(r53.f13375e, this.f13375e) == 0) goto L17;
        return false;
    L17:
        if (Float.compare(r53.f13376f, this.f13376f) == 0) goto L20;
        return false;
    L20:
        if (kotlin.jvm.internal.l.c(this.f13374d, r53.f13374d) == true) goto L23;
        return false;
    L23:
        if (Arrays.equals(this.f13377h, r53.f13377h) == true) goto L25;
        return false;
    L25:
        C1351r r22 = r53.g;
        C1351r r32 = this.g;
        if (r32 != null) goto L28;
        if (r22 != null) goto L32;
        return true;
    L32:
        if (kotlin.jvm.internal.l.c(this.f13379k, r53.f13379k) == true) goto L35;
        return false;
    L35:
        return kotlin.jvm.internal.l.c(this.f13382n, r53.f13382n);
    L28:
        return kotlin.jvm.internal.l.c(r32, r22);
    }

    @Override // m0.AbstractC1336c
    public final long f(float r52, float r6, float r7, float r8, AbstractC1336c r9) {
        float[] r02 = this.j;
        float r12 = (r02[6] * r7) + ((r02[3] * r6) + (r02[0] * r52));
        float r22 = (r02[7] * r7) + ((r02[4] * r6) + (r02[1] * r52));
        float r62 = (r02[8] * r7) + ((r02[5] * r6) + (r02[2] * r52));
        C1346m r53 = this.f13381m;
        return M.b((float) r53.c(r12), (float) r53.c(r22), (float) r53.c(r62), r8, r9);
    }

    @Override // m0.AbstractC1336c
    public final int hashCode() {
        int r02 = (Arrays.hashCode(this.f13377h) + ((this.f13374d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float r12 = this.f13375e;
        int r42 = 0;
        if (r12 != 0.0f) goto L5;
        int r13 = 0;
    L6:
        int r03 = (r02 + r13) * 31;
        float r14 = this.f13376f;
        if (r14 != 0.0f) goto L9;
        int r15 = 0;
    L10:
        int r04 = (r03 + r15) * 31;
        C1351r r16 = this.g;
        if (r16 == null) goto L13;
        r42 = r16.hashCode();
    L13:
        int r05 = r04 + r42;
        if (r16 == null) goto L16;
        return r05;
    L16:
        return this.f13382n.hashCode() + ((this.f13379k.hashCode() + (r05 * 31)) * 31);
    L9:
        r15 = Float.floatToIntBits(r14);
        goto L10
    L5:
        r13 = Float.floatToIntBits(r12);
        goto L6
    }

    public C1350q(String r12, float[] r13, C1352s r14, final C1351r r15, int r16) {
        double r02 = r15.f13391f;
        double r42 = r15.g;
        if (r02 == 0.0d) goto L5;
    L8:
        final int r6 = 1;
        InterfaceC1342i r17 = new C1348o(r15, r6);
    L7:
        InterfaceC1342i r62 = r17;
        if (r02 == 0.0d) goto L11;
    L14:
        final int r18 = 3;
        InterfaceC1342i r03 = new C1348o(r15, r18);
    L15:
        this(r12, r13, r14, null, r62, r03, 0.0f, 1.0f, r15, r16);
        return;
    L11:
        if (r42 != 0.0d) goto L14;
        final int r19 = 2;
        r03 = new C1348o(r15, r19);
        goto L15
    L5:
        if (r42 != 0.0d) goto L8;
        final int r63 = 0;
        r17 = new C1348o(r15, r63);
        goto L7
    }

    public C1350q(String r18, float[] r19, C1352s r20, final double r21, float r23, float r24, int r25) {
        InterfaceC1342i r32 = f13373r;
        if (r21 != 1.0d) goto L5;
        InterfaceC1342i r11 = r32;
    L6:
        if (r21 != 1.0d) goto L8;
    L7:
        InterfaceC1342i r12 = r32;
        this(r18, r19, r20, null, r11, r12, r23, r24, new C1351r(r21, 1.0d, 0.0d, 0.0d, 0.0d), r25);
        return;
    L8:
        final int r02 = 1;
        r32 = new C1347n(r21, r02);
        goto L7
    L5:
        final int r52 = 0;
        r11 = new C1347n(r21, r52);
        goto L6
    }
}
