package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzdt {
    public static int zza(byte[] r22, int r32, zzds r42) {
        int r33 = zzj(r22, r32, r42);
        int r02 = r42.zza;
        if (r02 < 0) goto L14;
        if (r02 > (r22.length - r33)) goto L12;
        if (r02 != 0) goto L9;
        r42.zzc = zzee.zzb;
        return r33;
    L9:
        r42.zzc = zzee.zzk(r22, r33, r02);
        return r33 + r02;
    L12:
        throw zzfa.zzf();
    L14:
        throw zzfa.zzc();
    }

    public static int zzb(byte[] r22, int r32) {
        int r02 = ((r22[r32] & 255) | ((r22[r32 + 1] & 255) << 8)) | ((r22[r32 + 2] & 255) << 16);
        return ((r22[r32 + 3] & 255) << 24) | r02;
    }

    public static int zzc(zzgh r8, byte[] r9, int r10, int r11, int r12, zzds r13) {
        zzfz r82 = (zzfz) r8;
        Object r7 = r82.zzd();
        int r92 = r82.zzb(r7, r9, r10, r11, r12, r13);
        r82.zze(r7);
        r13.zzc = r7;
        return r92;
    }

    public static int zzd(zzgh r6, byte[] r7, int r8, int r9, zzds r10) {
        int r02 = r8 + 1;
        int r82 = r7[r8];
        if (r82 >= 0) goto L5;
        r02 = zzk(r82, r7, r02, r10);
        r82 = r10.zza;
    L5:
        int r32 = r02;
        if (r82 < 0) goto L12;
        if (r82 > (r9 - r32)) goto L12;
        Object r92 = r6.zzd();
        int r83 = r82 + r32;
        r6.zzg(r92, r7, r32, r83, r10);
        r6.zze(r92);
        r10.zzc = r92;
        return r83;
    L12:
        throw zzfa.zzf();
    }

    public static int zze(zzgh r22, int r32, byte[] r42, int r52, int r6, zzey r7, zzds r8) {
        int r53 = zzd(r22, r42, r52, r6, r8);
        r7.add(r8.zzc);
    L3:
        if (r53 >= r6) goto L8;
        int r02 = zzj(r42, r53, r8);
        if (r32 != r8.zza) goto L8;
        r53 = zzd(r22, r42, r02, r6, r8);
        r7.add(r8.zzc);
    L8:
        return r53;
    }

    public static int zzf(byte[] r22, int r32, zzey r42, zzds r52) {
        zzev r43 = (zzev) r42;
        int r33 = zzj(r22, r32, r52);
        int r02 = r52.zza + r33;
    L3:
        if (r33 >= r02) goto L5;
        r33 = zzj(r22, r33, r52);
        r43.zze(r52.zza);
        goto L3
    L5:
        if (r33 != r02) goto L8;
        return r33;
    L8:
        throw zzfa.zzf();
    }

    public static int zzg(byte[] r32, int r42, zzds r52) {
        int r43 = zzj(r32, r42, r52);
        int r02 = r52.zza;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r52.zzc = "";
        return r43;
    L7:
        r52.zzc = new String(r32, r43, r02, zzez.zzb);
        return r43 + r02;
    L10:
        throw zzfa.zzc();
    }

    public static int zzh(byte[] r12, int r22, zzds r32) {
        int r23 = zzj(r12, r22, r32);
        int r02 = r32.zza;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r32.zzc = "";
        return r23;
    L7:
        r32.zzc = zzhm.zzb(r12, r23, r02);
        return r23 + r02;
    L10:
        throw zzfa.zzc();
    }

    public static int zzi(int r9, byte[] r10, int r11, int r12, zzgz r13, zzds r14) {
        if ((r9 >>> 3) == 0) goto L48;
        int r02 = r9 & 7;
        if (r02 != 0) goto L7;
        int r102 = zzm(r10, r11, r14);
        r13.zzf(r9, Long.valueOf(r14.zzb));
        return r102;
    L7:
        if (r02 != 1) goto L9;
        r13.zzf(r9, Long.valueOf(zzn(r10, r11)));
        return r11 + 8;
    L9:
        if (r02 != 2) goto L11;
        int r112 = zzj(r10, r11, r14);
        int r122 = r14.zza;
        if (r122 < 0) goto L42;
        if (r122 > (r10.length - r112)) goto L40;
        if (r122 != 0) goto L36;
        r13.zzf(r9, zzee.zzb);
    L38:
        return r112 + r122;
    L36:
        r13.zzf(r9, zzee.zzk(r10, r112, r122));
        goto L38
    L40:
        throw zzfa.zzf();
    L42:
        throw zzfa.zzc();
    L11:
        if (r02 != 3) goto L13;
        int r03 = (r9 & (-8)) | 4;
        zzgz r7 = zzgz.zzc();
        int r15 = 0;
    L19:
        if (r11 >= r12) goto L24;
        int r32 = zzj(r10, r11, r14);
        int r113 = r14.zza;
        if (r113 == r03) goto L22;
        r15 = r113;
        r11 = zzi(r113, r10, r32, r12, r7, r14);
        goto L19
    L22:
        r15 = r113;
        r11 = r32;
    L24:
        if (r11 > r12) goto L29;
        if (r15 != r03) goto L29;
        r13.zzf(r9, r7);
        return r11;
    L29:
        throw zzfa.zzd();
    L13:
        if (r02 != 5) goto L17;
        r13.zzf(r9, Integer.valueOf(zzb(r10, r11)));
        return r11 + 4;
    L17:
        throw zzfa.zza();
    L48:
        throw zzfa.zza();
    }

    public static int zzj(byte[] r12, int r22, zzds r32) {
        int r02 = r22 + 1;
        byte r23 = r12[r22];
        if (r23 < 0) goto L7;
        r32.zza = r23;
        return r02;
    L7:
        return zzk(r23, r12, r02, r32);
    }

    public static int zzk(int r22, byte[] r32, int r42, zzds r52) {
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
        if (r32[r43] >= 0) goto L22;
        r43 = r06;
        goto L19
    L22:
        r52.zza = r27;
        return r06;
    }

    public static int zzl(int r22, byte[] r32, int r42, int r52, zzey r6, zzds r7) {
        zzev r62 = (zzev) r6;
        int r43 = zzj(r32, r42, r7);
        r62.zze(r7.zza);
    L3:
        if (r43 >= r52) goto L8;
        int r02 = zzj(r32, r43, r7);
        if (r22 != r7.zza) goto L8;
        r43 = zzj(r32, r02, r7);
        r62.zze(r7.zza);
    L8:
        return r43;
    }

    public static int zzm(byte[] r9, int r10, zzds r11) {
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

    public static long zzn(byte[] r7, int r8) {
        return ((r7[r8 + 7] & 255) << 56) | (((((((r7[r8] & 255) | ((r7[r8 + 1] & 255) << 8)) | ((r7[r8 + 2] & 255) << 16)) | ((r7[r8 + 3] & 255) << 24)) | ((r7[r8 + 4] & 255) << 32)) | ((r7[r8 + 5] & 255) << 40)) | ((r7[r8 + 6] & 255) << 48));
    }
}
