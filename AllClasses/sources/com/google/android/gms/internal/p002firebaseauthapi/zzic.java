package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzic {
    private static long zza(byte[] r22, int r32, int r42) {
        return (zza(r22, r32) >> r42) & 67108863;
    }

    private static long zza(byte[] r22, int r32) {
        int r02 = ((r22[r32] & 255) | ((r22[r32 + 1] & 255) << 8)) | ((r22[r32 + 2] & 255) << 16);
        return (((r22[r32 + 3] & 255) << 24) | r02) & 4294967295L;
    }

    private static void zza(byte[] r42, long r52, int r7) {
        int r02 = 0;
    L4:
        if (r02 >= 4) goto L6;
        r42[r7 + r02] = (byte) (255 & r52);
        r02 = r02 + 1;
        r52 = r52 >> 8;
        goto L4
    }

    public static byte[] zza(byte[] r53, byte[] r54) {
        if (r53.length != 32) goto L14;
        long r42 = zza(r53, 0, 0) & 67108863;
        long r10 = zza(r53, 3, 2) & 67108611;
        long r14 = zza(r53, 6, 4) & 67092735;
        long r17 = zza(r53, 9, 6) & 66076671;
        long r21 = zza(r53, 12, 8) & 1048575;
        long r25 = r10 * 5;
        long r27 = r14 * 5;
        long r29 = r17 * 5;
        long r31 = r21 * 5;
        int r6 = 17;
        byte[] r7 = new byte[17];
        long r33 = 0;
        int r32 = 0;
        long r35 = 0;
        long r37 = 0;
        long r39 = 0;
        long r41 = 0;
    L6:
        if (r32 >= r54.length) goto L11;
        int r12 = Math.min(16, r54.length - r32);
        System.arraycopy(r54, r32, r7, 0, r12);
        r7[r12] = 1;
        if (r12 == 16) goto L10;
        Arrays.fill(r7, r12 + 1, r6, (byte) 0);
    L10:
        long r412 = r41 + zza(r7, 0, 0);
        long r332 = r33 + zza(r7, 3, 2);
        long r352 = r35 + zza(r7, 6, 4);
        long r372 = r37 + zza(r7, 9, 6);
        long r392 = r39 + (zza(r7, 12, 8) | (r7[16] << 24));
        long r122 = (r392 * r25) + ((r372 * r27) + ((r352 * r29) + ((r332 * r31) + (r412 * r42))));
        long r45 = (r392 * r27) + ((r372 * r29) + ((r352 * r31) + ((r332 * r42) + (r412 * r10))));
        long r47 = (r392 * r29) + ((r372 * r31) + ((r352 * r42) + ((r332 * r10) + (r412 * r14))));
        long r49 = (r392 * r31) + ((r372 * r42) + ((r352 * r10) + ((r332 * r14) + (r412 * r17))));
        long r353 = r352 * r14;
        long r373 = r372 * r10;
        long r393 = r392 * r42;
        long r394 = r393 + (r373 + (r353 + ((r332 * r17) + (r412 * r21))));
        long r452 = r45 + (r122 >> 26);
        long r472 = r47 + (r452 >> 26);
        long r492 = r49 + (r472 >> 26);
        long r395 = r394 + (r492 >> 26);
        long r333 = r395 >> 26;
        r39 = r395 & 67108863;
        long r334 = (r333 * 5) + (r122 & 67108863);
        r32 = r32 + 16;
        r35 = r472 & 67108863;
        r37 = r492 & 67108863;
        r6 = 17;
        r41 = r334 & 67108863;
        r33 = (r452 & 67108863) + (r334 >> 26);
        goto L6
    L11:
        long r354 = r35 + (r33 >> 26);
        long r72 = r354 & 67108863;
        long r374 = r37 + (r354 >> 26);
        long r9 = r374 & 67108863;
        long r396 = r39 + (r374 >> 26);
        long r11 = r396 & 67108863;
        long r34 = ((r396 >> 26) * 5) + r41;
        long r142 = r34 >> 26;
        long r36 = r34 & 67108863;
        long r52 = (r33 & 67108863) + r142;
        long r23 = r36 + 5;
        long r172 = r23 & 67108863;
        long r143 = (r23 >> 26) + r52;
        long r212 = r72 + (r143 >> 26);
        long r232 = r9 + (r212 >> 26);
        long r252 = (r11 + (r232 >> 26)) - 67108864;
        long r13 = r252 >> 63;
        long r38 = r36 & r13;
        long r55 = r52 & r13;
        long r73 = r72 & r13;
        long r92 = r9 & r13;
        long r112 = r11 & r13;
        long r132 = ~r13;
        long r56 = r55 | ((r143 & 67108863) & r132);
        long r74 = r73 | ((r212 & 67108863) & r132);
        long r93 = r92 | ((r232 & 67108863) & r132);
        long r310 = ((r38 | (r172 & r132)) | (r56 << 26)) & 4294967295L;
        long r57 = ((r56 >> 6) | (r74 << 20)) & 4294967295L;
        long r75 = ((r74 >> 12) | (r93 << 14)) & 4294967295L;
        long r94 = ((r93 >> 18) | ((r112 | (r252 & r132)) << 8)) & 4294967295L;
        long r311 = r310 + zza(r53, 16);
        long r113 = r311 & 4294967295L;
        long r58 = (r57 + zza(r53, 20)) + (r311 >> 32);
        long r312 = r58 & 4294967295L;
        long r76 = (r75 + zza(r53, 24)) + (r58 >> 32);
        long r59 = r76 & 4294967295L;
        long r02 = ((r94 + zza(r53, 28)) + (r76 >> 32)) & 4294967295L;
        byte[] r77 = new byte[16];
        zza(r77, r113, 0);
        zza(r77, r312, 4);
        zza(r77, r59, 8);
        zza(r77, r02, 12);
        return r77;
    L14:
        throw new IllegalArgumentException("The key length in bytes must be 32.");
    }
}
