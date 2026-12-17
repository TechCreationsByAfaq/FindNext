package l0;

import java.util.Arrays;
import k0.C1242b;
import k0.C1243c;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f12992a;

    public /* synthetic */ G(float[] r12) {
        this.f12992a = r12;
    }

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long r42, float[] r6) {
        float r02 = C1243c.d(r42);
        float r43 = C1243c.e(r42);
        float r22 = 1;
        float r23 = r22 / (((r6[7] * r43) + (r6[3] * r02)) + r6[15]);
        if (Float.isInfinite(r23) == false) goto L5;
    L7:
        r23 = 0.0f;
    L9:
        return I2.b.j((((r6[4] * r43) + (r6[0] * r02)) + r6[12]) * r23, (((r6[5] * r43) + (r6[1] * r02)) + r6[13]) * r23);
    L5:
        if (Float.isNaN(r23) == true) goto L7;
        goto L7
    }

    public static final void c(float[] r10, C1242b r11) {
        long r02 = b(I2.b.j(r11.f12869a, r11.f12870b), r10);
        long r22 = b(I2.b.j(r11.f12869a, r11.f12872d), r10);
        long r42 = b(I2.b.j(r11.f12871c, r11.f12870b), r10);
        long r6 = b(I2.b.j(r11.f12871c, r11.f12872d), r10);
        r11.f12869a = Math.min(Math.min(C1243c.d(r02), C1243c.d(r22)), Math.min(C1243c.d(r42), C1243c.d(r6)));
        r11.f12870b = Math.min(Math.min(C1243c.e(r02), C1243c.e(r22)), Math.min(C1243c.e(r42), C1243c.e(r6)));
        r11.f12871c = Math.max(Math.max(C1243c.d(r02), C1243c.d(r22)), Math.max(C1243c.d(r42), C1243c.d(r6)));
        r11.f12872d = Math.max(Math.max(C1243c.e(r02), C1243c.e(r22)), Math.max(C1243c.e(r42), C1243c.e(r6)));
    }

    public static final void d(float[] r6) {
        int r12 = 0;
    L4:
        if (r12 >= 4) goto L12;
        int r32 = 0;
    L6:
        if (r32 >= 4) goto L11;
        if (r12 != r32) goto L9;
        float r42 = 1.0f;
    L10:
        r6[(r32 * 4) + r12] = r42;
        r32 = r32 + 1;
        goto L6
    L9:
        r42 = 0.0f;
        goto L10
    L11:
        r12 = r12 + 1;
        goto L4
    }

    public static final void e(float[] r20, float r21) {
        double r02 = (r21 * 3.141592653589793d) / 180.0d;
        float r22 = (float) Math.cos(r02);
        float r03 = (float) Math.sin(r02);
        float r32 = r20[0];
        float r52 = r20[4];
        float r7 = (r03 * r52) + (r22 * r32);
        float r6 = -r03;
        float r53 = (r52 * r22) + (r32 * r6);
        float r8 = r20[1];
        float r10 = r20[5];
        float r12 = (r03 * r10) + (r22 * r8);
        float r102 = (r10 * r22) + (r8 * r6);
        float r11 = r20[2];
        float r14 = r20[6];
        float r16 = (r03 * r14) + (r22 * r11);
        float r142 = (r14 * r22) + (r11 * r6);
        float r15 = r20[3];
        float r18 = r20[7];
        float r04 = (r03 * r18) + (r22 * r15);
        r20[0] = r7;
        r20[1] = r12;
        r20[2] = r16;
        r20[3] = r04;
        r20[4] = r53;
        r20[5] = r102;
        r20[6] = r142;
        r20[7] = (r22 * r18) + (r6 * r15);
    }

    public static final void f(float[] r22, float r32, float r42) {
        r22[0] = r22[0] * r32;
        r22[1] = r22[1] * r32;
        r22[2] = r22[2] * r32;
        r22[3] = r22[3] * r32;
        r22[4] = r22[4] * r42;
        r22[5] = r22[5] * r42;
        r22[6] = r22[6] * r42;
        r22[7] = r22[7] * r42;
        r22[8] = r22[8] * 1.0f;
        r22[9] = r22[9] * 1.0f;
        r22[10] = r22[10] * 1.0f;
        r22[11] = r22[11] * 1.0f;
    }

    public static final void g(float[] r21, float[] r22) {
        float r32 = M.j(r21, 0, r22, 0);
        float r52 = M.j(r21, 0, r22, 1);
        float r7 = M.j(r21, 0, r22, 2);
        float r9 = M.j(r21, 0, r22, 3);
        float r10 = M.j(r21, 1, r22, 0);
        float r11 = M.j(r21, 1, r22, 1);
        float r12 = M.j(r21, 1, r22, 2);
        float r13 = M.j(r21, 1, r22, 3);
        float r14 = M.j(r21, 2, r22, 0);
        float r15 = M.j(r21, 2, r22, 1);
        float r16 = M.j(r21, 2, r22, 2);
        float r17 = M.j(r21, 2, r22, 3);
        float r18 = M.j(r21, 3, r22, 0);
        float r19 = M.j(r21, 3, r22, 1);
        float r20 = M.j(r21, 3, r22, 2);
        float r110 = M.j(r21, 3, r22, 3);
        r21[0] = r32;
        r21[1] = r52;
        r21[2] = r7;
        r21[3] = r9;
        r21[4] = r10;
        r21[5] = r11;
        r21[6] = r12;
        r21[7] = r13;
        r21[8] = r14;
        r21[9] = r15;
        r21[10] = r16;
        r21[11] = r17;
        r21[12] = r18;
        r21[13] = r19;
        r21[14] = r20;
        r21[15] = r110;
    }

    public static final void h(float[] r8, float r9, float r10) {
        float r02 = r8[0] * r9;
        float r12 = (r8[4] * r10) + r02;
        float r03 = ((r8[8] * 0.0f) + r12) + r8[12];
        float r32 = r8[1] * r9;
        float r42 = (r8[5] * r10) + r32;
        float r33 = ((r8[9] * 0.0f) + r42) + r8[13];
        float r52 = r8[2] * r9;
        float r6 = (r8[6] * r10) + r52;
        float r53 = ((r8[10] * 0.0f) + r6) + r8[14];
        float r7 = r8[3] * r9;
        float r92 = (r8[7] * r10) + r7;
        float r102 = ((r8[11] * 0.0f) + r92) + r8[15];
        r8[12] = r03;
        r8[13] = r33;
        r8[14] = r53;
        r8[15] = r102;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof G) == false) goto L10;
        float[] r33 = ((G) r32).f12992a;
        if (kotlin.jvm.internal.l.c(this.f12992a, r33) == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12992a);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("\n            |");
        float[] r22 = this.f12992a;
        r02.append(r22[0]);
        r02.append(' ');
        r02.append(r22[1]);
        r02.append(' ');
        r02.append(r22[2]);
        r02.append(' ');
        r02.append(r22[3]);
        r02.append("|\n            |");
        r02.append(r22[4]);
        r02.append(' ');
        r02.append(r22[5]);
        r02.append(' ');
        r02.append(r22[6]);
        r02.append(' ');
        r02.append(r22[7]);
        r02.append("|\n            |");
        r02.append(r22[8]);
        r02.append(' ');
        r02.append(r22[9]);
        r02.append(' ');
        r02.append(r22[10]);
        r02.append(' ');
        r02.append(r22[11]);
        r02.append("|\n            |");
        r02.append(r22[12]);
        r02.append(' ');
        r02.append(r22[13]);
        r02.append(' ');
        r02.append(r22[14]);
        r02.append(' ');
        r02.append(r22[15]);
        r02.append("|\n        ");
        return K5.g.b0(r02.toString());
    }
}
