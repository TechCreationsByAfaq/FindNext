package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzhp {
    private static final int[] zza = null;

    static {
        zza = zza(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    }

    private static int zza(int r12, int r22) {
        int r02 = r12 << r22;
        return (r12 >>> (-r22)) | r02;
    }

    public static int[] zzb(int[] r42, int[] r52) {
        int[] r02 = new int[16];
        zza(r02, r42);
        r02[12] = r52[0];
        r02[13] = r52[1];
        r02[14] = r52[2];
        r02[15] = r52[3];
        zza(r02);
        r02[4] = r02[12];
        r02[5] = r02[13];
        r02[6] = r02[14];
        r02[7] = r02[15];
        return Arrays.copyOf(r02, 8);
    }

    private static void zza(int[] r22, int r32, int r42, int r52, int r6) {
        int r02 = r22[r32] + r22[r42];
        r22[r32] = r02;
        int r03 = zza(r02 ^ r22[r6], 16);
        r22[r6] = r03;
        int r12 = r22[r52] + r03;
        r22[r52] = r12;
        int r04 = zza(r22[r42] ^ r12, 12);
        r22[r42] = r04;
        int r13 = r22[r32] + r04;
        r22[r32] = r13;
        int r33 = zza(r22[r6] ^ r13, 8);
        r22[r6] = r33;
        int r62 = r22[r52] + r33;
        r22[r52] = r62;
        r22[r42] = zza(r22[r42] ^ r62, 7);
    }

    public static void zza(int[] r32, int[] r42) {
        int[] r02 = zza;
        System.arraycopy(r02, 0, r32, 0, r02.length);
        System.arraycopy(r42, 0, r32, r02.length, 8);
    }

    public static void zza(int[] r16) {
        int r22 = 0;
    L4:
        if (r22 >= 10) goto L6;
        zza(r16, 0, 4, 8, 12);
        zza(r16, 1, 5, 9, 13);
        zza(r16, 2, 6, 10, 14);
        zza(r16, 3, 7, 11, 15);
        zza(r16, 0, 5, 10, 15);
        zza(r16, 1, 6, 11, 12);
        zza(r16, 2, 7, 8, 13);
        zza(r16, 3, 4, 9, 14);
        r22 = r22 + 1;
        goto L4
    }

    public static byte[] zza(byte[] r12, byte[] r22) {
        int[] r13 = zzb(zza(r12), zza(r22));
        ByteBuffer r23 = ByteBuffer.allocate(r13.length << 2).order(ByteOrder.LITTLE_ENDIAN);
        r23.asIntBuffer().put(r13);
        return r23.array();
    }

    public static int[] zza(byte[] r12) {
        if ((r12.length % 4) != 0) goto L7;
        IntBuffer r13 = ByteBuffer.wrap(r12).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] r02 = new int[r13.remaining()];
        r13.get(r02);
        return r02;
    L7:
        throw new IllegalArgumentException("invalid input length");
    }
}
