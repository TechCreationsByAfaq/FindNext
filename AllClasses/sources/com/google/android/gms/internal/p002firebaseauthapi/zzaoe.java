package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzaoe extends zzaob {
    public zzaoe() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaob
    public final int zza(String r8, byte[] r9, int r10, int r11) {
        int r02 = r8.length();
        int r112 = r11 + r10;
        int r12 = 0;
    L4:
        if (r12 >= r02) goto L10;
        int r32 = r12 + r10;
        if (r32 >= r112) goto L10;
        char r42 = r8.charAt(r12);
        if (r42 >= 128) goto L10;
        r9[r32] = (byte) r42;
        r12 = r12 + 1;
    L10:
        if (r12 == r02) goto L12;
        int r102 = r10 + r12;
    L14:
        if (r12 >= r02) goto L51;
        char r33 = r8.charAt(r12);
        if (r33 >= 128) goto L20;
        if (r102 >= r112) goto L20;
        r9[r102] = (byte) r33;
        r102 = r102 + 1;
    L37:
        r12 = r12 + 1;
    L20:
        if (r33 >= 2048) goto L25;
        if (r102 > (r112 - 2)) goto L25;
        int r43 = r102 + 1;
        r9[r102] = (byte) ((r33 >>> 6) | 960);
        r102 = r102 + 2;
        r9[r43] = (byte) ((r33 & '?') | 128);
    L25:
        if (r33 < 55296) goto L28;
        if (57343 < r33) goto L28;
    L31:
        if (r102 > (r112 - 4)) goto L41;
        int r44 = r12 + 1;
        if (r44 == r8.length()) goto L40;
        char r13 = r8.charAt(r44);
        if (Character.isSurrogatePair(r33, r13) == false) goto L38;
        int r14 = Character.toCodePoint(r33, r13);
        r9[r102] = (byte) ((r14 >>> 18) | 240);
        r9[r102 + 1] = (byte) (((r14 >>> 12) & 63) | 128);
        int r34 = r102 + 3;
        r9[r102 + 2] = (byte) (((r14 >>> 6) & 63) | 128);
        r102 = r102 + 4;
        r9[r34] = (byte) ((r14 & 63) | 128);
        r12 = r44;
        goto L37
    L38:
        r12 = r44;
    L40:
        throw new zzaod(r12 - 1, r02);
    L41:
        if (55296 > r33) goto L50;
        if (r33 > 57343) goto L50;
        int r92 = r12 + 1;
        if (r92 == r8.length()) goto L48;
        if (Character.isSurrogatePair(r33, r8.charAt(r92)) == true) goto L50;
    L48:
        throw new zzaod(r12, r02);
    L50:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r33 + " at index " + r102);
    L28:
        if (r102 > (r112 - 3)) goto L31;
        r9[r102] = (byte) ((r33 >>> '\f') | 480);
        int r52 = r102 + 2;
        r9[r102 + 1] = (byte) (((r33 >>> 6) & 63) | 128);
        r102 = r102 + 3;
        r9[r52] = (byte) ((r33 & '?') | 128);
        goto L37
    L51:
        return r102;
    L12:
        return r10 + r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaob
    public final int zza(int r8, byte[] r9, int r10, int r11) {
    L2:
        if (r10 >= r11) goto L7;
        if (r9[r10] < 0) goto L7;
        r10 = r10 + 1;
    L7:
        if (r10 < r11) goto L9;
        return 0;
    L9:
        if (r10 >= r11) goto L10;
        int r02 = r10 + 1;
        byte r12 = r9[r10];
        if (r12 < 0) goto L14;
        r10 = r02;
        goto L9
    L14:
        if (r12 < (-32)) goto L15;
        if (r12 < (-16)) goto L25;
        if (r02 >= (r11 - 2)) goto L42;
        int r22 = r10 + 2;
        byte r03 = r9[r02];
        if (r03 > (-65)) goto L51;
        if ((((r03 + 112) + (r12 << 28)) >> 30) != 0) goto L51;
        int r04 = r10 + 3;
        if (r9[r22] > (-65)) goto L51;
        r10 = r10 + 4;
        if (r9[r04] <= (-65)) goto L9;
    L51:
        return -1;
    L42:
        return zzaoa.zza(r9, r02, r11);
    L25:
        if (r02 >= (r11 - 1)) goto L27;
        int r52 = r10 + 2;
        byte r05 = r9[r02];
        if (r05 > (-65)) goto L38;
        if (r12 != (-32)) goto L34;
        if (r05 < (-96)) goto L38;
    L34:
        if (r12 != (-19)) goto L36;
        if (r05 >= (-96)) goto L38;
    L36:
        r10 = r10 + 3;
        if (r9[r52] <= (-65)) goto L9;
    L38:
        return -1;
    L27:
        return zzaoa.zza(r9, r02, r11);
    L15:
        if (r02 >= r11) goto L16;
        if (r12 < (-62)) goto L21;
        r10 = r10 + 2;
        if (r9[r02] <= (-65)) goto L9;
    L21:
        return -1;
    L16:
        return r12;
    L10:
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaob
    public final String zza(byte[] r13, int r14, int r15) {
        if (((r14 | r15) | ((r13.length - r14) - r15)) < 0) goto L40;
        int r42 = r14 + r15;
        char[] r152 = new char[r15];
        int r52 = 0;
    L5:
        if (r14 >= r42) goto L9;
        byte r6 = r13[r14];
        if (r6 < 0) goto L9;
        r14 = r14 + 1;
        zzaoc.zza(r6, r152, r52);
        r52 = r52 + 1;
    L9:
        int r11 = r52;
    L10:
        if (r14 >= r42) goto L38;
        int r53 = r14 + 1;
        byte r62 = r13[r14];
        if (r62 >= 0) goto L13;
        if (r62 < (-32)) goto L21;
        if (r62 < (-16)) goto L28;
        if (r53 >= (r42 - 2)) goto L36;
        byte r8 = r13[r53];
        int r54 = r14 + 3;
        byte r7 = r13[r14 + 2];
        r14 = r14 + 4;
        zzaoc.zza(r62, r8, r7, r13[r54], r152, r11);
        r11 = r11 + 2;
        goto L10
    L36:
        throw zzall.zzd();
    L28:
        if (r53 >= (r42 - 1)) goto L31;
        int r72 = r14 + 2;
        r14 = r14 + 3;
        zzaoc.zza(r62, r13[r53], r13[r72], r152, r11);
        r11 = r11 + 1;
        goto L10
    L31:
        throw zzall.zzd();
    L21:
        if (r53 >= r42) goto L24;
        r14 = r14 + 2;
        zzaoc.zza(r62, r13[r53], r152, r11);
        r11 = r11 + 1;
        goto L10
    L24:
        throw zzall.zzd();
    L13:
        int r142 = r11 + 1;
        zzaoc.zza(r62, r152, r11);
    L14:
        if (r53 >= r42) goto L18;
        byte r63 = r13[r53];
        if (r63 < 0) goto L18;
        r53 = r53 + 1;
        zzaoc.zza(r63, r152, r142);
        r142 = r142 + 1;
    L18:
        r11 = r142;
        r14 = r53;
        goto L10
    L38:
        return new String(r152, 0, r11);
    L40:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r13.length), Integer.valueOf(r14), Integer.valueOf(r15)}));
    }
}
