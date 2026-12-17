package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
final class zzajr {
    private static volatile int zza = 100;

    public static double zza(byte[] r02, int r12) {
        return Double.longBitsToDouble(zzd(r02, r12));
    }

    public static float zzb(byte[] r02, int r12) {
        return Float.intBitsToFloat(zzc(r02, r12));
    }

    public static int zzc(byte[] r22, int r32) {
        int r02 = ((r22[r32] & 255) | ((r22[r32 + 1] & 255) << 8)) | ((r22[r32 + 2] & 255) << 16);
        return ((r22[r32 + 3] & 255) << 24) | r02;
    }

    public static int zzd(byte[] r9, int r10, zzaju r11) {
        int r02 = r10 + 1;
        long r12 = r9[r10];
        if (r12 < 0) goto L6;
        r11.zzb = r12;
        return r02;
    L6:
        int r102 = r10 + 2;
        byte r03 = r9[r02];
        long r13 = (r12 & 127) | ((r03 & 127) << 7);
        int r32 = 7;
    L7:
        if (r03 >= 0) goto L9;
        int r04 = r102 + 1;
        r32 = r32 + 7;
        r13 = r13 | ((r10 & 127) << r32);
        r03 = r9[r102];
        r102 = r04;
        goto L7
    L9:
        r11.zzb = r13;
        return r102;
    }

    public static int zza(byte[] r22, int r32, zzaju r42) {
        int r33 = zzc(r22, r32, r42);
        int r02 = r42.zza;
        if (r02 < 0) goto L14;
        if (r02 > (r22.length - r33)) goto L12;
        if (r02 != 0) goto L9;
        r42.zzc = zzajv.zza;
        return r33;
    L9:
        r42.zzc = zzajv.zza(r22, r33, r02);
        return r33 + r02;
    L12:
        throw zzall.zzj();
    L14:
        throw zzall.zzf();
    }

    public static int zzb(zzanb<?> r22, int r32, byte[] r42, int r52, int r6, zzalm<?> r7, zzaju r8) {
        int r53 = zza(r22, r42, r52, r6, r8);
        r7.add(r8.zzc);
    L3:
        if (r53 >= r6) goto L7;
        int r02 = zzc(r42, r53, r8);
        if (r32 != r8.zza) goto L7;
        r53 = zza(r22, r42, r02, r6, r8);
        r7.add(r8.zzc);
    L7:
        return r53;
    }

    public static int zzc(byte[] r12, int r22, zzaju r32) {
        int r02 = r22 + 1;
        byte r23 = r12[r22];
        if (r23 < 0) goto L7;
        r32.zza = r23;
        return r02;
    L7:
        return zza(r23, r12, r02, r32);
    }

    public static long zzd(byte[] r7, int r8) {
        return ((r7[r8 + 7] & 255) << 56) | (((((((r7[r8] & 255) | ((r7[r8 + 1] & 255) << 8)) | ((r7[r8 + 2] & 255) << 16)) | ((r7[r8 + 3] & 255) << 24)) | ((r7[r8 + 4] & 255) << 32)) | ((r7[r8 + 5] & 255) << 40)) | ((r7[r8 + 6] & 255) << 48));
    }

    public static int zzb(byte[] r12, int r22, zzaju r32) {
        int r23 = zzc(r12, r22, r32);
        int r02 = r32.zza;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r32.zzc = "";
        return r23;
    L7:
        r32.zzc = zzaoa.zzb(r12, r23, r02);
        return r23 + r02;
    L10:
        throw zzall.zzf();
    }

    public static int zza(int r6, byte[] r7, int r8, int r9, Object r10, zzamm r11, zzanu<zzanx, zzanx> r12, zzaju r13) {
        zzaku r02 = r13.zzd;
        if (r02.zza(r11, r6 >>> 3) == null) goto L5;
        zzalf.zzd r102 = (zzalf.zzd) r10;
        r102.zza();
        zzakx<zzalf.zzc> r62 = r102.zzc;
        throw new NoSuchMethodError();
    L5:
        return zza(r6, r7, r8, r9, zzamq.zzc(r10), r13);
    }

