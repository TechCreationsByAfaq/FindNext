package i1;

import android.graphics.Color;
import j1.AbstractC1224a;

/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1184a {

    /* renamed from: a, reason: collision with root package name */
    public final float f12491a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12492b;

    /* renamed from: c, reason: collision with root package name */
    public final float f12493c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12494d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12495e;

    /* renamed from: f, reason: collision with root package name */
    public final float f12496f;

    public C1184a(float r12, float r22, float r32, float r42, float r52, float r6) {
        this.f12491a = r12;
        this.f12492b = r22;
        this.f12493c = r32;
        this.f12494d = r42;
        this.f12495e = r52;
        this.f12496f = r6;
    }

    public static C1184a a(int r21) {
        C1197n r02 = C1197n.f12521k;
        float r12 = AbstractC1185b.f(Color.red(r21));
        float r22 = AbstractC1185b.f(Color.green(r21));
        float r32 = AbstractC1185b.f(Color.blue(r21));
        float[][] r42 = AbstractC1185b.f12500d;
        float[] r6 = r42[0];
        float r62 = (r6[2] * r32) + ((r6[1] * r22) + (r6[0] * r12));
        float[] r9 = r42[1];
        float r92 = (r9[2] * r32) + ((r9[1] * r22) + (r9[0] * r12));
        float[] r43 = r42[2];
        float r33 = (r32 * r43[2]) + ((r22 * r43[1]) + (r12 * r43[0]));
        float[][] r13 = AbstractC1185b.f12497a;
        float[] r23 = r13[0];
        float r24 = (r23[2] * r33) + ((r23[1] * r92) + (r23[0] * r62));
        float[] r44 = r13[1];
        float r45 = (r44[2] * r33) + ((r44[1] * r92) + (r44[0] * r62));
        float[] r14 = r13[2];
        float r34 = (r33 * r14[2]) + ((r92 * r14[1]) + (r62 * r14[0]));
        float[] r15 = r02.g;
        float r52 = r15[0] * r24;
        float r25 = r15[1] * r45;
        float r16 = r15[2] * r34;
        float r35 = Math.abs(r52);
        float r46 = r02.f12528h;
        float r36 = (float) Math.pow((r35 * r46) / 100.0d, 0.42d);
        float r63 = (float) Math.pow((Math.abs(r25) * r46) / 100.0d, 0.42d);
        float r47 = (float) Math.pow((Math.abs(r16) * r46) / 100.0d, 0.42d);
        float r53 = ((Math.signum(r52) * 400.0f) * r36) / (r36 + 27.13f);
        float r26 = ((Math.signum(r25) * 400.0f) * r63) / (r63 + 27.13f);
        float r17 = ((Math.signum(r16) * 400.0f) * r47) / (r47 + 27.13f);
        double r37 = r17;
        float r64 = ((float) (((r26 * (-12.0d)) + (r53 * 11.0d)) + r37)) / 11.0f;
        float r38 = ((float) ((r53 + r26) - (r37 * 2.0d))) / 9.0f;
        float r27 = r26 * 20.0f;
        float r10 = ((21.0f * r17) + ((r53 * 20.0f) + r27)) / 20.0f;
        float r54 = (((r53 * 40.0f) + r27) + r17) / 20.0f;
        float r18 = (((float) Math.atan2(r38, r64)) * 180.0f) / 3.1415927f;
        if (r18 >= 0.0f) goto L7;
        r18 = r18 + 360.0f;
    L5:
        float r152 = r18;
        float r48 = (3.1415927f * r152) / 180.0f;
        float r55 = r54 * r02.f12523b;
        float r19 = r02.f12522a;
        float r28 = r02.f12525d;
        float r56 = ((float) Math.pow(r55 / r19, r02.j * r28)) * 100.0f;
        Math.sqrt(r56 / 100.0f);
        float r110 = r19 + 4.0f;
        if (r152 >= 20.14d) goto L12;
        float r11 = 360.0f + r152;
    L13:
        float r39 = r38 * r38;
        float r162 = (((float) Math.pow(1.64d - Math.pow(0.29d, r02.f12527f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((r11 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * r02.f12526e) * r02.f12524c) * ((float) Math.sqrt(r39 + (r64 * r64)))) / (r10 + 0.305f), 0.9d))) * ((float) Math.sqrt(r56 / 100.0d));
        float r03 = r02.f12529i * r162;
        Math.sqrt((r3 * r28) / r110);
        float r182 = (1.7f * r56) / ((0.007f * r56) + 1.0f);
        float r04 = ((float) Math.log((r03 * 0.0228f) + 1.0f)) * 43.85965f;
        double r111 = r48;
        return new C1184a(r152, r162, r56, r182, r04 * ((float) Math.cos(r111)), r04 * ((float) Math.sin(r111)));
    L12:
        r11 = r152;
        goto L13
    L7:
        if (r18 < 360.0f) goto L5;
        r18 = r18 - 360.0f;
        goto L5
    }

    public static C1184a b(float r12, float r13, float r14) {
        C1197n r02 = C1197n.f12521k;
        float r15 = r02.f12525d;
        Math.sqrt(r12 / 100.0d);
        float r32 = r02.f12522a + 4.0f;
        float r42 = r02.f12529i * r13;
        Math.sqrt(((r13 / ((float) Math.sqrt(r1))) * r02.f12525d) / r32);
        float r9 = (1.7f * r12) / ((0.007f * r12) + 1.0f);
        float r16 = ((float) Math.log((r42 * 0.0228d) + 1.0d)) * 43.85965f;
        double r22 = (3.1415927f * r14) / 180.0f;
        return new C1184a(r14, r13, r12, r9, r16 * ((float) Math.cos(r22)), r16 * ((float) Math.sin(r22)));
    }

    public final int c(C1197n r17) {
        float r22 = this.f12492b;
        double r32 = r22;
        float r42 = this.f12493c;
        if (r32 == 0.0d) goto L8;
        double r9 = r42;
        if (r9 == 0.0d) goto L8;
        float r23 = r22 / ((float) Math.sqrt(r9 / 100.0d));
    L9:
        float r24 = (float) Math.pow(r23 / Math.pow(1.64d - Math.pow(0.29d, r17.f12527f), 0.73d), 1.1111111111111112d);
        double r92 = (this.f12491a * 3.1415927f) / 180.0f;
        float r33 = ((float) (Math.cos(2.0d + r92) + 3.8d)) * 0.25f;
        float r7 = r17.f12522a * ((float) Math.pow(r42 / 100.0d, (1.0d / r17.f12525d) / r17.j));
        float r34 = ((r33 * 3846.1538f) * r17.f12526e) * r17.f12524c;
        float r72 = r7 / r17.f12523b;
        float r43 = (float) Math.sin(r92);
        float r8 = (float) Math.cos(r92);
        float r10 = (11.0f * r24) * r8;
        float r93 = (((0.305f + r72) * 23.0f) * r24) / (((r24 * 108.0f) * r43) + (r10 + (r34 * 23.0f)));
        float r82 = r8 * r93;
        float r94 = r93 * r43;
        float r73 = r72 * 460.0f;
        float r35 = ((288.0f * r94) + ((451.0f * r82) + r73)) / 1403.0f;
        float r44 = ((r73 - (891.0f * r82)) - (261.0f * r94)) / 1403.0f;
        float r74 = ((r73 - (r82 * 220.0f)) - (r94 * 6300.0f)) / 1403.0f;
        float r25 = (float) Math.max(0.0d, (Math.abs(r35) * 27.13d) / (400.0d - Math.abs(r35)));
        float r36 = Math.signum(r35);
        float r83 = 100.0f / r17.f12528h;
        float r37 = (r36 * r83) * ((float) Math.pow(r25, 2.380952380952381d));
        float r45 = (Math.signum(r44) * r83) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r44) * 27.13d) / (400.0d - Math.abs(r44))), 2.380952380952381d));
        float r75 = (Math.signum(r74) * r83) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r74) * 27.13d) / (400.0d - Math.abs(r74))), 2.380952380952381d));
        float[] r12 = r17.g;
        float r38 = r37 / r12[0];
        float r46 = r45 / r12[1];
        float r76 = r75 / r12[2];
        float[][] r13 = AbstractC1185b.f12498b;
        float[] r84 = r13[0];
        float r85 = (r84[2] * r76) + ((r84[1] * r46) + (r84[0] * r38));
        float[] r95 = r13[1];
        float r96 = (r95[2] * r76) + ((r95[1] * r46) + (r95[0] * r38));
        float[] r14 = r13[2];
        return AbstractC1224a.a(r85, r96, (r76 * r14[2]) + ((r46 * r14[1]) + (r38 * r14[0])));
    L8:
        r23 = 0.0f;
        goto L9
    }
}
