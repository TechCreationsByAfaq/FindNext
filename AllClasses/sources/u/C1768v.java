package u;

/* renamed from: u.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1768v implements InterfaceC1772z {

    /* renamed from: a, reason: collision with root package name */
    public final float f15851a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15852b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15853c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15854d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15855e;

    public C1768v(float r23, float r24, float r25) {
        this.f15851a = r23;
        this.f15852b = r24;
        this.f15853c = r25;
        if (Float.isNaN(r23) == true) goto L30;
        if (Float.isNaN(r24) == true) goto L30;
        if (Float.isNaN(r25) == true) goto L30;
        if (Float.isNaN(1.0f) == true) goto L30;
        float[] r12 = new float[5];
        float r52 = (r24 - 0.0f) * 3.0f;
        float r7 = (1.0f - r24) * 3.0f;
        double r8 = r52;
        double r10 = r7;
        double r122 = 0.0f;
        double r16 = r10 * 2.0d;
        double r18 = (r8 - r16) + r122;
        int r6 = 0;
        if (r18 == 0.0d) goto L13;
        double r123 = -Math.sqrt((r10 * r10) - (r122 * r8));
        double r82 = (-r8) + r10;
        int r102 = l0.M.H((float) ((-(r123 + r82)) / r18), r12, 0);
        int r83 = l0.M.H((float) ((r123 - r82) / r18), r12, r102) + r102;
        if (r83 <= 1) goto L24;
        float r103 = r12[0];
        float r11 = r12[1];
        if (r103 <= r11) goto L22;
        r12[0] = r11;
        r12[1] = r103;
        goto L24
    L22:
        if (r103 != r11) goto L24;
        r83 = r83 - 1;
    L24:
        float r9 = (r7 - r52) * 2.0f;
        int r72 = l0.M.H((-r9) / (((0.0f - r7) * 2.0f) - r9), r12, r83) + r83;
        float r84 = Math.min(0.0f, 1.0f);
        float r92 = Math.max(0.0f, 1.0f);
    L25:
        if (r6 >= r72) goto L27;
        float r112 = r12[r6];
        float r124 = (((((((((r24 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * r112) + (((1.0f - (r24 * 2.0f)) + 0.0f) * 3.0f)) * r112) + r52) * r112) + 0.0f;
        r84 = Math.min(r84, r124);
        r92 = Math.max(r92, r124);
        r6 = r6 + 1;
        goto L25
    L27:
        long r13 = (Float.floatToRawIntBits(r84) << 32) | (Float.floatToRawIntBits(r92) & 4294967295L);
        this.f15854d = Float.intBitsToFloat((int) (r13 >> 32));
        this.f15855e = Float.intBitsToFloat((int) (r13 & 4294967295L));
        return;
    L13:
        if (r10 != r122) goto L15;
        r83 = 0;
        goto L24
    L15:
        r83 = l0.M.H((float) ((r16 - r122) / (r16 - (r122 * 2.0d))), r12, 0);
    L30:
        throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + r23 + ", " + r24 + ", " + r25 + ", 1.0.");
    }

    @Override // u.InterfaceC1772z
    public final float b(float r26) {
        if (r26 > 0.0f) goto L5;
        return r26;
    L5:
        if (r26 >= 1.0f) goto L142;
        float r52 = this.f15851a;
        float r7 = this.f15853c;
        float r8 = r7 - r26;
        double r10 = 0.0f - r26;
        double r12 = ((r10 - ((r52 - r26) * 2.0d)) + r8) * 3.0d;
        double r22 = (r6 - r4) * 3.0d;
        double r6 = (((r6 - r8) * 3.0d) + (-r4)) + (1.0f - r26);
        float r24 = Float.NaN;
        if (Math.abs(r6 - 0.0d) < 1.0E-7d) goto L9;
        double r122 = r12 / r6;
        double r23 = r22 / r6;
        double r20 = ((r23 * 3.0d) - (r122 * r122)) / 9.0d;
        double r102 = (((r10 / r6) * 27.0d) + ((((2.0d * r122) * r122) * r122) - ((9.0d * r122) * r23))) / 54.0d;
        double r62 = (r20 * r20) * r20;
        double r25 = (r102 * r102) + r62;
        double r123 = r122 / 3.0d;
        if (r25 >= 0.0d) goto L95;
        double r27 = Math.sqrt(-r62);
        double r63 = (-r102) / r27;
        if (r63 >= (-1.0d)) goto L55;
        r63 = -1.0d;
    L55:
        if (r63 <= 1.0d) goto L57;
        r63 = 1.0d;
    L57:
        double r64 = Math.acos(r63);
        double r28 = D5.b.s((float) r27) * 2.0f;
        float r82 = (float) ((Math.cos(r64 / 3.0d) * r28) - r123);
        if (r82 >= 0.0f) goto L64;
        if (r82 < (-8.34465E-7f)) goto L62;
        r82 = 0.0f;
    L69:
        if (Float.isNaN(r82) == false) goto L38;
        r82 = (float) ((Math.cos((6.283185307179586d + r64) / 3.0d) * r28) - r123);
        if (r82 >= 0.0f) goto L78;
        if (r82 < (-8.34465E-7f)) goto L76;
        r82 = 0.0f;
    L83:
        if (Float.isNaN(r82) == false) goto L38;
        float r29 = (float) ((Math.cos((r64 + 12.566370614359172d) / 3.0d) * r28) - r123);
        if (r29 >= 0.0f) goto L91;
        if (r29 >= (-8.34465E-7f)) goto L17;
    L18:
        r29 = Float.NaN;
    L24:
        r24 = r29;
    L130:
        boolean r210 = Float.isNaN(r24);
        float r32 = this.f15852b;
        if (r210 == true) goto L140;
        float r42 = (((((((r32 - 1.0f) + 0.33333334f) * r24) + (1.0f - (2.0f * r32))) * r24) + r32) * 3.0f) * r24;
        float r13 = this.f15854d;
        if (r42 >= r13) goto L135;
        r42 = r13;
    L135:
        float r14 = this.f15855e;
        if (r42 <= r14) goto L143;
        return r14;
    L143:
        return r42;
    L140:
        throw new IllegalArgumentException("The cubic curve with parameters (" + r52 + ", " + r32 + ", " + r7 + ", 1.0) has no solution at " + r26);
    L17:
        r29 = 0.0f;
        goto L24
    L91:
        if (r29 <= 1.0f) goto L24;
        if (r29 > 1.0000008f) goto L18;
    L23:
        r29 = 1.0f;
    L76:
        r82 = Float.NaN;
        goto L83
    L78:
        if (r82 <= 1.0f) goto L83;
        if (r82 > 1.0000008f) goto L76;
        r82 = 1.0f;
    L38:
        r24 = r82;
    L62:
        r82 = Float.NaN;
        goto L69
    L64:
        if (r82 <= 1.0f) goto L69;
        if (r82 > 1.0000008f) goto L62;
        r82 = 1.0f;
        goto L69
    L95:
        if (r25 != 0.0d) goto L120;
        float r211 = -D5.b.s((float) r102);
        float r65 = (float) r123;
        float r33 = (r211 * 2.0f) - r65;
        if (r33 >= 0.0f) goto L103;
        if (r33 < (-8.34465E-7f)) goto L101;
        r33 = 0.0f;
    L108:
        if (Float.isNaN(r33) == true) goto L110;
        r24 = r33;
        goto L130
    L110:
        r29 = (-r211) - r65;
        if (r29 >= 0.0f) goto L116;
        if (r29 < (-8.34465E-7f)) goto L18;
    L116:
        if (r29 <= 1.0f) goto L24;
        if (r29 > 1.0000008f) goto L18;
    L101:
        r33 = Float.NaN;
        goto L108
    L103:
        if (r33 <= 1.0f) goto L108;
        if (r33 > 1.0000008f) goto L101;
        r33 = 1.0f;
        goto L108
    L120:
        double r212 = Math.sqrt(r25);
        r29 = (float) ((D5.b.s((float) ((-r102) + r212)) - D5.b.s((float) (r102 + r212))) - r123);
        if (r29 >= 0.0f) goto L126;
        if (r29 < (-8.34465E-7f)) goto L18;
        r29 = 0.0f;
        goto L24
    L126:
        if (r29 <= 1.0f) goto L24;
        if (r29 > 1.0000008f) goto L18;
    L9:
        if (Math.abs(r12 - 0.0d) < 1.0E-7d) goto L11;
        double r66 = Math.sqrt((r22 * r22) - ((4.0d * r12) * r10));
        double r124 = r12 * 2.0d;
        r82 = (float) ((r66 - r22) / r124);
        if (r82 >= 0.0f) goto L32;
        if (r82 < (-8.34465E-7f)) goto L30;
        r82 = 0.0f;
    L37:
        if (Float.isNaN(r82) == false) goto L38;
        r29 = (float) (((-r22) - r66) / r124);
        if (r29 >= 0.0f) goto L45;
        if (r29 < (-8.34465E-7f)) goto L18;
    L45:
        if (r29 <= 1.0f) goto L24;
        if (r29 > 1.0000008f) goto L18;
    L30:
        r82 = Float.NaN;
        goto L37
    L32:
        if (r82 <= 1.0f) goto L37;
        if (r82 > 1.0000008f) goto L30;
        r82 = 1.0f;
        goto L37
    L11:
        if (Math.abs(r22 - 0.0d) < 1.0E-7d) goto L130;
        r29 = (float) ((-r10) / r22);
        if (r29 >= 0.0f) goto L20;
        if (r29 < (-8.34465E-7f)) goto L18;
    L20:
        if (r29 <= 1.0f) goto L24;
        if (r29 > 1.0000008f) goto L18;
    L142:
        return r26;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1768v) == false) goto L11;
        C1768v r33 = (C1768v) r32;
        float r02 = r33.f15851a;
        if (this.f15851a != r02) goto L11;
        if (this.f15852b != r33.f15852b) goto L11;
        if (this.f15853c != r33.f15853c) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15851a) * 31;
        int r03 = f5.f.o(this.f15852b, r02, 31);
        int r04 = f5.f.o(this.f15853c, r03, 31);
        return Float.floatToIntBits(1.0f) + r04;
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f15851a + ", b=" + this.f15852b + ", c=" + this.f15853c + ", d=1.0)";
    }
}
