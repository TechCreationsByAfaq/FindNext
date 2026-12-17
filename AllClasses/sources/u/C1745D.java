package u;

import B3.C0092q;

/* renamed from: u.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1745D implements InterfaceC1744C {

    /* renamed from: a, reason: collision with root package name */
    public final float f15600a;

    /* renamed from: b, reason: collision with root package name */
    public final T f15601b;

    public C1745D(float r52, float r6, float r7) {
        this.f15600a = r7;
        T r72 = new T();
        r72.f15646a = 1.0f;
        double r12 = Math.sqrt(50.0d);
        r72.f15647b = r12;
        r72.g = 1.0f;
        if (r52 < 0.0f) goto L11;
        r72.g = r52;
        r72.f15648c = false;
        if (((float) (r12 * r12)) <= 0.0f) goto L9;
        r72.f15647b = Math.sqrt(r6);
        r72.f15648c = false;
        this.f15601b = r72;
        return;
    L9:
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    L11:
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r12) {
        return new C0092q(this);
    }

    @Override // u.InterfaceC1744C
    public final float b(long r32, float r52, float r6, float r7) {
        T r02 = this.f15601b;
        r02.f15646a = r6;
        return Float.intBitsToFloat((int) (r02.a(r52, r7, r32 / 1000000) >> 32));
    }

    @Override // u.InterfaceC1744C
    public final float c(long r32, float r52, float r6, float r7) {
        T r02 = this.f15601b;
        r02.f15646a = r6;
        return Float.intBitsToFloat((int) (r02.a(r52, r7, r32 / 1000000) & 4294967295L));
    }

    @Override // u.InterfaceC1744C
    public final long d(float r31, float r32, float r33) {
        T r12 = this.f15601b;
        double r22 = r12.f15647b;
        float r23 = (float) (r22 * r22);
        float r13 = r12.g;
        float r42 = this.f15600a;
        float r34 = (r31 - r32) / r42;
        float r43 = r33 / r42;
        if (r13 != 0.0f) goto L5;
        long r14 = 9223372036854L;
    L103:
        return r14 * 1000000;
    L5:
        double r52 = r23;
        double r15 = r13;
        double r7 = r43;
        double r35 = r34;
        double r9 = 1.0f;
        double r132 = (r15 * 2.0d) * Math.sqrt(r52);
        double r152 = (r132 * r132) - (r52 * 4.0d);
        double r53 = -r132;
        if (r152 >= 0.0d) goto L8;
        double r20 = r9;
        C1767u r11 = new C1767u(0.0d, Math.sqrt(Math.abs(r152)));
    L9:
        r11.f15849a = (r11.f15849a + r53) * 0.5d;
        r11.f15850b *= 0.5d;
        if (r152 >= 0.0d) goto L12;
        C1767u r122 = r11;
        C1767u r92 = new C1767u(0.0d, Math.sqrt(Math.abs(r152)));
    L13:
        double r133 = -1;
        double r10 = r92.f15849a * r133;
        double r02 = r92.f15850b * r133;
        r92.f15849a = (r10 + r53) * 0.5d;
        r92.f15850b = r02 * 0.5d;
        if (r35 == 0.0d) goto L16;
    L19:
        if (r35 >= 0.0d) goto L21;
        r7 = -r7;
    L21:
        double r03 = Math.abs(r35);
        if (r15 <= 1.0d) goto L60;
        double r24 = r122.f15849a;
        double r134 = r92.f15849a;
        double r222 = (r24 * r03) - r7;
        double r72 = r24 - r134;
        double r54 = r222 / r72;
        double r04 = r03 - r54;
        double r93 = Math.log(Math.abs(r20 / r04)) / r24;
        double r112 = Math.log(Math.abs(r20 / r54)) / r134;
        if (Double.isInfinite(r93) == false) goto L26;
    L32:
        r93 = r112;
    L33:
        double r113 = r04 * r24;
        double r312 = r93;
        double r94 = Math.log(r113 / ((-r54) * r134)) / (r134 - r24);
        if (Double.isNaN(r94) == false) goto L36;
    L37:
        double r95 = r20;
        double r202 = r04;
        double r96 = -r95;
        double r16 = r312;
    L51:
        double r73 = r54 * r134;
        if (Math.abs((Math.exp(r134 * r16) * r73) + (Math.exp(r24 * r16) * r113)) < 1.0E-4d) goto L101;
        double r05 = 0.001d;
        int r153 = 0;
        double r18 = Double.MAX_VALUE;
    L56:
        if (r18 <= r05) goto L101;
        if (r153 >= 100) goto L101;
        r153 = r153 + 1;
        double r06 = r24 * r16;
        double r223 = r134 * r16;
        double r07 = r16 - ((((Math.exp(r223) * r54) + (Math.exp(r06) * r202)) + r96) / ((Math.exp(r223) * r73) + (Math.exp(r06) * r113)));
        r18 = Math.abs(r16 - r07);
        r16 = r07;
        r05 = 0.001d;
    L101:
        long r08 = (long) (1000.0d * r16);
    L18:
        r14 = r08;
        goto L103
    L36:
        if (r94 <= 0.0d) goto L37;
        if (r94 > 0.0d) goto L41;
    L49:
        r96 = r20;
        r202 = r04;
        r16 = Math.log((-((r54 * r134) * r134)) / (r113 * r24)) / r72;
        goto L51
    L41:
        if ((-((Math.exp(r94 * r134) * r54) + (Math.exp(r24 * r94) * r04))) >= r20) goto L49;
        if (r54 > 0.0d) goto L45;
    L47:
        r16 = r312;
        double r97 = r20;
    L48:
        r96 = -r97;
        r202 = r04;
        goto L51
    L45:
        if (r04 >= 0.0d) goto L47;
        r97 = r20;
        r16 = 0.0d;
        goto L48
    L26:
        if (Double.isNaN(r93) == true) goto L32;
        if (Double.isInfinite(r112) == true) goto L33;
        if (Double.isNaN(r112) == true) goto L33;
        r93 = Math.max(r93, r112);
        goto L33
    L60:
        C1767u r44 = r122;
        double r98 = r20;
        if (r15 >= 1.0d) goto L63;
        double r25 = r44.f15849a;
        double r74 = (r7 - (r25 * r03)) / r44.f15850b;
        r16 = Math.log(r98 / Math.sqrt((r74 * r74) + (r03 * r03))) / r25;
        goto L101
    L63:
        double r26 = r44.f15849a;
        double r45 = r26 * r03;
        double r75 = r7 - r45;
        double r114 = Math.log(Math.abs(r98 / r03)) / r26;
        double r135 = Math.log(Math.abs(r98 / r75));
        double r203 = r135;
        int r6 = 0;
    L65:
        if (r6 >= 6) goto L67;
        r203 = r135 - Math.log(Math.abs(r203 / r26));
        r6 = r6 + 1;
        goto L65
    L67:
        double r136 = r203 / r26;
        if (Double.isInfinite(r114) == false) goto L70;
    L76:
        r114 = r136;
    L77:
        double r137 = (-(r45 + r75)) / (r26 * r75);
        double r204 = r26 * r137;
        double r242 = Math.exp(r204) * r03;
        double r262 = r114;
        double r115 = (Math.exp(r204) * (r75 * r137)) + r242;
        if (Double.isNaN(r137) == false) goto L80;
    L94:
        r98 = -r98;
        double r116 = r262;
    L95:
        r16 = r116;
        int r62 = 0;
        double r138 = Double.MAX_VALUE;
    L97:
        if (r138 <= 0.001d) goto L101;
        if (r62 >= 100) goto L101;
        r62 = r62 + 1;
        double r182 = r26 * r16;
        double r142 = r16 - (((Math.exp(r182) * ((r75 * r16) + r03)) + r98) / (Math.exp(r182) * (((r182 + 1) * r75) + r45)));
        r138 = Math.abs(r16 - r142);
        r16 = r142;
        goto L97
    L80:
        if (r137 <= 0.0d) goto L94;
        if (r137 > 0.0d) goto L85;
    L93:
        r116 = (-(2.0d / r26)) - (r03 / r75);
        goto L95
    L85:
        if ((-r115) >= r98) goto L93;
        if (r75 < 0.0d) goto L89;
    L91:
        double r139 = r262;
    L92:
        r98 = -r98;
        r116 = r139;
        goto L95
    L89:
        if (r03 <= 0.0d) goto L91;
        r139 = 0.0d;
        goto L92
    L70:
        if (Double.isNaN(r114) == true) goto L76;
        if (Double.isInfinite(r136) == true) goto L77;
        if (Double.isNaN(r136) == true) goto L77;
        r114 = Math.max(r114, r136);
        goto L77
    L16:
        if (r7 != 0.0d) goto L19;
        r08 = 0;
        goto L18
    L12:
        r122 = r11;
        r92 = new C1767u(Math.sqrt(r152), 0.0d);
        goto L13
    L8:
        r20 = r9;
        r11 = new C1767u(Math.sqrt(r152), 0.0d);
        goto L9
    }

    @Override // u.InterfaceC1744C
    public final float e(float r12, float r22, float r32) {
        return 0.0f;
    }
}
