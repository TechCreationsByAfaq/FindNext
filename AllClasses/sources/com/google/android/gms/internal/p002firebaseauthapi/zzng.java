package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzng {
    private static final byte[][] zza = null;

    static {
        zza = new byte[][]{new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};
    }

    public static void zza(long[] r27, byte[] r28, byte[] r29) {
        int r32 = 32;
        if (r29.length != 32) goto L25;
        byte[] r22 = Arrays.copyOf(r29, r29.length);
        r22[31] = (byte) (r22[31] & 127);
        int r42 = 0;
        int r52 = 0;
    L5:
        byte[][] r6 = zza;
        if (r52 >= r6.length) goto L12;
        if (MessageDigest.isEqual(r6[r52], r22) == true) goto L11;
        r52 = r52 + 1;
        goto L5
    L11:
        throw new InvalidKeyException(f.r("Banned public key: ", zzzx.zza(r6[r52])));
    L12:
        long[] r23 = zznm.zza(r22);
        long[] r62 = new long[19];
        long[] r7 = new long[19];
        r7[0] = 1;
        long[] r10 = new long[19];
        r10[0] = 1;
        long[] r11 = new long[19];
        long[] r12 = new long[19];
        long[] r13 = new long[19];
        r13[0] = 1;
        long[] r14 = new long[19];
        long[] r15 = new long[19];
        r15[0] = 1;
        int r8 = 10;
        System.arraycopy(r23, 0, r62, 0, 10);
        int r9 = 0;
    L13:
        if (r9 >= r32) goto L19;
        int r33 = r28[31 - r9] & 255;
    L16:
        if (r42 >= 8) goto L18;
        int r53 = (r33 >> (7 - r42)) & 1;
        zza(r10, r62, r53);
        zza(r11, r7, r53);
        long[] r16 = Arrays.copyOf(r10, r8);
        int r17 = r33;
        long[] r34 = new long[19];
        long[] r02 = new long[19];
        int r18 = r9;
        long[] r92 = new long[19];
        int r19 = r42;
        long[] r43 = new long[19];
        long[] r54 = new long[19];
        long[] r21 = r15;
        long[] r152 = new long[19];
        long[] r35 = new long[19];
        zznm.zzd(r10, r11);
        zznm.zzc(r11, r16);
        long[] r82 = Arrays.copyOf(r62, 10);
        zznm.zzd(r62, r7);
        zznm.zzc(r7, r82);
        zznm.zzb(r43, r62, r11);
        zznm.zzb(r54, r10, r7);
        zznm.zzb(r43);
        zznm.zza(r43);
        zznm.zzb(r54);
        zznm.zza(r54);
        long[] r232 = r62;
        System.arraycopy(r43, 0, r82, 0, 10);
        zznm.zzd(r43, r54);
        zznm.zzc(r54, r82);
        zznm.zzb(r35, r43);
        zznm.zzb(r152, r54);
        zznm.zzb(r54, r152, r23);
        zznm.zzb(r54);
        zznm.zza(r54);
        System.arraycopy(r35, 0, r12, 0, 10);
        System.arraycopy(r54, 0, r13, 0, 10);
        zznm.zzb(r02, r10);
        zznm.zzb(r92, r11);
        zznm.zzb(r14, r02, r92);
        zznm.zzb(r14);
        zznm.zza(r14);
        zznm.zzc(r92, r02);
        Arrays.fill(r34, 10, 18, 0);
        zznm.zza(r34, r92, 121665);
        zznm.zza(r34);
        zznm.zzd(r34, r02);
        zznm.zzb(r21, r92, r34);
        zznm.zzb(r21);
        zznm.zza(r21);
        zza(r14, r12, r53);
        zza(r21, r13, r53);
        r42 = r19 + 1;
        r62 = r12;
        r33 = r17;
        r9 = r18;
        r12 = r232;
        r8 = 10;
        long[] r24 = r13;
        r13 = r7;
        r7 = r24;
        long[] r25 = r14;
        r14 = r10;
        r10 = r25;
        r15 = r11;
        r11 = r21;
        goto L16
    L18:
        r9 = r9 + 1;
        r32 = 32;
        r42 = 0;
        r8 = 10;
        goto L13
    L19:
        int r03 = r8;
        long[] r110 = new long[r03];
        zznm.zza(r110, r11);
        zznm.zza(r27, r10, r110);
        long[] r111 = new long[r03];
        long[] r44 = new long[r03];
        long[] r83 = new long[11];
        long[] r93 = new long[11];
        long[] r55 = new long[11];
        zznm.zza(r111, r23, r27);
        zznm.zzd(r44, r23, r27);
        long[] r04 = new long[r03];
        r04[0] = 486662;
        zznm.zzd(r93, r44, r04);
        zznm.zza(r93, r93, r7);
        zznm.zzd(r93, r62);
        zznm.zza(r93, r93, r111);
        zznm.zza(r93, r93, r62);
        zznm.zza(r83, r93, 4);
        zznm.zza(r83);
        zznm.zza(r93, r111, r7);
        zznm.zzc(r93, r93, r7);
        zznm.zza(r55, r44, r62);
        zznm.zzd(r93, r93, r55);
        zznm.zzb(r93, r93);
        if (MessageDigest.isEqual(zznm.zzc(r83), zznm.zzc(r93)) == false) goto L23;
        return;
    L23:
        throw new IllegalStateException(f.r("Arithmetic error in curve multiplication with the public key: ", zzzx.zza(r29)));
    L25:
        throw new InvalidKeyException("Public key length is not 32-byte");
    }

    private static void zza(long[] r6, long[] r7, int r8) {
        int r82 = -r8;
        int r02 = 0;
    L4:
        if (r02 >= 10) goto L6;
        int r32 = (((int) r6[r02]) ^ ((int) r7[r02])) & r82;
        r6[r02] = ((int) r1) ^ r32;
        r7[r02] = ((int) r7[r02]) ^ r32;
        r02 = r02 + 1;
        goto L4
    }
}
