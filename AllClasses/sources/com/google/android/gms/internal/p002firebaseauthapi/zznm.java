package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zznm {
    private static final int[] zza = null;
    private static final int[] zzb = null;
    private static final int[] zzc = null;
    private static final int[] zzd = null;

    static {
        zza = new int[]{0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
        zzb = new int[]{0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
        zzc = new int[]{67108863, 33554431};
        zzd = new int[]{26, 25};
    }

    public static void zza(long[] r11, long[] r12) {
        long[] r13 = new long[10];
        long[] r22 = new long[10];
        long[] r32 = new long[10];
        long[] r42 = new long[10];
        long[] r52 = new long[10];
        long[] r6 = new long[10];
        long[] r7 = new long[10];
        long[] r8 = new long[10];
        long[] r9 = new long[10];
        long[] r10 = new long[10];
        zzb(r13, r12);
        zzb(r10, r13);
        zzb(r9, r10);
        zza(r22, r9, r12);
        zza(r32, r22, r13);
        zzb(r9, r32);
        zza(r42, r9, r22);
        zzb(r9, r42);
        zzb(r10, r9);
        zzb(r9, r10);
        zzb(r10, r9);
        zzb(r9, r10);
        zza(r52, r9, r42);
        zzb(r9, r52);
        zzb(r10, r9);
        int r122 = 2;
        int r14 = 2;
    L3:
        if (r14 >= 10) goto L5;
        zzb(r9, r10);
        zzb(r10, r9);
        r14 = r14 + 2;
        goto L3
    L5:
        zza(r6, r10, r52);
        zzb(r9, r6);
        zzb(r10, r9);
        int r15 = 2;
    L7:
        if (r15 >= 20) goto L9;
        zzb(r9, r10);
        zzb(r10, r9);
        r15 = r15 + 2;
        goto L7
    L9:
        zza(r9, r10, r6);
        zzb(r10, r9);
        zzb(r9, r10);
        int r16 = 2;
    L10:
        if (r16 >= 10) goto L12;
        zzb(r10, r9);
        zzb(r9, r10);
        r16 = r16 + 2;
        goto L10
    L12:
        zza(r7, r9, r52);
        zzb(r9, r7);
        zzb(r10, r9);
        int r02 = 2;
    L14:
        if (r02 >= 50) goto L16;
        zzb(r9, r10);
        zzb(r10, r9);
        r02 = r02 + 2;
        goto L14
    L16:
        zza(r8, r10, r7);
        zzb(r10, r8);
        zzb(r9, r10);
        int r03 = 2;
    L18:
        if (r03 >= 100) goto L20;
        zzb(r10, r9);
        zzb(r9, r10);
        r03 = r03 + 2;
        goto L18
    L20:
        zza(r10, r9, r8);
        zzb(r9, r10);
        zzb(r10, r9);
    L21:
        if (r122 >= 50) goto L23;
        zzb(r9, r10);
        zzb(r10, r9);
        r122 = r122 + 2;
        goto L21
    L23:
        zza(r9, r10, r7);
        zzb(r10, r9);
        zzb(r9, r10);
        zzb(r10, r9);
        zzb(r9, r10);
        zzb(r10, r9);
        zza(r11, r10, r32);
    }

    public static void zzb(long[] r44, long[] r45, long[] r46) {
        r44[0] = r45[0] * r46[0];
        long r12 = r45[0];
        long r42 = r46[1] * r12;
        long r6 = r45[1];
        long r8 = r46[0];
        r44[1] = (r6 * r8) + r42;
        long r43 = r45[1];
        long r122 = r46[1];
        long r14 = r46[2] * r12;
        long r142 = r14 + ((r43 * 2) * r122);
        r44[2] = (r45[2] * r8) + r142;
        long r10 = r46[2];
        long r16 = r45[2];
        long r18 = r16 * r122;
        long r182 = r18 + (r43 * r10);
        long r143 = (r46[3] * r12) + r182;
        r44[3] = (r45[3] * r8) + r143;
        long r183 = r46[3];
        long r22 = r45[3];
        long r24 = r22 * r122;
        long r242 = (r24 + (r43 * r183)) * 2;
        long r243 = r242 + (r16 * r10);
        long r144 = (r46[4] * r12) + r243;
        r44[4] = (r45[4] * r8) + r144;
        long r20 = r22 * r10;
        long r202 = r20 + (r16 * r183);
        long r145 = r46[4];
        long r244 = (r43 * r145) + r202;
        long r203 = r45[4];
        long r26 = (r203 * r122) + r244;
        long r245 = (r46[5] * r12) + r26;
        r44[5] = (r45[5] * r8) + r245;
        long r262 = r46[5];
        long r28 = r43 * r262;
        long r282 = r28 + (r22 * r183);
        long r246 = r45[5];
        long r30 = ((r246 * r122) + r282) * 2;
        long r283 = (r16 * r145) + r30;
        long r302 = (r203 * r10) + r283;
        long r284 = (r46[6] * r12) + r302;
        r44[6] = (r45[6] * r8) + r284;
        long r303 = r203 * r183;
        long r304 = r303 + (r22 * r145);
        long r285 = (r16 * r262) + r304;
        long r305 = (r246 * r10) + r285;
        long r286 = r46[6];
        long r32 = (r43 * r286) + r305;
        long r306 = r45[6];
        long r34 = (r306 * r122) + r32;
        long r322 = (r46[7] * r12) + r34;
        r44[7] = (r45[7] * r8) + r322;
        long r36 = r246 * r183;
        long r362 = r36 + (r22 * r262);
        long r342 = r46[7];
        long r38 = (r43 * r342) + r362;
        long r363 = r45[7];
        long r40 = ((r363 * r122) + r38) * 2;
        long r402 = r40 + (r203 * r145);
        long r382 = r306 * r10;
        long r383 = r382 + ((r16 * r286) + r402);
        long r323 = (r46[8] * r12) + r383;
        r44[8] = (r45[8] * r8) + r323;
        long r384 = r246 * r145;
        long r385 = r384 + (r203 * r262);
        long r324 = (r22 * r286) + r385;
        long r386 = (r306 * r183) + r324;
        long r325 = (r16 * r342) + r386;
        long r387 = (r363 * r10) + r325;
        long r326 = r46[8];
        long r403 = (r43 * r326) + r387;
        long r388 = r45[8];
        long r422 = (r388 * r122) + r403;
        long r13 = (r12 * r46[9]) + r422;
        r44[9] = (r45[9] * r8) + r13;
        long r82 = r22 * r342;
        long r83 = r82 + (r246 * r262);
        long r15 = (r363 * r183) + r83;
        long r84 = r46[9];
        long r02 = r45[9];
        long r123 = r122 * r02;
        long r23 = r203 * r286;
        long r25 = r23 + ((r123 + ((r43 * r84) + r15)) * 2);
        long r47 = (r306 * r145) + r25;
        long r27 = (r16 * r326) + r47;
        r44[10] = (r388 * r10) + r27;
        long r48 = r306 * r262;
        long r49 = r48 + (r246 * r286);
        long r29 = (r203 * r342) + r49;
        long r410 = (r363 * r145) + r29;
        long r210 = (r22 * r326) + r410;
        long r162 = r16 * r84;
        long r102 = r10 * r02;
        r44[11] = r102 + (r162 + ((r388 * r183) + r210));
        long r103 = r363 * r262;
        long r222 = r22 * r84;
        long r184 = r183 * r02;
        long r185 = (r184 + (r222 + (r103 + (r246 * r342)))) * 2;
        long r186 = r185 + (r306 * r286);
        long r411 = r388 * r145;
        r44[12] = r411 + ((r203 * r326) + r186);
        long r412 = r363 * r286;
        long r413 = r412 + (r306 * r342);
        long r211 = (r246 * r326) + r413;
        long r204 = r203 * r84;
        long r146 = r145 * r02;
        r44[13] = r146 + (r204 + ((r388 * r262) + r211));
        long r247 = r246 * r84;
        long r263 = r262 * r02;
        long r264 = (r263 + (r247 + (r363 * r342))) * 2;
        long r414 = r388 * r286;
        r44[14] = r414 + ((r306 * r326) + r264);
        long r415 = r388 * r342;
        long r307 = r306 * r84;
        long r287 = r286 * r02;
        r44[15] = r287 + (r307 + (r415 + (r363 * r326)));
        long r343 = r342 * r02;
        long r344 = (r343 + (r363 * r84)) * 2;
        r44[16] = r344 + (r388 * r326);
        long r327 = r326 * r02;
        r44[17] = r327 + (r388 * r84);
        r44[18] = (r02 * 2) * r84;
    }

    public static void zzc(long[] r02, long[] r12) {
        zzc(r02, r12, r02);
    }

    public static void zzd(long[] r02, long[] r12) {
        zzd(r02, r02, r12);
    }

    private static void zze(long[] r32, long[] r42) {
        if (r32.length == 19) goto L6;
        long[] r02 = new long[19];
        System.arraycopy(r32, 0, r02, 0, r32.length);
        r32 = r02;
    L6:
        zzb(r32);
        zza(r32);
        System.arraycopy(r32, 0, r42, 0, 10);
    }

    public static void zzc(long[] r52, long[] r6, long[] r7) {
        int r02 = 0;
    L4:
        if (r02 >= 10) goto L6;
        r52[r02] = r6[r02] - r7[r02];
        r02 = r02 + 1;
        goto L4
    }

    public static void zzd(long[] r52, long[] r6, long[] r7) {
        int r02 = 0;
    L4:
        if (r02 >= 10) goto L6;
        r52[r02] = r6[r02] + r7[r02];
        r02 = r02 + 1;
        goto L4
    }

    public static byte[] zzc(long[] r16) {
        long[] r12 = Arrays.copyOf(r16, 10);
        int r22 = 0;
        int r32 = 0;
    L3:
        int r9 = 2;
        if (r32 >= 2) goto L9;
        int r92 = 0;
    L6:
        if (r92 >= 9) goto L8;
        long r10 = r12[r92];
        int r122 = -((int) (((r10 >> 31) & r10) >> zzd[r92 & 1]));
        r12[r92] = r10 + (r122 << r14);
        r92 = r92 + 1;
        r12[r92] = r12[r92] - r122;
        goto L6
    L8:
        long r93 = r12[9];
        r12[9] = r93 + (r6 << 25);
        r12[0] = r12[0] - ((-((int) (((r93 >> 31) & r93) >> 25))) * 19);
        r32 = r32 + 1;
        goto L3
    L9:
        long r102 = r12[0];
        r12[0] = r102 + (r3 << 26);
        r12[1] = r12[1] - (-((int) (((r102 >> 31) & r102) >> 26)));
        int r33 = 0;
    L10:
        if (r33 >= r9) goto L15;
        int r11 = 0;
    L12:
        if (r11 >= 9) goto L14;
        long r123 = r12[r11];
        int r94 = (int) (r123 >> zzd[r11 & 1]);
        r12[r11] = r123 & zzc[r15];
        r11 = r11 + 1;
        r12[r11] = r12[r11] + r94;
        goto L12
    L14:
        r33 = r33 + 1;
        r9 = 2;
        goto L10
    L15:
        long r95 = r12[9];
        r12[9] = r95 & 33554431;
        long r103 = (((int) (r95 >> 25)) * 19) + r12[0];
        r12[0] = r103;
        int r34 = ~((((int) r103) - 67108845) >> 31);
        int r52 = 1;
    L16:
        if (r52 >= 10) goto L18;
        int r6 = ~(((int) r12[r52]) ^ zzc[r52 & 1]);
        int r62 = r6 & (r6 << 16);
        int r63 = r62 & (r62 << 8);
        int r64 = r63 & (r63 << 4);
        int r65 = r64 & (r64 << 2);
        r34 = r34 & ((r65 & (r65 << 1)) >> 31);
        r52 = r52 + 1;
        goto L16
    L18:
        r12[0] = r12[0] - (67108845 & r34);
        long r7 = 33554431 & r34;
        r12[1] = r12[1] - r7;
        int r96 = 2;
    L19:
        if (r96 >= 10) goto L21;
        r12[r96] = r12[r96] - (67108863 & r34);
        int r42 = r96 + 1;
        r12[r42] = r12[r42] - r7;
        r96 = r96 + 2;
        goto L19
    L21:
        int r35 = 0;
    L22:
        if (r35 >= 10) goto L24;
        r12[r35] = r12[r35] << zzb[r35];
        r35 = r35 + 1;
        goto L22
    L24:
        byte[] r36 = new byte[32];
    L25:
        if (r22 >= 10) goto L27;
        int r43 = zza[r22];
        long r53 = r36[r43];
        long r72 = r12[r22];
        r36[r43] = (byte) (r53 | (r72 & 255));
        r36[r43 + 1] = (byte) (r36[r5] | ((r72 >> 8) & 255));
        r36[r43 + 2] = (byte) (r36[r5] | ((r72 >> 16) & 255));
        r36[r43 + 3] = (byte) (r36[r4] | ((r72 >> 24) & 255));
        r22 = r22 + 1;
        goto L25
    L27:
        return r36;
    }

    public static void zzb(long[] r9) {
        long r12 = r9[8];
        long r32 = r9[18];
        long r13 = r12 + (r32 << 4);
        r9[8] = r13;
        long r14 = r13 + (r32 << 1);
        r9[8] = r14;
        r9[8] = r14 + r32;
        long r15 = r9[7];
        long r33 = r9[17];
        long r16 = r15 + (r33 << 4);
        r9[7] = r16;
        long r17 = r16 + (r33 << 1);
        r9[7] = r17;
        r9[7] = r17 + r33;
        long r18 = r9[6];
        long r34 = r9[16];
        long r19 = r18 + (r34 << 4);
        r9[6] = r19;
        long r110 = r19 + (r34 << 1);
        r9[6] = r110;
        r9[6] = r110 + r34;
        long r111 = r9[5];
        long r35 = r9[15];
        long r112 = r111 + (r35 << 4);
        r9[5] = r112;
        long r113 = r112 + (r35 << 1);
        r9[5] = r113;
        r9[5] = r113 + r35;
        long r02 = r9[4];
        long r22 = r9[14];
        long r03 = r02 + (r22 << 4);
        r9[4] = r03;
        long r04 = r03 + (r22 << 1);
        r9[4] = r04;
        r9[4] = r04 + r22;
        long r114 = r9[3];
        long r36 = r9[13];
        long r115 = r114 + (r36 << 4);
        r9[3] = r115;
        long r116 = r115 + (r36 << 1);
        r9[3] = r116;
        r9[3] = r116 + r36;
        long r117 = r9[2];
        long r37 = r9[12];
        long r118 = r117 + (r37 << 4);
        r9[2] = r118;
        long r119 = r118 + (r37 << 1);
        r9[2] = r119;
        r9[2] = r119 + r37;
        long r05 = r9[1];
        long r23 = r9[11];
        long r06 = r05 + (r23 << 4);
        r9[1] = r06;
        long r07 = r06 + (r23 << 1);
        r9[1] = r07;
        r9[1] = r07 + r23;
        long r120 = r9[0];
        long r38 = r9[10];
        long r121 = r120 + (r38 << 4);
        r9[0] = r121;
        long r122 = r121 + (r38 << 1);
        r9[0] = r122;
        r9[0] = r122 + r38;
    }

    public static void zzb(long[] r59, long[] r60) {
        long r12 = r60[0];
        long r32 = r12 * r12;
        long r10 = r60[1];
        long r7 = (r12 * 2) * r10;
        long r15 = r60[2];
        long r17 = ((r12 * r15) + (r10 * r10)) * 2;
        long r20 = r60[3];
        long r22 = ((r12 * r20) + (r10 * r15)) * 2;
        long r29 = r60[4];
        long r122 = ((r12 * 2) * r29) + (((r10 * 4) * r20) + (r15 * r15));
        long r33 = r60[5];
        long r35 = r12 * r33;
        long r352 = (r35 + ((r10 * r29) + (r15 * r20))) * 2;
        long r31 = r60[6];
        long r37 = (((r10 * 2) * r33) + ((r12 * r31) + ((r15 * r29) + (r20 * r20)))) * 2;
        long r42 = r60[7];
        long r44 = r12 * r42;
        long r442 = (r44 + ((r10 * r31) + ((r15 * r33) + (r20 * r29)))) * 2;
        long r49 = r60[8];
        long r53 = (((((r20 * r33) + (r10 * r42)) * 2) + ((r12 * r49) + (r15 * r31))) * 2) + (r29 * r29);
        long r51 = r60[9];
        long r13 = r12 * r51;
        long r14 = (r13 + ((r10 * r49) + ((r15 * r42) + ((r20 * r31) + (r29 * r33))))) * 2;
        long r102 = ((((r10 * r51) + (r20 * r42)) * 2) + ((r15 * r49) + ((r29 * r31) + (r33 * r33)))) * 2;
        long r152 = r15 * r51;
        long r153 = (r152 + ((r20 * r49) + ((r29 * r42) + (r33 * r31)))) * 2;
        long r202 = (((((r20 * r51) + (r33 * r42)) * 2) + (r29 * r49)) * 2) + (r31 * r31);
        long r292 = r29 * r51;
        long r293 = (r292 + ((r33 * r49) + (r31 * r42))) * 2;
        long r332 = (r33 * 2) * r51;
        zze(new long[]{r32, r7, r17, r22, r122, r352, r37, r442, r53, r14, r102, r153, r202, r293, (r332 + ((r31 * r49) + (r42 * r42))) * 2, ((r31 * r51) + (r42 * r49)) * 2, ((r42 * 4) * r51) + (r49 * r49), (r49 * 2) * r51, (2 * r51) * r51}, r59);
    }

    public static void zza(long[] r12, long[] r22, long[] r32) {
        long[] r02 = new long[19];
        zzb(r02, r22, r32);
        zze(r02, r12);
    }

    public static void zza(long[] r14) {
        r14[10] = 0;
        int r42 = 0;
    L4:
        if (r42 >= 10) goto L6;
        long r8 = r14[r42];
        long r6 = r8 / 67108864;
        r14[r42] = r8 - (r6 << 26);
        int r52 = r42 + 1;
        long r82 = r14[r52] + r6;
        r14[r52] = r82;
        long r62 = r82 / 33554432;
        r14[r52] = r82 - (r62 << 25);
        r42 = r42 + 2;
        r14[r42] = r14[r42] + r62;
        goto L4
    L6:
        long r83 = r14[0];
        long r10 = r14[10];
        long r84 = r83 + (r10 << 4);
        r14[0] = r84;
        long r85 = r84 + (r10 << 1);
        r14[0] = r85;
        long r86 = r85 + r10;
        r14[0] = r86;
        r14[10] = 0;
        long r02 = r86 / 67108864;
        r14[0] = r86 - (r02 << 26);
        r14[1] = r14[1] + r02;
    }

    public static void zza(long[] r32, long[] r42, long r52) {
        int r02 = 0;
    L4:
        if (r02 >= 10) goto L6;
        r32[r02] = r42[r02] * r52;
        r02 = r02 + 1;
        goto L4
    }

    public static long[] zza(byte[] r9) {
        long[] r12 = new long[10];
        int r22 = 0;
    L3:
        if (r22 >= 10) goto L5;
        int r32 = zza[r22];
        r12[r22] = (((((r9[r32] & 255) | ((r9[r32 + 1] & 255) << 8)) | ((r9[r32 + 2] & 255) << 16)) | ((r9[r32 + 3] & 255) << 24)) >> zzb[r22]) & zzc[r22 & 1];
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }
}