    private static <T> int zza(zzanb<T> r8, byte[] r9, int r10, int r11, int r12, zzaju r13) {
        T r7 = r8.zza();
        int r92 = zza(r7, r8, r9, r10, r11, r12, r13);
        r8.zzd(r7);
        r13.zzc = r7;
        return r92;
    }

    public static int zza(zzanb<?> r7, int r8, byte[] r9, int r10, int r11, zzalm<Object> r12, zzaju r13) {
        int r02 = (r8 & (-8)) | 4;
        int r102 = zza(r7, r9, r10, r11, r02, r13);
        r12.add(r13.zzc);
    L3:
        if (r102 >= r11) goto L7;
        int r32 = zzc(r9, r102, r13);
        if (r8 != r13.zza) goto L7;
        r102 = zza(r7, r9, r32, r11, r02, r13);
        r12.add(r13.zzc);
    L7:
        return r102;
    }

    public static <T> int zza(zzanb<T> r7, byte[] r8, int r9, int r10, zzaju r11) {
        T r6 = r7.zza();
        int r82 = zza(r6, r7, r8, r9, r10, r11);
        r7.zzd(r6);
        r11.zzc = r6;
        return r82;
    }

    public static int zza(byte[] r22, int r32, zzalm<?> r42, zzaju r52) {
        zzali r43 = (zzali) r42;
        int r33 = zzc(r22, r32, r52);
        int r02 = r52.zza + r33;
    L3:
        if (r33 >= r02) goto L5;
        r33 = zzc(r22, r33, r52);
        r43.zzc(r52.zza);
        goto L3
    L5:
        if (r33 != r02) goto L8;
        return r33;
    L8:
        throw zzall.zzj();
    }

    public static int zza(int r10, byte[] r11, int r12, int r13, zzanx r14, zzaju r15) {
        if ((r10 >>> 3) == 0) goto L49;
        int r02 = r10 & 7;
        if (r02 != 0) goto L7;
        int r112 = zzd(r11, r12, r15);
        r14.zza(r10, Long.valueOf(r15.zzb));
        return r112;
    L7:
        if (r02 != 1) goto L9;
        r14.zza(r10, Long.valueOf(zzd(r11, r12)));
        return r12 + 8;
    L9:
        if (r02 != 2) goto L11;
        int r122 = zzc(r11, r12, r15);
        int r132 = r15.zza;
        if (r132 < 0) goto L43;
        if (r132 > (r11.length - r122)) goto L41;
        if (r132 != 0) goto L37;
        r14.zza(r10, zzajv.zza);
    L39:
        return r122 + r132;
    L37:
        r14.zza(r10, zzajv.zza(r11, r122, r132));
        goto L39
    L41:
        throw zzall.zzj();
    L43:
        throw zzall.zzf();
    L11:
        if (r02 != 3) goto L13;
        zzanx r03 = zzanx.zzd();
        int r8 = (r10 & (-8)) | 4;
        int r22 = r15.zze + 1;
        r15.zze = r22;
        zza(r22);
        int r23 = 0;
    L19:
        if (r12 >= r13) goto L24;
        int r42 = zzc(r11, r12, r15);
        int r123 = r15.zza;
        r23 = r123;
        if (r123 == r8) goto L23;
        int r24 = zza(r23, r11, r42, r13, r03, r15);
        r23 = r123;
        r12 = r24;
        goto L19
    L23:
        r12 = r42;
    L24:
        r15.zze--;
        if (r12 > r13) goto L30;
        if (r23 != r8) goto L30;
        r14.zza(r10, r03);
        return r12;
    L30:
        throw zzall.zzg();
    L13:
        if (r02 != 5) goto L17;
        r14.zza(r10, Integer.valueOf(zzc(r11, r12)));
        return r12 + 4;
    L17:
        throw zzall.zzc();
    L49:
        throw zzall.zzc();
    }

