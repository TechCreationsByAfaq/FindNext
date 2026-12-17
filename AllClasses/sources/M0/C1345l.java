package m0;

import l0.M;

/* renamed from: m0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1345l extends AbstractC1336c {

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f13362d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f13363e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f13364f = null;
    public static final float[] g = null;

    static {
        float[] r32 = C1334a.f13320b.f13321a;
        float[] r02 = AbstractC1343j.h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC1343j.c(r32, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f13362d = r02;
        float[] r12 = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f13363e = r12;
        f13364f = AbstractC1343j.g(r02);
        g = AbstractC1343j.g(r12);
    }

    @Override // m0.AbstractC1336c
    public final float a(int r12) {
        if (r12 != 0) goto L4;
        return 1.0f;
    L4:
        return 0.5f;
    }

    @Override // m0.AbstractC1336c
    public final float b(int r12) {
        if (r12 != 0) goto L4;
        return 0.0f;
    L4:
        return -0.5f;
    }

    @Override // m0.AbstractC1336c
    public final long d(float r11, float r12, float r13) {
        if (r11 >= 0.0f) goto L6;
        r11 = 0.0f;
    L6:
        if (r11 <= 1.0f) goto L9;
        r11 = 1.0f;
    L9:
        if (r12 >= (-0.5f)) goto L11;
        r12 = -0.5f;
    L11:
        float r14 = 0.5f;
        if (r12 <= 0.5f) goto L15;
        r12 = 0.5f;
    L15:
        if (r13 >= (-0.5f)) goto L18;
        r13 = -0.5f;
    L18:
        if (r13 > 0.5f) goto L21;
        r14 = r13;
    L21:
        float[] r132 = g;
        float r52 = (r132[6] * r14) + ((r132[3] * r12) + (r132[0] * r11));
        float r9 = (r132[7] * r14) + ((r132[4] * r12) + (r132[1] * r11));
        float r122 = (r132[8] * r14) + ((r132[5] * r12) + (r132[2] * r11));
        float r112 = (r52 * r52) * r52;
        float r133 = (r9 * r9) * r9;
        float r15 = (r122 * r122) * r122;
        float[] r123 = f13364f;
        float r02 = (r123[6] * r15) + ((r123[3] * r133) + (r123[0] * r112));
        float r124 = (r123[7] * r15) + ((r123[4] * r133) + (r123[1] * r112));
        return (Float.floatToRawIntBits(r124) & 4294967295L) | (Float.floatToRawIntBits(r02) << 32);
    }

    @Override // m0.AbstractC1336c
    public final float e(float r7, float r8, float r9) {
        if (r7 >= 0.0f) goto L6;
        r7 = 0.0f;
    L6:
        if (r7 <= 1.0f) goto L9;
        r7 = 1.0f;
    L9:
        if (r8 >= (-0.5f)) goto L11;
        r8 = -0.5f;
    L11:
        float r12 = 0.5f;
        if (r8 <= 0.5f) goto L15;
        r8 = 0.5f;
    L15:
        if (r9 >= (-0.5f)) goto L18;
        r9 = -0.5f;
    L18:
        if (r9 > 0.5f) goto L21;
        r12 = r9;
    L21:
        float[] r02 = g;
        float r92 = (r02[6] * r12) + ((r02[3] * r8) + (r02[0] * r7));
        float r22 = (r02[7] * r12) + ((r02[4] * r8) + (r02[1] * r7));
        float r03 = (r02[8] * r12) + ((r02[5] * r8) + (r02[2] * r7));
        float r13 = (r92 * r92) * r92;
        float r93 = (r22 * r22) * r22;
        float r23 = (r03 * r03) * r03;
        float[] r04 = f13364f;
        return (r04[8] * r23) + ((r04[5] * r93) + (r04[2] * r13));
    }

    @Override // m0.AbstractC1336c
    public final long f(float r14, float r15, float r16, float r17, AbstractC1336c r18) {
        float[] r02 = f13362d;
        float r22 = r02[0] * r14;
        float r42 = (r02[3] * r15) + r22;
        float r52 = (r02[6] * r16) + r42;
        float r6 = r02[1] * r14;
        float r8 = (r02[4] * r15) + r6;
        float r9 = (r02[7] * r16) + r8;
        float r10 = r02[2] * r14;
        float r12 = (r02[5] * r15) + r10;
        float r03 = (r02[8] * r16) + r12;
        float r53 = D5.b.s(r52);
        float r92 = D5.b.s(r9);
        float r04 = D5.b.s(r03);
        float[] r122 = f13363e;
        float r13 = r122[0] * r53;
        float r32 = (r122[3] * r92) + r13;
        float r19 = (r122[6] * r04) + r32;
        float r23 = r122[1] * r53;
        float r33 = (r122[4] * r92) + r23;
        float r24 = (r122[7] * r04) + r33;
        float r34 = r122[2] * r53;
        float r43 = (r122[5] * r92) + r34;
        return M.b(r19, r24, (r122[8] * r04) + r43, r17, r18);
    }
}
