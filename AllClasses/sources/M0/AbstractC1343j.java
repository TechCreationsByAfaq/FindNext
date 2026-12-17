package m0;

/* renamed from: m0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1343j {

    /* renamed from: a, reason: collision with root package name */
    public static final C1352s f13356a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1352s f13357b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1352s f13358c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1352s f13359d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f13360e = null;

    static {
        f13356a = new C1352s(0.31006f, 0.31616f);
        f13357b = new C1352s(0.34567f, 0.3585f);
        f13358c = new C1352s(0.32168f, 0.33767f);
        f13359d = new C1352s(0.31271f, 0.32902f);
        f13360e = new float[]{0.964212f, 1.0f, 0.825188f};
    }

    public static AbstractC1336c a(AbstractC1336c r12) {
        C1352s r32 = f13357b;
        C1334a r02 = C1334a.f13320b;
        if (AbstractC1335b.a(r12.f13328b, AbstractC1335b.f13322a) == false) goto L9;
        C1350q r13 = (C1350q) r12;
        C1352s r22 = r13.f13374d;
        if (d(r22, r32) == true) goto L10;
        float[] r122 = r32.a();
        float[] r42 = h(c(r02.f13321a, r22.a(), r122), r13.f13378i);
        C1351r r9 = r13.g;
        return new C1350q(r13.f13327a, r13.f13377h, r32, r42, r13.f13379k, r13.f13382n, r13.f13375e, r13.f13376f, r9, -1);
    L10:
        return r12;
    L9:
        return r12;
    }

    public static float b(float[] r7) {
        float r02 = r7[0];
        float r12 = r7[1];
        float r22 = r7[2];
        float r32 = r7[3];
        float r42 = r7[4];
        float r72 = r7[5];
        float r6 = r12 * r42;
        float r62 = r6 + (r02 * r32);
        float r52 = (((((r22 * r72) + r62) - (r32 * r42)) - (r12 * r22)) - (r02 * r72)) * 0.5f;
        if (r52 < 0.0f) goto L5;
        return r52;
    L5:
        return -r52;
    }

    public static final float[] c(float[] r21, float[] r22, float[] r23) {
        i(r21, r22);
        i(r21, r23);
        float[] r13 = {r23[0] / r22[0], r23[1] / r22[1], r23[2] / r22[2]};
        float[] r12 = g(r21);
        float r8 = r13[0];
        float r10 = r21[0] * r8;
        float r14 = r13[1];
        float r15 = r21[1] * r14;
        float r132 = r13[2];
        return h(r12, new float[]{r10, r15, r21[2] * r132, r21[3] * r8, r21[4] * r14, r21[5] * r132, r8 * r21[6], r14 * r21[7], r132 * r21[8]});
    }

    public static final boolean d(C1352s r32, C1352s r42) {
        if (r32 != r42) goto L6;
        return true;
    L6:
        if (Math.abs(r32.f13392a - r42.f13392a) < 0.001f) goto L8;
    L10:
        return false;
    L8:
        if (Math.abs(r32.f13393b - r42.f13393b) >= 0.001f) goto L10;
        return true;
    }

    public static final C1340g e(AbstractC1336c r42, AbstractC1336c r52) {
        if (r42 == r52) goto L11;
        long r02 = AbstractC1335b.f13322a;
        if (AbstractC1335b.a(r42.f13328b, r02) == true) goto L7;
    L10:
        C1340g r03 = new C1340g(r42, r52, 0);
    L12:
        return r03;
    L7:
        if (AbstractC1335b.a(r52.f13328b, r02) == false) goto L10;
        r03 = new C1339f((C1350q) r42, (C1350q) r52);
        goto L12
    L11:
        return new C1338e(r42, r42, 1);
    }

    public static float f(float r02, float r12, float r22, float r32) {
        return (r02 * r32) - (r12 * r22);
    }

    public static final float[] g(float[] r24) {
        float r22 = r24[0];
        float r42 = r24[3];
        float r6 = r24[6];
        float r8 = r24[1];
        float r10 = r24[4];
        float r12 = r24[7];
        float r14 = r24[2];
        float r16 = r24[5];
        float r18 = r24[8];
        float r19 = (r10 * r18) - (r12 * r16);
        float r20 = (r12 * r14) - (r8 * r18);
        float r21 = (r8 * r16) - (r10 * r14);
        float r23 = r42 * r20;
        float r232 = r23 + (r22 * r19);
        float r222 = (r6 * r21) + r232;
        float[] r02 = new float[r24.length];
        r02[0] = r19 / r222;
        r02[1] = r20 / r222;
        r02[2] = r21 / r222;
        r02[3] = ((r6 * r16) - (r42 * r18)) / r222;
        r02[4] = ((r18 * r22) - (r6 * r14)) / r222;
        r02[5] = ((r14 * r42) - (r16 * r22)) / r222;
        r02[6] = ((r42 * r12) - (r6 * r10)) / r222;
        r02[7] = ((r6 * r8) - (r12 * r22)) / r222;
        r02[8] = ((r22 * r10) - (r42 * r8)) / r222;
        return r02;
    }

    public static final float[] h(float[] r27, float[] r28) {
        float r12 = r27[0];
        float r22 = r28[0];
        float r52 = r27[3];
        float r7 = r28[1];
        float r9 = r27[6];
        float r11 = r28[2];
        float r122 = r9 * r11;
        float r123 = r122 + ((r52 * r7) + (r12 * r22));
        float r8 = r27[1];
        float r15 = r27[4];
        float r17 = r27[7];
        float r18 = r17 * r11;
        float r182 = r18 + ((r15 * r7) + (r8 * r22));
        float r16 = r27[2];
        float r20 = r27[5];
        float r21 = r27[8];
        float r112 = r11 * r21;
        float r113 = r112 + ((r7 * r20) + (r22 * r16));
        float r72 = r28[3];
        float r23 = r28[4];
        float r222 = r28[5];
        float r25 = (r9 * r222) + ((r52 * r23) + (r12 * r72));
        float r24 = (r17 * r222) + ((r15 * r23) + (r8 * r72));
        float r223 = r222 * r21;
        float r224 = r223 + ((r23 * r20) + (r72 * r16));
        float r73 = r28[6];
        float r232 = r28[7];
        float r53 = (r52 * r232) + (r12 * r73);
        float r13 = r28[8];
        float r172 = r17 * r13;
        float r212 = r21 * r13;
        return new float[]{r123, r182, r113, r25, r24, r224, (r9 * r13) + r53, r172 + ((r15 * r232) + (r8 * r73)), r212 + ((r20 * r232) + (r16 * r73))};
    }

    public static final void i(float[] r8, float[] r9) {
        float r12 = r9[0];
        float r32 = r9[1];
        float r52 = r9[2];
        float r6 = r8[0] * r12;
        float r7 = (r8[3] * r32) + r6;
        r9[0] = (r8[6] * r52) + r7;
        float r02 = r8[1] * r12;
        float r62 = (r8[4] * r32) + r02;
        r9[1] = (r8[7] * r52) + r62;
        float r03 = r8[2] * r12;
        float r13 = (r8[5] * r32) + r03;
        r9[2] = (r8[8] * r52) + r13;
    }
}
