package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzpv {
    static {
        if (zzps.zzx() == true) goto L5;
        return;
    L5:
        if (zzps.zzy() == false) goto L9;
        int r02 = zzks.zza;
        return;
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] r52, int r6, int r7) {
        int r72 = r7 - r6;
        byte r02 = r52[r6 - 1];
        if (r72 != 0) goto L5;
        if (r02 > (-12)) goto L29;
        return r02;
    L29:
        return -1;
    L5:
        if (r72 != 1) goto L7;
        byte r53 = r52[r6];
        if (r02 > (-12)) goto L28;
        if (r53 <= (-65)) goto L22;
        return -1;
    L22:
        return (r53 << 8) ^ r02;
    L28:
        return -1;
    L7:
        if (r72 != 2) goto L16;
        byte r73 = r52[r6];
        byte r54 = r52[r6 + 1];
        if (r02 > (-12)) goto L25;
        if (r73 > (-65)) goto L27;
        if (r54 <= (-65)) goto L14;
        return -1;
    L14:
        return (r54 << 16) ^ ((r73 << 8) ^ r02);
    L27:
        return -1;
    L25:
        return -1;
    L16:
        throw new AssertionError();
    }

    public static int zzb(String r8, byte[] r9, int r10, int r11) {
        int r02 = r8.length();
        int r12 = 0;
    L3:
        int r22 = r10 + r11;
        if (r12 >= r02) goto L10;
        int r42 = r12 + r10;
        if (r42 >= r22) goto L10;
        char r52 = r8.charAt(r12);
        if (r52 >= 128) goto L10;
        r9[r42] = (byte) r52;
        r12 = r12 + 1;
    L10:
        if (r12 == r02) goto L50;
        int r102 = r10 + r12;
    L13:
        if (r12 >= r02) goto L62;
        char r112 = r8.charAt(r12);
        if (r112 >= 128) goto L19;
        if (r102 >= r22) goto L19;
        r9[r102] = (byte) r112;
        r102 = r102 + 1;
    L36:
        r12 = r12 + 1;
    L19:
        if (r112 >= 2048) goto L24;
        if (r102 > (r22 - 2)) goto L24;
        r9[r102] = (byte) ((r112 >>> 6) | 960);
        r9[r102 + 1] = (byte) ((r112 & '?') | 128);
        r102 = r102 + 2;
    L24:
        if (r112 < 55296) goto L27;
        if (r112 > 57343) goto L27;
    L30:
        if (r102 > (r22 - 4)) goto L40;
        int r43 = r12 + 1;
        if (r43 == r8.length()) goto L39;
        char r13 = r8.charAt(r43);
        if (Character.isSurrogatePair(r112, r13) == false) goto L37;
        int r7 = r102 + 3;
        int r113 = Character.toCodePoint(r112, r13);
        r9[r102] = (byte) ((r113 >>> 18) | 240);
        r9[r102 + 1] = (byte) (((r113 >>> 12) & 63) | 128);
        r9[r102 + 2] = (byte) (((r113 >>> 6) & 63) | 128);
        r102 = r102 + 4;
        r9[r7] = (byte) ((r113 & 63) | 128);
        r12 = r43;
        goto L36
    L37:
        r12 = r43;
    L39:
        throw new zzpu(r12 - 1, r02);
    L40:
        if (r112 < 55296) goto L49;
        if (r112 > 57343) goto L49;
        int r92 = r12 + 1;
        if (r92 == r8.length()) goto L47;
        if (Character.isSurrogatePair(r112, r8.charAt(r92)) == true) goto L49;
    L47:
        throw new zzpu(r12, r02);
    L49:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r112 + " at index " + r102);
    L27:
        if (r102 > (r22 - 3)) goto L30;
        r9[r102] = (byte) ((r112 >>> '\f') | 480);
        r9[r102 + 1] = (byte) (((r112 >>> 6) & 63) | 128);
        r9[r102 + 2] = (byte) ((r112 & '?') | 128);
        r102 = r102 + 3;
        goto L36
    L62:
        return r102;
    L50:
        return r10 + r02;
    }

    public static int zzc(String r8) {
        int r02 = r8.length();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L7;
        if (r8.charAt(r22) >= 128) goto L7;
        r22 = r22 + 1;
    L7:
        int r32 = r02;
    L8:
        if (r22 >= r02) goto L28;
        char r42 = r8.charAt(r22);
        if (r42 >= 2048) goto L12;
        r32 = r32 + ((127 - r42) >>> 31);
        r22 = r22 + 1;
        goto L8
    L12:
        int r43 = r8.length();
    L13:
        if (r22 >= r43) goto L27;
        char r6 = r8.charAt(r22);
        if (r6 >= 2048) goto L17;
        r12 = r12 + ((127 - r6) >>> 31);
    L26:
        r22 = r22 + 1;
        goto L13
    L17:
        r12 = r12 + 2;
        if (r6 < 55296) goto L26;
        if (r6 > 57343) goto L26;
        if (Character.codePointAt(r8, r22) < 65536) goto L25;
        r22 = r22 + 1;
        goto L26
    L25:
        throw new zzpu(r22, r43);
    L27:
        r32 = r32 + r12;
    L28:
        if (r32 < r02) goto L31;
        return r32;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (r32 + 4294967296L));
    }

    public static String zzd(byte[] r12, int r13, int r14) {
        int r42 = r12.length;
        if ((((r42 - r13) - r14) | (r13 | r14)) < 0) goto L40;
        int r43 = r13 + r14;
        char[] r142 = new char[r14];
        int r52 = 0;
    L5:
        if (r13 >= r43) goto L9;
        byte r6 = r12[r13];
        if (zzpt.zzd(r6) == false) goto L9;
        r13 = r13 + 1;
        r142[r52] = (char) r6;
        r52 = r52 + 1;
    L9:
        int r11 = r52;
    L10:
        if (r13 >= r43) goto L38;
        int r53 = r13 + 1;
        byte r62 = r12[r13];
        if (zzpt.zzd(r62) == true) goto L13;
        if (r62 < (-32)) goto L20;
        if (r62 < (-16)) goto L28;
        if (r53 >= (r43 - 2)) goto L36;
        byte r8 = r12[r53];
        int r54 = r13 + 3;
        byte r7 = r12[r13 + 2];
        r13 = r13 + 4;
        zzpt.zza(r62, r8, r7, r12[r54], r142, r11);
        r11 = r11 + 2;
        goto L10
    L36:
        throw new zznn("Protocol message had invalid UTF-8.");
    L28:
        if (r53 >= (r43 - 1)) goto L31;
        int r72 = r11 + 1;
        int r82 = r13 + 2;
        r13 = r13 + 3;
        zzpt.zzb(r62, r12[r53], r12[r82], r142, r11);
    L22:
        r11 = r72;
        goto L10
    L31:
        throw new zznn("Protocol message had invalid UTF-8.");
    L20:
        if (r53 >= r43) goto L24;
        r72 = r11 + 1;
        r13 = r13 + 2;
        zzpt.zzc(r62, r12[r53], r142, r11);
        goto L22
    L24:
        throw new zznn("Protocol message had invalid UTF-8.");
    L13:
        r142[r11] = (char) r62;
        r11 = r11 + 1;
        r13 = r53;
    L14:
        if (r13 >= r43) goto L10;
        byte r55 = r12[r13];
        if (zzpt.zzd(r55) == false) goto L10;
        r13 = r13 + 1;
        r142[r11] = (char) r55;
        r11 = r11 + 1;
        goto L14
    L38:
        return new String(r142, 0, r11);
    L40:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r42), Integer.valueOf(r13), Integer.valueOf(r14)}));
    }

    public static boolean zze(byte[] r6, int r7, int r8) {
    L2:
        if (r7 >= r8) goto L6;
        if (r6[r7] < 0) goto L6;
        r7 = r7 + 1;
    L6:
        if (r7 >= r8) goto L92;
    L8:
        if (r7 >= r8) goto L93;
        int r02 = r7 + 1;
        int r12 = r6[r7];
        if (r12 < 0) goto L12;
        r7 = r02;
        goto L8
    L12:
        if (r12 < (-32)) goto L13;
        if (r12 < (-16)) goto L23;
        if (r02 >= (r8 - 2)) goto L38;
        int r22 = r7 + 2;
        int r03 = r6[r02];
        if (r03 > (-65)) goto L88;
        if ((((r03 + 112) + (r12 << 28)) >> 30) != 0) goto L89;
        int r04 = r7 + 3;
        if (r6[r22] > 65471) goto L90;
        r7 = r7 + 4;
        if (r6[r04] <= 65471) goto L8;
        return false;
    L90:
        return false;
    L89:
        return false;
    L88:
        return false;
    L38:
        r12 = zza(r6, r02, r8);
    L39:
        if (r12 != 0) goto L50;
        return true;
    L50:
        return false;
    L23:
        if (r02 >= (r8 - 1)) goto L24;
        int r42 = r7 + 2;
        char r05 = r6[r02];
        if (r05 > 65471) goto L86;
        if (r12 != (-32)) goto L31;
        if (r05 >= 65440) goto L31;
        return false;
    L31:
        if (r12 != (-19)) goto L33;
        if (r05 < 65440) goto L33;
        return false;
    L33:
        r7 = r7 + 3;
        if (r6[r42] <= 65471) goto L8;
        return false;
    L86:
        return false;
    L24:
        r12 = zza(r6, r02, r8);
        goto L39
    L13:
        if (r02 >= r8) goto L39;
        if (r12 < (-62)) goto L82;
        r7 = r7 + 2;
        if (r6[r02] <= 65471) goto L8;
        return false;
    L82:
        return false;
    L93:
        return true;
    L92:
        return true;
    }
}
