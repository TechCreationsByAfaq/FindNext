package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzku {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] r22, int r32, zzkt r42) {
        int r33 = zzi(r22, r32, r42);
        int r02 = r42.zza;
        if (r02 < 0) goto L14;
        if (r02 > (r22.length - r33)) goto L12;
        if (r02 != 0) goto L9;
        r42.zzc = zzle.zzb;
        return r33;
    L9:
        r42.zzc = zzle.zzk(r22, r33, r02);
        return r33 + r02;
    L12:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L14:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static int zzb(byte[] r32, int r42) {
        int r02 = r32[r42] & 255;
        int r12 = r32[r42 + 1] & 255;
        int r22 = r32[r42 + 2] & 255;
        int r33 = r32[r42 + 3] & 255;
        int r34 = r33 << 24;
        return r34 | (((r12 << 8) | r02) | (r22 << 16));
    }

    public static int zzc(zzow r8, byte[] r9, int r10, int r11, int r12, zzkt r13) {
        Object r7 = r8.zze();
        int r92 = zzm(r7, r8, r9, r10, r11, r12, r13);
        r8.zzf(r7);
        r13.zzc = r7;
        return r92;
    }

    public static int zzd(zzow r7, byte[] r8, int r9, int r10, zzkt r11) {
        Object r6 = r7.zze();
        int r82 = zzn(r6, r7, r8, r9, r10, r11);
        r7.zzf(r6);
        r11.zzc = r6;
        return r82;
    }

    public static int zze(zzow r22, int r32, byte[] r42, int r52, int r6, zznk r7, zzkt r8) {
        int r53 = zzd(r22, r42, r52, r6, r8);
        r7.add(r8.zzc);
    L3:
        if (r53 >= r6) goto L8;
        int r02 = zzi(r42, r53, r8);
        if (r32 != r8.zza) goto L8;
        r53 = zzd(r22, r42, r02, r6, r8);
        r7.add(r8.zzc);
    L8:
        return r53;
    }

    public static int zzf(byte[] r22, int r32, zznk r42, zzkt r52) {
        zzne r43 = (zzne) r42;
        int r33 = zzi(r22, r32, r52);
        int r02 = r52.zza + r33;
    L3:
        if (r33 >= r02) goto L5;
        r33 = zzi(r22, r33, r52);
        r43.zzh(r52.zza);
        goto L3
    L5:
        if (r33 != r02) goto L8;
        return r33;
    L8:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(byte[] r32, int r42, zzkt r52) {
        int r43 = zzi(r32, r42, r52);
        int r02 = r52.zza;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r52.zzc = "";
        return r43;
    L7:
        r52.zzc = new String(r32, r43, r02, zznl.zza);
        return r43 + r02;
    L10:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static int zzh(int r9, byte[] r10, int r11, int r12, zzpm r13, zzkt r14) {
        if ((r9 >>> 3) == 0) goto L49;
        int r02 = r9 & 7;
        if (r02 != 0) goto L7;
        int r102 = zzl(r10, r11, r14);
        r13.zzj(r9, Long.valueOf(r14.zzb));
        return r102;
    L7:
        if (r02 != 1) goto L9;
        r13.zzj(r9, Long.valueOf(zzp(r10, r11)));
        return r11 + 8;
    L9:
        if (r02 != 2) goto L11;
        int r112 = zzi(r10, r11, r14);
        int r122 = r14.zza;
        if (r122 < 0) goto L43;
        if (r122 > (r10.length - r112)) goto L41;
        if (r122 != 0) goto L37;
        r13.zzj(r9, zzle.zzb);
    L39:
        return r112 + r122;
    L37:
        r13.zzj(r9, zzle.zzk(r10, r112, r122));
        goto L39
    L41:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L43:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L11:
        if (r02 != 3) goto L13;
        int r03 = (r9 & (-8)) | 4;
        zzpm r15 = zzpm.zzf();
        int r32 = r14.zze + 1;
        r14.zze = r32;
        zzq(r32);
        int r22 = 0;
    L19:
        if (r11 >= r12) goto L24;
        int r52 = zzi(r10, r11, r14);
        r22 = r14.zza;
        if (r22 == r03) goto L22;
        r11 = zzh(r22, r10, r52, r12, r15, r14);
        goto L19
    L22:
        r11 = r52;
    L24:
        r14.zze--;
        if (r11 > r12) goto L30;
        if (r22 != r03) goto L30;
        r13.zzj(r9, r15);
        return r11;
    L30:
        throw new zznn("Failed to parse the message.");
    L13:
        if (r02 != 5) goto L17;
        r13.zzj(r9, Integer.valueOf(zzb(r10, r11)));
        return r11 + 4;
    L17:
        throw new zznn("Protocol message contained an invalid tag (zero).");
    L49:
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    public static int zzi(byte[] r12, int r22, zzkt r32) {
        int r02 = r22 + 1;
        byte r23 = r12[r22];
        if (r23 < 0) goto L7;
        r32.zza = r23;
        return r02;
    L7:
        return zzj(r23, r12, r02, r32);
    }

    public static int zzj(int r22, byte[] r32, int r42, zzkt r52) {
        byte r02 = r32[r42];
        int r12 = r42 + 1;
        int r23 = r22 & 127;
        if (r02 < 0) goto L6;
        r52.zza = r23 | (r02 << 7);
        return r12;
    L6:
        int r24 = r23 | ((r02 & 127) << 7);
        int r03 = r42 + 2;
        byte r13 = r32[r12];
        if (r13 < 0) goto L10;
        r52.zza = r24 | (r13 << 14);
        return r03;
    L10:
        int r25 = r24 | ((r13 & 127) << 14);
        int r14 = r42 + 3;
        byte r04 = r32[r03];
        if (r04 < 0) goto L14;
        r52.zza = r25 | (r04 << 21);
        return r14;
    L14:
        int r26 = r25 | ((r04 & 127) << 21);
        int r43 = r42 + 4;
        byte r05 = r32[r14];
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

    public static int zzk(int r22, byte[] r32, int r42, int r52, zznk r6, zzkt r7) {
        zzne r62 = (zzne) r6;
        int r43 = zzi(r32, r42, r7);
        r62.zzh(r7.zza);
    L3:
        if (r43 >= r52) goto L8;
        int r02 = zzi(r32, r43, r7);
        if (r22 != r7.zza) goto L8;
        r43 = zzi(r32, r02, r7);
        r62.zzh(r7.zza);
    L8:
        return r43;
    }

    public static int zzl(byte[] r9, int r10, zzkt r11) {
        long r02 = r9[r10];
        int r32 = r10 + 1;
        if (r02 < 0) goto L6;
        r11.zzb = r02;
        return r32;
    L6:
        int r102 = r10 + 2;
        byte r22 = r9[r32];
        long r03 = (r02 & 127) | ((r22 & 127) << 7);
        int r33 = 7;
    L7:
        if (r22 >= 0) goto L9;
        int r23 = r102 + 1;
        r33 = r33 + 7;
        r03 = r03 | ((r10 & 127) << r33);
        r22 = r9[r102];
        r102 = r23;
        goto L7
    L9:
        r11.zzb = r03;
        return r102;
    }

    public static int zzm(Object r7, zzow r8, byte[] r9, int r10, int r11, int r12, zzkt r13) {
        zzol r02 = (zzol) r8;
        int r82 = r13.zze + 1;
        r13.zze = r82;
        zzq(r82);
        int r83 = r02.zzc(r7, r9, r10, r11, r12, r13);
        r13.zze--;
        r13.zzc = r7;
        return r83;
    }

    public static int zzn(Object r6, zzow r7, byte[] r8, int r9, int r10, zzkt r11) {
        int r02 = r9 + 1;
        int r92 = r8[r9];
        if (r92 >= 0) goto L5;
        r02 = zzj(r92, r8, r02, r11);
        r92 = r11.zza;
    L5:
        int r32 = r02;
        if (r92 < 0) goto L12;
        if (r92 > (r10 - r32)) goto L12;
        int r102 = r11.zze + 1;
        r11.zze = r102;
        zzq(r102);
        int r93 = r92 + r32;
        r7.zzi(r6, r8, r32, r93, r11);
        r11.zze--;
        r11.zzc = r6;
        return r93;
    L12:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzo(int r32, byte[] r42, int r52, int r6, zzkt r7) {
        if ((r32 >>> 3) == 0) goto L35;
        int r02 = r32 & 7;
        if (r02 == 0) goto L33;
        if (r02 == 1) goto L31;
        if (r02 == 2) goto L29;
        if (r02 != 3) goto L13;
        int r33 = (r32 & (-8)) | 4;
        int r03 = 0;
    L19:
        if (r52 >= r6) goto L23;
        r52 = zzi(r42, r52, r7);
        r03 = r7.zza;
        if (r03 == r33) goto L23;
        r52 = zzo(r03, r42, r52, r6, r7);
    L23:
        if (r52 > r6) goto L27;
        if (r03 != r33) goto L27;
        return r52;
    L27:
        throw new zznn("Failed to parse the message.");
    L13:
        if (r02 != 5) goto L17;
        return r52 + 4;
    L17:
        throw new zznn("Protocol message contained an invalid tag (zero).");
    L29:
        return zzi(r42, r52, r7) + r7.zza;
    L31:
        return r52 + 8;
    L33:
        return zzl(r42, r52, r7);
    L35:
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    public static long zzp(byte[] r18, int r19) {
        return (((((((r18[r19] & 255) | ((r18[r19 + 1] & 255) << 8)) | ((r18[r19 + 2] & 255) << 16)) | ((r18[r19 + 3] & 255) << 24)) | ((r18[r19 + 4] & 255) << 32)) | ((r18[r19 + 5] & 255) << 40)) | ((r18[r19 + 6] & 255) << 48)) | ((r18[r19 + 7] & 255) << 56);
    }

    private static void zzq(int r12) {
        if (r12 >= zzb) goto L6;
        return;
    L6:
        throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
