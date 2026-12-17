package t;

import d4.AbstractC0984a;

/* renamed from: t.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1700b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f15474a = null;

    static {
        float[] r12 = new float[101];
        f15474a = r12;
        float[] r02 = new float[101];
        float r22 = 0.0f;
        int r42 = 0;
        float r32 = 0.0f;
    L4:
        if (r42 >= 100) goto L21;
        float r7 = r42 / 100;
        float r52 = 1.0f;
    L6:
        float r8 = ((r52 - r22) / 2.0f) + r22;
        float r122 = 1.0f - r8;
        float r11 = (r8 * 3.0f) * r122;
        float r14 = (r8 * r8) * r8;
        float r16 = (((r8 * 0.35000002f) + (r122 * 0.175f)) * r11) + r14;
        if (Math.abs(r16 - r7) < 1.0E-5d) goto L12;
        if (r16 > r7) goto L10;
        r22 = r8;
        goto L6
    L10:
        r52 = r8;
        goto L6
    L12:
        float r53 = 0.5f;
        r12[r42] = (((r122 * 0.5f) + r8) * r11) + r14;
        float r82 = 1.0f;
    L13:
        float r9 = ((r82 - r32) / 2.0f) + r32;
        float r142 = 1.0f - r9;
        float r123 = (r9 * 3.0f) * r142;
        float r162 = (r9 * r9) * r9;
        float r15 = (((r142 * r53) + r9) * r123) + r162;
        if (Math.abs(r15 - r7) < 1.0E-5d) goto L20;
        if (r15 <= r7) goto L19;
        r82 = r9;
    L18:
        r53 = 0.5f;
        goto L13
    L19:
        r32 = r9;
        goto L18
    L20:
        r02[r42] = (((r9 * 0.35000002f) + (r142 * 0.175f)) * r123) + r162;
        r42 = r42 + 1;
        goto L4
    L21:
        r02[100] = 1.0f;
        r12[100] = 1.0f;
    }

    public static C1699a a(float r52) {
        float r02 = 0.0f;
        float r12 = 1.0f;
        float r53 = AbstractC0984a.v(r52, 0.0f, 1.0f);
        float r32 = 100;
        int r42 = (int) (r32 * r53);
        if (r42 >= 100) goto L6;
        float r03 = r42 / r32;
        int r13 = r42 + 1;
        float r22 = r13 / r32;
        float[] r33 = f15474a;
        float r43 = r33[r42];
        float r14 = (r33[r13] - r43) / (r22 - r03);
        float r54 = ((r53 - r03) * r14) + r43;
        r02 = r14;
        r12 = r54;
    L6:
        return new C1699a(r12, r02);
    }
}
