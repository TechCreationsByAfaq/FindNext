package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class M0 extends x0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10735c;

    public /* synthetic */ M0(int r12) {
        this.f10735c = r12;
    }

    public static int X(byte[] r22, int r32, long r42, int r6) {
        if (r6 != 0) goto L4;
        x0 r23 = O0.f10757a;
        if (r32 <= (-12)) goto L17;
        return -1;
    L17:
        return r32;
    L4:
        if (r6 == 1) goto L12;
        if (r6 != 2) goto L10;
        return O0.e(r32, L0.g(r22, r42), L0.g(r22, r42 + 1));
    L10:
        throw new AssertionError();
    L12:
        return O0.d(r32, L0.g(r22, r42));
    }

    @Override // com.google.protobuf.x0
    public final String H(byte[] r13, int r14, int r15) {
        switch(this.f10735c) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        Charset r12 = K.f10723a;
        String r02 = new String(r13, r14, r15, r12);
        if (r02.contains("�") == true) goto L8;
    L9:
        return r02;
    L8:
        if (Arrays.equals(r02.getBytes(r12), Arrays.copyOfRange(r13, r14, r15 + r14)) == true) goto L9;
        throw M.c();
    L13:
        if (((r14 | r15) | ((r13.length - r14) - r15)) < 0) goto L52;
        int r42 = r14 + r15;
        char[] r152 = new char[r15];
        int r52 = 0;
    L15:
        if (r14 >= r42) goto L20;
        byte r6 = r13[r14];
        if (x0.b(r6) == false) goto L20;
        r14 = r14 + 1;
        r152[r52] = (char) r6;
        r52 = r52 + 1;
    L20:
        int r11 = r52;
    L21:
        if (r14 >= r42) goto L50;
        int r53 = r14 + 1;
        byte r62 = r13[r14];
        if (x0.b(r62) == true) goto L24;
        if (r62 < (-32)) goto L33;
        if (r62 < (-16)) goto L40;
        if (r53 >= (r42 - 2)) goto L48;
        byte r8 = r13[r53];
        int r54 = r14 + 3;
        byte r7 = r13[r14 + 2];
        r14 = r14 + 4;
        x0.a(r62, r8, r7, r13[r54], r152, r11);
        r11 = r11 + 2;
        goto L21
    L48:
        throw M.c();
    L40:
        if (r53 >= (r42 - 1)) goto L43;
        int r72 = r14 + 2;
        r14 = r14 + 3;
        x0.d(r62, r13[r53], r13[r72], r152, r11);
        r11 = r11 + 1;
        goto L21
    L43:
        throw M.c();
    L33:
        if (r53 >= r42) goto L36;
        r14 = r14 + 2;
        x0.c(r62, r13[r53], r152, r11);
        r11 = r11 + 1;
        goto L21
    L36:
        throw M.c();
    L24:
        int r142 = r11 + 1;
        r152[r11] = (char) r62;
    L25:
        if (r53 >= r42) goto L30;
        byte r63 = r13[r53];
        if (x0.b(r63) == false) goto L30;
        r53 = r53 + 1;
        r152[r142] = (char) r63;
        r142 = r142 + 1;
    L30:
        r11 = r142;
        r14 = r53;
        goto L21
    L50:
        return new String(r152, 0, r11);
    L52:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r13.length), Integer.valueOf(r14), Integer.valueOf(r15)}));
    }

    @Override // com.google.protobuf.x0
    public final String J(ByteBuffer r23, int r24, int r25) {
        boolean r42 = true;
        switch(this.f10735c) {
            case 0: goto L58;
            default: goto L5;
        };
    L5:
        if (((r24 | r25) | ((r23.limit() - r24) - r25)) < 0) goto L56;
        long r6 = L0.f10729c.j(L0.g, r23) + r24;
        long r8 = r25 + r6;
        char[] r02 = new char[r25];
        int r12 = 0;
    L8:
        if (r6 >= r8) goto L14;
        byte r10 = L0.f10729c.e(r6);
        if (x0.b(r10) == false) goto L14;
        r6 = r6 + 1;
        r02[r12] = (char) r10;
        r12 = r12 + 1;
    L14:
        if (r6 >= r8) goto L54;
        long r102 = r6 + 1;
        K0 r122 = L0.f10729c;
        byte r13 = r122.e(r6);
        if (x0.b(r13) == false) goto L26;
        int r62 = r12 + 1;
        r02[r12] = (char) r13;
    L19:
        if (r102 >= r8) goto L24;
        byte r14 = L0.f10729c.e(r102);
        if (x0.b(r14) == false) goto L24;
        r102 = r102 + 1;
        r02[r62] = (char) r14;
        r62 = r62 + 1;
    L24:
        r12 = r62;
        r6 = r102;
    L50:
        r42 = true;
        goto L14
    L26:
        if (r13 >= (-32)) goto L28;
        boolean r142 = r42;
    L30:
        if (r142 == false) goto L37;
        if (r102 >= r8) goto L35;
        r6 = r6 + 2;
        x0.c(r13, r122.e(r102), r02, r12);
        r12 = r12 + 1;
        goto L50
    L35:
        throw M.c();
    L37:
        if (r13 >= (-16)) goto L39;
        boolean r143 = r42;
    L41:
        if (r143 == false) goto L48;
        if (r102 >= (r8 - 1)) goto L46;
        long r144 = r6 + 2;
        r6 = r6 + 3;
        x0.d(r13, r122.e(r102), r122.e(r144), r02, r12);
        r12 = r12 + 1;
        goto L50
    L46:
        throw M.c();
    L48:
        if (r102 >= (r8 - 2)) goto L52;
        byte r11 = r122.e(r102);
        long r43 = r6 + 3;
        byte r145 = r122.e(r6 + 2);
        r6 = r6 + 4;
        x0.a(r13, r11, r145, r122.e(r43), r02, r12);
        r12 = r12 + 2;
        goto L50
    L52:
        throw M.c();
    L39:
        r143 = false;
        goto L41
    L28:
        r142 = false;
        goto L30
    L54:
        return new String(r02, 0, r12);
    L56:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r23.limit()), Integer.valueOf(r24), Integer.valueOf(r25)}));
    L58:
        return x0.I(r23, r24, r25);
    }

    @Override // com.google.protobuf.x0
    public final int P(String r24, byte[] r25, int r26, int r27) {
        switch(this.f10735c) {
            case 0: goto L57;
            default: goto L4;
        };
    L4:
        long r52 = r26;
        long r7 = r27 + r52;
        int r9 = r24.length();
        String r10 = " at index ";
        String r11 = "Failed writing ";
        if (r9 > r27) goto L56;
        if ((r25.length - r27) < r26) goto L56;
        int r22 = 0;
    L9:
        long r12 = 1;
        if (r22 >= r9) goto L14;
        char r14 = r24.charAt(r22);
        if (r14 >= 128) goto L14;
        L0.l(r25, r52, (byte) r14);
        r22 = r22 + 1;
        r52 = 1 + r52;
    L14:
        if (r22 == r9) goto L54;
    L16:
        if (r22 >= r9) goto L54;
        char r142 = r24.charAt(r22);
        if (r142 >= 128) goto L23;
        if (r52 >= r7) goto L23;
        L0.l(r25, r52, (byte) r142);
        String r18 = r11;
        r52 = r52 + r12;
        String r15 = r10;
    L40:
        r22 = r22 + 1;
        r10 = r15;
        r11 = r18;
        r12 = 1;
    L23:
        if (r142 < 2048) goto L25;
    L27:
        r15 = r10;
        r18 = r11;
        if (r142 < 55296) goto L31;
        if (57343 < r142) goto L31;
    L34:
        if (r52 > (r7 - 4)) goto L44;
        int r32 = r22 + 1;
        if (r32 == r9) goto L43;
        char r23 = r24.charAt(r32);
        if (Character.isSurrogatePair(r142, r23) == false) goto L41;
        int r28 = Character.toCodePoint(r142, r23);
        L0.l(r25, r52, (byte) ((r28 >>> 18) | 240));
        L0.l(r25, r52 + 1, (byte) (((r28 >>> 12) & 63) | 128));
        long r122 = 3 + r52;
        L0.l(r25, r52 + 2, (byte) (((r28 >>> 6) & 63) | 128));
        r52 = r52 + 4;
        L0.l(r25, r122, (byte) ((r28 & 63) | 128));
        r22 = r32;
        goto L40
    L41:
        r22 = r32;
    L43:
        throw new N0(r22 - 1, r9);
    L44:
        if (55296 > r142) goto L53;
        if (r142 > 57343) goto L53;
        int r13 = r22 + 1;
        if (r13 == r9) goto L51;
        if (Character.isSurrogatePair(r142, r24.charAt(r13)) == true) goto L53;
    L51:
        throw new N0(r22, r9);
    L53:
        throw new ArrayIndexOutOfBoundsException(r18 + r142 + r15 + r52);
    L31:
        if (r52 > (r7 - 3)) goto L34;
        L0.l(r25, r52, (byte) ((r142 >>> '\f') | 480));
        long r123 = r52 + 2;
        L0.l(r25, r52 + 1, (byte) (((r142 >>> 6) & 63) | 128));
        r52 = r52 + 3;
        L0.l(r25, r123, (byte) ((r142 & '?') | 128));
        goto L40
    L25:
        if (r52 > (r7 - 2)) goto L27;
        r15 = r10;
        r18 = r11;
        long r102 = r52 + r12;
        L0.l(r25, r52, (byte) ((r142 >>> 6) | 960));
        r52 = r52 + 2;
        L0.l(r25, r102, (byte) ((r142 & '?') | 128));
    L54:
        return (int) r52;
    L56:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r24.charAt(r9 - 1) + " at index " + (r26 + r27));
    L57:
        int r33 = r24.length();
        int r42 = r27 + r26;
        int r53 = 0;
    L59:
        if (r53 >= r33) goto L65;
        int r72 = r53 + r26;
        if (r72 >= r42) goto L65;
        char r8 = r24.charAt(r53);
        if (r8 >= 128) goto L65;
        r25[r72] = (byte) r8;
        r53 = r53 + 1;
    L65:
        if (r53 == r33) goto L128;
        int r29 = r26 + r53;
    L68:
        if (r53 >= r33) goto L106;
        char r73 = r24.charAt(r53);
        if (r73 >= 128) goto L74;
        if (r29 >= r42) goto L74;
        r25[r29] = (byte) r73;
        r29 = r29 + 1;
    L91:
        r53 = r53 + 1;
    L74:
        if (r73 >= 2048) goto L79;
        if (r29 > (r42 - 2)) goto L79;
        int r82 = r29 + 1;
        r25[r29] = (byte) ((r73 >>> 6) | 960);
        r29 = r29 + 2;
        r25[r82] = (byte) ((r73 & '?') | 128);
    L79:
        if (r73 < 55296) goto L82;
        if (57343 < r73) goto L82;
    L85:
        if (r29 > (r42 - 4)) goto L95;
        int r83 = r53 + 1;
        if (r83 == r24.length()) goto L94;
        char r54 = r24.charAt(r83);
        if (Character.isSurrogatePair(r73, r54) == false) goto L92;
        int r55 = Character.toCodePoint(r73, r54);
        r25[r29] = (byte) ((r55 >>> 18) | 240);
        r25[r29 + 1] = (byte) (((r55 >>> 12) & 63) | 128);
        int r74 = r29 + 3;
        r25[r29 + 2] = (byte) (((r55 >>> 6) & 63) | 128);
        r29 = r29 + 4;
        r25[r74] = (byte) ((r55 & 63) | 128);
        r53 = r83;
        goto L91
    L92:
        r53 = r83;
    L94:
        throw new N0(r53 - 1, r33);
    L95:
        if (55296 > r73) goto L104;
        if (r73 > 57343) goto L104;
        int r16 = r53 + 1;
        if (r16 == r24.length()) goto L102;
        if (Character.isSurrogatePair(r73, r24.charAt(r16)) == true) goto L104;
    L102:
        throw new N0(r53, r33);
    L104:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r73 + " at index " + r29);
    L82:
        if (r29 > (r42 - 3)) goto L85;
        r25[r29] = (byte) ((r73 >>> '\f') | 480);
        int r92 = r29 + 2;
        r25[r29 + 1] = (byte) (((r73 >>> 6) & 63) | 128);
        r29 = r29 + 3;
        r25[r92] = (byte) ((r73 & '?') | 128);
        goto L91
    L106:
        return r29;
    L128:
        return r26 + r33;
    }

    @Override // com.google.protobuf.x0
    public final int U(int r24, byte[] r25, int r26, int r27) {
        int r22 = r26;
        byte r8 = -16;
        switch(this.f10735c) {
            case 0: goto L129;
            default: goto L5;
        };
    L5:
        if (((r22 | r27) | (r25.length - r27)) < 0) goto L127;
        long r13 = r22;
        long r23 = r27;
        if (r24 != 0) goto L9;
    L54:
        int r02 = (int) (r23 - r13);
        if (r02 >= 16) goto L57;
        int r32 = 0;
    L75:
        int r03 = r02 - r32;
        long r132 = r13 + r32;
    L76:
        byte r28 = 0;
    L77:
        if (r03 <= 0) goto L82;
        long r29 = r132 + 1;
        byte r6 = L0.g(r25, r132);
        int r7 = -1;
        if (r6 < 0) goto L81;
        r03 = r03 - 1;
        r132 = r29;
        r28 = r6;
        goto L77
    L81:
        r132 = r29;
        r28 = r6;
    L83:
        if (r03 == 0) goto L84;
        int r33 = r03 - 1;
        if (r28 >= (-32)) goto L97;
        if (r33 == 0) goto L288;
        r03 = r03 - 2;
        if (r28 < (-62)) goto L289;
        long r210 = r132 + 1;
        if (L0.g(r25, r132) > (-65)) goto L289;
        r132 = r210;
    L124:
        r8 = -16;
    L289:
        return r7;
    L288:
        return r28;
    L97:
        if (r28 >= r8) goto L113;
        if (r33 < 2) goto L290;
        r03 = r03 - 3;
        long r72 = r132 + 1;
        byte r34 = L0.g(r25, r132);
        if (r34 > (-65)) goto L18;
        if (r28 != (-32)) goto L107;
        if (r34 < (-96)) goto L18;
    L107:
        if (r28 != (-19)) goto L109;
        if (r34 >= (-96)) goto L18;
    L109:
        r132 = r132 + 2;
        if (L0.g(r25, r72) <= (-65)) goto L124;
    L18:
        return -1;
    L290:
        return X(r25, r28, r132, r33);
    L113:
        if (r33 < 3) goto L291;
        r03 = r03 - 4;
        long r73 = r132 + 1;
        byte r35 = L0.g(r25, r132);
        if (r35 > (-65)) goto L18;
        if ((((r35 + 112) + (r28 << 28)) >> 30) != 0) goto L18;
        long r9 = 2 + r132;
        if (L0.g(r25, r73) > (-65)) goto L18;
        r132 = r132 + 3;
        if (L0.g(r25, r9) <= (-65)) goto L124;
    L291:
        return X(r25, r28, r132, r33);
    L84:
        return 0;
    L82:
        r7 = -1;
        goto L83
    L57:
        int r211 = 8 - (((int) r13) & 7);
        long r92 = r13;
        r32 = 0;
    L58:
        if (r32 >= r211) goto L63;
        long r20 = r92 + 1;
        if (L0.g(r25, r92) < 0) goto L75;
        r32 = r32 + 1;
        r92 = r20;
    L63:
        int r212 = r32 + 8;
        if (r212 > r02) goto L69;
        if ((L0.f10729c.j(L0.f10732f + r92, r25) & (-9187201950435737472L)) != 0) goto L69;
        r92 = r92 + 8;
        r32 = r212;
    L69:
        if (r32 >= r02) goto L74;
        long r62 = r92 + 1;
        if (L0.g(r25, r92) < 0) goto L75;
        r32 = r32 + 1;
        r92 = r62;
        goto L69
    L74:
        r32 = r02;
        goto L75
    L9:
        if (r13 >= r23) goto L292;
        byte r12 = (byte) r24;
        if (r12 >= (-32)) goto L19;
        if (r12 < (-62)) goto L18;
        long r19 = r13 + 1;
        if (L0.g(r25, r13) > (-65)) goto L18;
    L17:
        r13 = r19;
        goto L54
    L19:
        if (r12 >= (-16)) goto L34;
        byte r04 = (byte) (~(r24 >> 8));
        if (r04 != 0) goto L26;
        long r192 = r13 + 1;
        r04 = L0.g(r25, r13);
        if (r192 >= r23) goto L284;
        r13 = r192;
        goto L26
    L284:
        return O0.d(r12, r04);
    L26:
        if (r04 > (-65)) goto L18;
        if (r12 != (-32)) goto L29;
        if (r04 < (-96)) goto L18;
    L29:
        if (r12 != (-19)) goto L31;
        if (r04 >= (-96)) goto L18;
    L31:
        r19 = r13 + 1;
        if (L0.g(r25, r13) <= (-65)) goto L17;
    L34:
        byte r93 = (byte) (~(r24 >> 8));
        if (r93 != 0) goto L40;
        long r202 = r13 + 1;
        r93 = L0.g(r25, r13);
        if (r202 >= r23) goto L285;
        r13 = r202;
        byte r05 = 0;
    L41:
        if (r05 != 0) goto L46;
        long r203 = r13 + 1;
        r05 = L0.g(r25, r13);
        if (r203 >= r23) goto L286;
        r13 = r203;
        goto L46
    L286:
        return O0.e(r12, r93, r05);
    L46:
        if (r93 > (-65)) goto L18;
        if ((((r93 + 112) + (r12 << 28)) >> 30) != 0) goto L18;
        if (r05 > (-65)) goto L18;
        long r204 = r13 + 1;
        if (L0.g(r25, r13) > (-65)) goto L18;
        r13 = r204;
        goto L54
    L285:
        return O0.d(r12, r93);
    L40:
        r05 = (byte) (r24 >> 16);
        goto L41
    L292:
        return r24;
    L127:
        throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r25.length), Integer.valueOf(r26), Integer.valueOf(r27)}));
    L129:
        if (r24 == 0) goto L178;
        if (r22 >= r27) goto L297;
        byte r82 = (byte) r24;
        if (r82 >= (-32)) goto L142;
        if (r82 < (-62)) goto L140;
        int r06 = r22 + 1;
        if (r25[r22] > (-65)) goto L140;
        r22 = r06;
    L140:
        return -1;
    L142:
        if (r82 >= (-16)) goto L159;
        byte r07 = (byte) (~(r24 >> 8));
        if (r07 != 0) goto L148;
        int r08 = r22 + 1;
        byte r213 = r25[r22];
        if (r08 >= r27) goto L294;
    L149:
        if (r213 > (-65)) goto L140;
        if (r82 != (-32)) goto L154;
        if (r213 < (-96)) goto L140;
    L154:
        if (r82 != (-19)) goto L156;
        if (r213 >= (-96)) goto L140;
    L156:
        r22 = r08 + 1;
        if (r25[r08] <= (-65)) goto L178;
    L294:
        return O0.d(r82, r213);
    L148:
        r213 = r07;
        r08 = r22;
        goto L149
    L159:
        byte r94 = (byte) (~(r24 >> 8));
        if (r94 != 0) goto L165;
        int r09 = r22 + 1;
        r94 = r25[r22];
        if (r09 >= r27) goto L295;
        byte r214 = 0;
    L166:
        if (r214 != 0) goto L171;
        int r215 = r09 + 1;
        byte r010 = r25[r09];
        if (r215 >= r27) goto L296;
        r214 = r010;
        r09 = r215;
        goto L171
    L296:
        return O0.e(r82, r94, r010);
    L171:
        if (r94 > (-65)) goto L140;
        if ((((r94 + 112) + (r82 << 28)) >> 30) != 0) goto L140;
        if (r214 > (-65)) goto L140;
        r22 = r09 + 1;
        if (r25[r09] <= (-65)) goto L178;
    L295:
        return O0.d(r82, r94);
    L165:
        r214 = (byte) (r24 >> 16);
        r09 = r22;
        goto L166
    L297:
        return r24;
    L178:
        if (r22 >= r27) goto L182;
        if (r25[r22] < 0) goto L182;
        r22 = r22 + 1;
    L182:
        if (r22 < r27) goto L184;
    L183:
        int r18 = 0;
    L230:
        return r18;
    L184:
        if (r22 >= r27) goto L183;
        int r011 = r22 + 1;
        int r83 = r25[r22];
        if (r83 < 0) goto L188;
        r22 = r011;
        goto L184
    L188:
        if (r83 < (-32)) goto L189;
        if (r83 < (-16)) goto L202;
        if (r011 >= (r27 - 2)) goto L219;
        int r14 = r22 + 2;
        int r012 = r25[r011];
        if (r012 > (-65)) goto L198;
        if ((((r012 + 112) + (r83 << 28)) >> 30) != 0) goto L198;
        int r013 = r22 + 3;
        if (r25[r14] > (-65)) goto L198;
        r22 = r22 + 4;
        if (r25[r013] <= (-65)) goto L184;
    L198:
        r18 = -1;
        goto L230
    L219:
        int r014 = O0.a(r25, r011, r27);
    L204:
        r18 = r014;
        goto L230
    L202:
        if (r011 >= (r27 - 1)) goto L203;
        int r142 = r22 + 2;
        byte r015 = r25[r011];
        if (r015 > (-65)) goto L198;
        if (r83 != (-32)) goto L211;
        if (r015 < (-96)) goto L198;
    L211:
        if (r83 != (-19)) goto L213;
        if (r015 >= (-96)) goto L198;
    L213:
        r22 = r22 + 3;
        if (r25[r142] <= (-65)) goto L184;
    L203:
        r014 = O0.a(r25, r011, r27);
        goto L204
    L189:
        if (r011 >= r27) goto L190;
        if (r83 < (-62)) goto L198;
        r22 = r22 + 2;
        if (r25[r011] <= (-65)) goto L184;
    L190:
        r18 = r83;
        goto L230
    }
}