    public static int zza(int r22, byte[] r32, int r42, zzaju r52) {
        int r23 = r22 & 127;
        int r02 = r42 + 1;
        byte r12 = r32[r42];
        if (r12 < 0) goto L6;
        r52.zza = r23 | (r12 << 7);
        return r02;
    L6:
        int r24 = r23 | ((r12 & 127) << 7);
        int r13 = r42 + 2;
        byte r03 = r32[r02];
        if (r03 < 0) goto L10;
        r52.zza = r24 | (r03 << 14);
        return r13;
    L10:
        int r25 = r24 | ((r03 & 127) << 14);
        int r04 = r42 + 3;
        byte r14 = r32[r13];
        if (r14 < 0) goto L14;
        r52.zza = r25 | (r14 << 21);
        return r04;
    L14:
        int r26 = r25 | ((r14 & 127) << 21);
        int r43 = r42 + 4;
        byte r05 = r32[r04];
        if (r05 < 0) goto L18;
        r52.zza = r26 | (r05 << 28);
        return r43;
    L18:
        int r27 = r26 | ((r05 & 127) << 28);
    L19:
        int r06 = r43 + 1;
        if (r32[r43] >= 0) goto L21;
        r43 = r06;
        goto L19
    L21:
        r52.zza = r27;
        return r06;
    }

    public static int zza(int r22, byte[] r32, int r42, int r52, zzalm<?> r6, zzaju r7) {
        zzali r62 = (zzali) r6;
        int r43 = zzc(r32, r42, r7);
        r62.zzc(r7.zza);
    L3:
        if (r43 >= r52) goto L7;
        int r02 = zzc(r32, r43, r7);
        if (r22 != r7.zza) goto L7;
        r43 = zzc(r32, r02, r7);
        r62.zzc(r7.zza);
    L7:
        return r43;
    }

    public static <T> int zza(Object r7, zzanb<T> r8, byte[] r9, int r10, int r11, int r12, zzaju r13) {
        zzamq r02 = (zzamq) r8;
        int r82 = r13.zze + 1;
        r13.zze = r82;
        zza(r82);
        int r83 = r02.zza(r7, r9, r10, r11, r12, r13);
        r13.zze--;
        r13.zzc = r7;
        return r83;
    }

    public static <T> int zza(Object r6, zzanb<T> r7, byte[] r8, int r9, int r10, zzaju r11) {
        int r02 = r9 + 1;
        int r92 = r8[r9];
        if (r92 >= 0) goto L5;
        r02 = zza(r92, r8, r02, r11);
        r92 = r11.zza;
    L5:
        int r32 = r02;
        if (r92 < 0) goto L12;
        if (r92 > (r10 - r32)) goto L12;
        int r102 = r11.zze + 1;
        r11.zze = r102;
        zza(r102);
        int r93 = r92 + r32;
        r7.zza(r6, r8, r32, r93, r11);
        r11.zze--;
        r11.zzc = r6;
        return r93;
    L12:
        throw zzall.zzj();
    }

    public static int zza(int r22, byte[] r32, int r42, int r52, zzaju r6) {
        if ((r22 >>> 3) == 0) goto L35;
        int r02 = r22 & 7;
        if (r02 == 0) goto L33;
        if (r02 == 1) goto L31;
        if (r02 == 2) goto L29;
        if (r02 != 3) goto L13;
        int r23 = (r22 & (-8)) | 4;
        int r03 = 0;
    L19:
        if (r42 >= r52) goto L23;
        r42 = zzc(r32, r42, r6);
        r03 = r6.zza;
        if (r03 == r23) goto L23;
        r42 = zza(r03, r32, r42, r52, r6);
    L23:
        if (r42 > r52) goto L27;
        if (r03 != r23) goto L27;
        return r42;
    L27:
        throw zzall.zzg();
    L13:
        if (r02 != 5) goto L17;
        return r42 + 4;
    L17:
        throw zzall.zzc();
    L29:
        return zzc(r32, r42, r6) + r6.zza;
    L31:
        return r42 + 8;
    L33:
        return zzd(r32, r42, r6);
    L35:
        throw zzall.zzc();
    }

    private static void zza(int r12) {
        if (r12 >= zza) goto L6;
        return;
    L6:
        throw zzall.zzh();
    }
}
