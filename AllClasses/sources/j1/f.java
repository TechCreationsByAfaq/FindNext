package j1;

import android.graphics.Path;
import android.util.Log;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public char f12673a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f12674b;

    public f(char r12, float[] r22) {
        this.f12673a = r12;
        this.f12674b = r22;
    }

    public static void a(Path r51, float r52, float r53, float r54, float r55, float r56, float r57, float r58, boolean r59, boolean r60) {
        double r42 = Math.toRadians(r58);
        double r10 = Math.cos(r42);
        double r12 = Math.sin(r42);
        double r14 = r52;
        double r7 = r53;
        double r18 = (r7 * r12) + (r14 * r10);
        double r16 = r14;
        double r142 = r56;
        double r182 = r18 / r142;
        double r43 = r57;
        double r22 = ((r7 * r10) + ((-r52) * r12)) / r43;
        double r24 = r7;
        double r13 = r55;
        double r26 = ((r13 * r12) + (r54 * r10)) / r142;
        double r15 = ((r13 * r10) + ((-r54) * r12)) / r43;
        double r6 = r182 - r26;
        double r28 = r22 - r15;
        double r30 = (r182 + r26) / 2.0d;
        double r34 = (r22 + r15) / 2.0d;
        double r122 = (r28 * r28) + (r6 * r6);
        if (r122 != 0.0d) goto L6;
        Log.w("PathParser", " Points are coincident");
        return;
    L6:
        double r422 = (1.0d / r122) - 0.25d;
        if (r422 >= 0.0d) goto L10;
        Log.w("PathParser", "Points are too far apart " + r122);
        float r17 = (float) (Math.sqrt(r122) / 1.99999d);
        a(r51, r52, r53, r54, r55, r56 * r17, r57 * r17, r58, r59, r60);
        return;
    L10:
        double r123 = Math.sqrt(r422);
        double r62 = r6 * r123;
        double r124 = r123 * r28;
        if (r59 != r60) goto L13;
        double r302 = r30 - r124;
        double r342 = r34 + r62;
    L14:
        double r63 = Math.atan2(r22 - r342, r182 - r302);
        double r02 = Math.atan2(r15 - r342, r26 - r302) - r63;
        if (r02 < 0.0d) goto L17;
        boolean r8 = true;
    L18:
        if (r60 != r8) goto L20;
    L23:
        double r303 = r302 * r142;
        double r343 = r342 * r43;
        double r82 = (r303 * r10) - (r343 * r12);
        double r344 = (r343 * r10) + (r303 * r12);
        int r23 = (int) Math.ceil(Math.abs((r02 * 4.0d) / 3.141592653589793d));
        double r125 = Math.cos(r42);
        double r183 = Math.sin(r42);
        double r20 = Math.cos(r63);
        double r222 = Math.sin(r63);
        double r102 = -r142;
        double r262 = r102 * r125;
        double r304 = r43 * r183;
        double r282 = (r262 * r222) - (r304 * r20);
        double r103 = r102 * r183;
        double r44 = r43 * r125;
        double r202 = (r20 * r44) + (r222 * r103);
        double r552 = r44;
        double r03 = r02 / r23;
        int r32 = 0;
    L24:
        if (r32 >= r23) goto L26;
        double r45 = r63 + r03;
        double r223 = Math.sin(r45);
        double r36 = Math.cos(r45);
        double r572 = r03;
        double r04 = (((r142 * r125) * r36) + r82) - (r304 * r223);
        double r423 = r552;
        double r542 = r82;
        double r83 = (r423 * r223) + (((r142 * r183) * r36) + r344);
        double r40 = (r262 * r223) - (r304 * r36);
        double r224 = (r36 * r423) + (r223 * r103);
        double r64 = r45 - r63;
        double r362 = Math.tan(r64 / 2.0d);
        double r46 = ((Math.sqrt(((r362 * 3.0d) * r362) + 4.0d) - 1.0d) * Math.sin(r64)) / 3.0d;
        double r592 = r103;
        r51.rLineTo(0.0f, 0.0f);
        r51.cubicTo((float) ((r282 * r46) + r16), (float) ((r202 * r46) + r24), (float) (r04 - (r46 * r40)), (float) (r83 - (r46 * r224)), (float) r04, (float) r83);
        r32 = r32 + 1;
        r63 = r45;
        r103 = r592;
        r125 = r125;
        r23 = r23;
        r202 = r224;
        r142 = r142;
        r282 = r40;
        r16 = r04;
        r24 = r83;
        r82 = r542;
        r03 = r572;
        r552 = r423;
        goto L24
    L26:
        return;
    L20:
        if (r02 <= 0.0d) goto L22;
        r02 = r02 - 6.283185307179586d;
        goto L23
    L22:
        r02 = r02 + 6.283185307179586d;
        goto L23
    L17:
        r8 = false;
        goto L18
    L13:
        r302 = r30 + r124;
        r342 = r34 - r62;
        goto L14
    }

    public static void b(f[] r33, Path r34) {
        f[] r02 = r33;
        int r12 = 6;
        float[] r13 = new float[6];
        int r14 = r02.length;
        int r10 = 0;
        char r15 = 'm';
    L3:
        if (r10 >= r14) goto L140;
        f r9 = r02[r10];
        char r8 = r9.f12673a;
        float r22 = r13[0];
        float r32 = r13[1];
        float r42 = r13[2];
        float r52 = r13[3];
        float r6 = r13[4];
        float r7 = r13[5];
        switch(r8) {
            case 65: goto L11;
            case 67: goto L10;
            case 72: goto L9;
            case 81: goto L8;
            case 83: goto L8;
            case 86: goto L9;
            case 90: goto L7;
            case 97: goto L11;
            case 99: goto L10;
            case 104: goto L9;
            case 113: goto L8;
            case 115: goto L8;
            case 118: goto L9;
            case 122: goto L7;
            default: goto L6;
        };
    L6:
        int r222 = 2;
    L12:
        float r23 = r6;
        float r24 = r7;
        float r72 = r22;
        float r62 = r32;
        int r35 = 0;
    L13:
        float[] r25 = r9.f12674b;
        if (r35 >= r25.length) goto L139;
        if (r8 != 'A') goto L18;
        int r322 = r35;
        float r122 = r62;
        float r03 = r72;
        char r29 = r8;
        int r30 = r10;
        int r27 = r14;
        f r142 = r9;
        int r152 = r322 + 5;
        float r43 = r25[r152];
        int r26 = r322 + 6;
        float r53 = r25[r26];
        float r63 = r25[r322];
        float r73 = r25[r322 + 1];
        float r82 = r25[r322 + 2];
        if (r25[r322 + 3] == 0.0f) goto L132;
        boolean r92 = true;
    L134:
        if (r25[r322 + 4] == 0.0f) goto L136;
        boolean r102 = true;
    L137:
        a(r34, r03, r122, r43, r53, r63, r73, r82, r92, r102);
        r72 = r25[r152];
        r62 = r25[r26];
    L123:
        r52 = r62;
        r42 = r72;
    L138:
        r35 = r322 + r222;
        r9 = r142;
        r14 = r27;
        r15 = r29;
        r8 = r15;
        r10 = r30;
        goto L13
    L136:
        r102 = false;
        goto L137
    L132:
        r92 = false;
        goto L134
    L18:
        if (r8 != 'C') goto L20;
        r322 = r35;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r142 = r9;
        int r04 = r322 + 2;
        int r83 = r322 + 3;
        int r93 = r322 + 4;
        int r103 = r322 + 5;
        r34.cubicTo(r25[r322], r25[r322 + 1], r25[r04], r25[r83], r25[r93], r25[r103]);
        r72 = r25[r93];
        r62 = r25[r103];
        float r05 = r25[r04];
        float r16 = r25[r83];
    L126:
        r42 = r05;
        r52 = r16;
        goto L138
    L20:
        if (r8 != 'H') goto L22;
        r322 = r35;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r142 = r9;
        r34.lineTo(r25[r322], r62);
        r72 = r25[r322];
        goto L138
    L22:
        if (r8 != 'Q') goto L24;
        r322 = r35;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r142 = r9;
        float r06 = r25[r322];
        int r36 = r322 + 1;
        float r17 = r25[r36];
        int r28 = r322 + 2;
        int r54 = r322 + 3;
        r34.quadTo(r06, r17, r25[r28], r25[r54]);
        r05 = r25[r322];
        r16 = r25[r36];
        r72 = r25[r28];
        r62 = r25[r54];
        goto L126
    L24:
        if (r8 != 'V') goto L26;
        r322 = r35;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r142 = r9;
        r34.lineTo(r72, r25[r322]);
        r62 = r25[r322];
        goto L138
    L26:
        if (r8 != 'a') goto L28;
        r322 = r35;
        float r123 = r62;
        float r07 = r72;
        int r153 = r322 + 5;
        float r44 = r25[r153] + r07;
        int r262 = r322 + 6;
        float r55 = r25[r262] + r123;
        float r64 = r25[r322];
        float r74 = r25[r322 + 1];
        float r272 = r25[r322 + 2];
        if (r25[r322 + 3] == 0.0f) goto L117;
        boolean r252 = true;
    L119:
        if (r25[r322 + 4] == 0.0f) goto L121;
        boolean r282 = true;
    L122:
        r29 = r8;
        r27 = r14;
        r142 = r9;
        r30 = r10;
        a(r34, r07, r123, r44, r55, r64, r74, r272, r252, r282);
        r72 = r07 + r25[r153];
        r62 = r123 + r25[r262];
        goto L123
    L121:
        r282 = false;
        goto L122
    L117:
        r252 = false;
        goto L119
    L28:
        if (r8 != 'c') goto L30;
        r322 = r35;
        float r124 = r62;
        float r08 = r72;
        int r154 = r322 + 2;
        int r253 = r322 + 3;
        int r263 = r322 + 4;
        int r273 = r322 + 5;
        r34.rCubicTo(r25[r322], r25[r322 + 1], r25[r154], r25[r253], r25[r263], r25[r273]);
        float r75 = r08 + r25[r154];
        float r65 = r124 + r25[r253];
        float r09 = r08 + r25[r263];
        float r18 = r25[r273] + r124;
    L75:
        r52 = r65;
        r42 = r75;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r72 = r09;
        r62 = r18;
    L52:
        r142 = r9;
        goto L138
    L30:
        if (r8 != 'h') goto L32;
        r322 = r35;
        r34.rLineTo(r25[r322], 0.0f);
        r72 = r72 + r25[r322];
    L51:
        r29 = r8;
        r30 = r10;
        r27 = r14;
        goto L52
    L32:
        if (r8 != 'q') goto L34;
        r322 = r35;
        float r125 = r62;
        float r010 = r72;
        int r37 = r322 + 1;
        int r45 = r322 + 2;
        int r66 = r322 + 3;
        r34.rQuadTo(r25[r322], r25[r37], r25[r45], r25[r66]);
        float r76 = r010 + r25[r322];
        float r19 = r25[r37] + r125;
        float r011 = r010 + r25[r45];
        r62 = r125 + r25[r66];
        r52 = r19;
        r42 = r76;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r72 = r011;
        goto L52
    L34:
        if (r8 != 'v') goto L36;
        r322 = r35;
        r34.rLineTo(0.0f, r25[r322]);
        r62 = r62 + r25[r322];
        goto L51
    L36:
        if (r8 != 'L') goto L38;
        r322 = r35;
        int r38 = r322 + 1;
        r34.lineTo(r25[r322], r25[r38]);
        r72 = r25[r322];
        r62 = r25[r38];
        goto L51
    L38:
        if (r8 != 'M') goto L40;
        r322 = r35;
        r72 = r25[r322];
        r62 = r25[r322 + 1];
        if (r322 <= 0) goto L108;
        r34.lineTo(r72, r62);
        goto L51
    L108:
        r34.moveTo(r72, r62);
    L80:
        r24 = r62;
        r23 = r72;
        goto L51
    L40:
        if (r8 != 'S') goto L42;
        r322 = r35;
        float r126 = r62;
        float r012 = r72;
        if (r15 == 'c') goto L103;
        if (r15 == 's') goto L103;
        if (r15 == 'C') goto L103;
        if (r15 == 'S') goto L103;
        float r210 = r012;
        float r39 = r126;
    L104:
        int r013 = r322 + 1;
        int r127 = r322 + 2;
        int r155 = r322 + 3;
        r34.cubicTo(r210, r39, r25[r322], r25[r013], r25[r127], r25[r155]);
        float r110 = r25[r322];
        float r014 = r25[r013];
        r72 = r25[r127];
        r62 = r25[r155];
        r52 = r014;
        r42 = r110;
    L103:
        r39 = (r126 * 2.0f) - r52;
        r210 = (r012 * 2.0f) - r42;
        goto L104
    L42:
        if (r8 != 'T') goto L44;
        r322 = r35;
        float r156 = r62;
        float r015 = r72;
        if (r15 != 'q') goto L85;
    L92:
        r75 = (r015 * 2.0f) - r42;
        r65 = (r156 * 2.0f) - r52;
    L93:
        int r310 = r322 + 1;
        r34.quadTo(r75, r65, r25[r322], r25[r310]);
        r09 = r25[r322];
        r18 = r25[r310];
        goto L75
    L85:
        if (r15 == 't') goto L92;
        if (r15 == 'Q') goto L92;
        if (r15 == 'T') goto L92;
        r75 = r015;
        r65 = r156;
        goto L93
    L44:
        if (r8 != 'l') goto L46;
        r322 = r35;
        int r311 = r322 + 1;
        r34.rLineTo(r25[r322], r25[r311]);
        r72 = r72 + r25[r322];
        r62 = r62 + r25[r311];
        goto L51
    L46:
        if (r8 == 'm') goto L76;
        if (r8 == 's') goto L65;
        if (r8 == 't') goto L54;
        r322 = r35;
        goto L51
    L54:
        if (r15 == 'q') goto L62;
        if (r15 == 't') goto L62;
        if (r15 == 'Q') goto L62;
        if (r15 == 'T') goto L62;
        float r111 = 0.0f;
        float r157 = 0.0f;
    L63:
        int r56 = r35 + 1;
        r34.rQuadTo(r157, r111, r25[r35], r25[r56]);
        float r158 = r157 + r72;
        float r112 = r111 + r62;
        r72 = r72 + r25[r35];
        r62 = r62 + r25[r56];
        r52 = r112;
        r322 = r35;
        r29 = r8;
        r30 = r10;
        r27 = r14;
        r42 = r158;
    L62:
        r157 = r72 - r42;
        r111 = r62 - r52;
        goto L63
    L65:
        if (r15 == 'c') goto L73;
        if (r15 == 's') goto L73;
        if (r15 == 'C') goto L73;
        if (r15 == 'S') goto L73;
        float r46 = 0.0f;
        float r254 = 0.0f;
    L74:
        int r128 = r35 + 1;
        int r264 = r35 + 2;
        int r283 = r35 + 3;
        r322 = r35;
        float r159 = r62;
        float r016 = r72;
        r34.rCubicTo(r254, r46, r25[r35], r25[r128], r25[r264], r25[r283]);
        r75 = r016 + r25[r322];
        r65 = r159 + r25[r128];
        r09 = r016 + r25[r264];
        r18 = r25[r283] + r159;
    L73:
        float r113 = r72 - r42;
        r46 = r62 - r52;
        r254 = r113;
        goto L74
    L76:
        r322 = r35;
        float r114 = r25[r322];
        r72 = r72 + r114;
        float r017 = r25[r322 + 1];
        r62 = r62 + r017;
        if (r322 <= 0) goto L79;
        r34.rLineTo(r114, r017);
        goto L51
    L79:
        r34.rMoveTo(r114, r017);
        goto L80
    L139:
        r13[0] = r72;
        r13[1] = r62;
        r13[2] = r42;
        r13[3] = r52;
        r13[4] = r23;
        r13[5] = r24;
        r15 = r9.f12673a;
        r10 = r10 + 1;
        r02 = r33;
        r14 = r14;
        r12 = 6;
        goto L3
    L7:
        r34.close();
        r34.moveTo(r6, r7);
        r22 = r6;
        r42 = r22;
        r32 = r7;
        r52 = r32;
        goto L6
    L8:
        r222 = 4;
        goto L12
    L9:
        r222 = 1;
        goto L12
    L10:
        r222 = r12;
        goto L12
    L11:
        r222 = 7;
        goto L12
    }

    public f(f r22) {
        this.f12673a = r22.f12673a;
        float[] r23 = r22.f12674b;
        this.f12674b = v0.c.C(r23, r23.length);
    }
}
