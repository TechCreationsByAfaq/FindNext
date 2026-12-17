package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzhm {
    private static final zzhk zza = null;

    static {
        if (zzhi.zzu() == true) goto L5;
    L7:
        zza = new zzhl();
        return;
    L5:
        if (zzhi.zzv() == false) goto L7;
        int r02 = zzdr.zza;
        goto L7
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        byte r02 = r6[r7 - 1];
        int r82 = r8 - r7;
        if (r82 != 0) goto L5;
        if (r02 > (-12)) goto L23;
        return r02;
    L23:
        return -1;
    L5:
        if (r82 != 1) goto L7;
        byte r62 = r6[r7];
        if (r02 > (-12)) goto L23;
        if (r62 > (-65)) goto L23;
        return r02 ^ (r62 << 8);
    L7:
        if (r82 != 2) goto L15;
        byte r83 = r6[r7];
        byte r63 = r6[r7 + 1];
        if (r02 > (-12)) goto L23;
        if (r83 > (-65)) goto L23;
        if (r63 > (-65)) goto L23;
        return ((r83 << 8) ^ r02) ^ (r63 << 16);
    L15:
        throw new AssertionError();
    }

    public static String zzb(byte[] r12, int r13, int r14) {
        int r42 = r12.length;
        if (((r13 | r14) | ((r42 - r13) - r14)) < 0) goto L41;
        int r43 = r13 + r14;
        char[] r142 = new char[r14];
        int r52 = 0;
    L5:
        if (r13 >= r43) goto L10;
        byte r6 = r12[r13];
        if (zzhj.zzd(r6) == false) goto L10;
        r13 = r13 + 1;
        r142[r52] = (char) r6;
        r52 = r52 + 1;
    L10:
        int r11 = r52;
    L11:
        if (r13 >= r43) goto L39;
        int r53 = r13 + 1;
        byte r62 = r12[r13];
        if (zzhj.zzd(r62) == true) goto L14;
        if (r62 < (-32)) goto L22;
        if (r62 < (-16)) goto L29;
        if (r53 >= (r43 - 2)) goto L37;
        int r7 = r13 + 2;
        int r8 = r13 + 3;
        r13 = r13 + 4;
        zzhj.zza(r62, r12[r53], r12[r7], r12[r8], r142, r11);
        r11 = r11 + 2;
        goto L11
    L37:
        throw zzfa.zzb();
    L29:
        if (r53 >= (r43 - 1)) goto L32;
        int r72 = r13 + 2;
        r13 = r13 + 3;
        zzhj.zzb(r62, r12[r53], r12[r72], r142, r11);
        r11 = r11 + 1;
        goto L11
    L32:
        throw zzfa.zzb();
    L22:
        if (r53 >= r43) goto L25;
        r13 = r13 + 2;
        zzhj.zzc(r62, r12[r53], r142, r11);
        r11 = r11 + 1;
        goto L11
    L25:
        throw zzfa.zzb();
    L14:
        r142[r11] = (char) r62;
        r11 = r11 + 1;
        r13 = r53;
    L15:
        if (r13 >= r43) goto L11;
        byte r54 = r12[r13];
        if (zzhj.zzd(r54) == false) goto L11;
        r13 = r13 + 1;
        r142[r11] = (char) r54;
        r11 = r11 + 1;
        goto L15
    L39:
        return new String(r142, 0, r11);
    L41:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r42), Integer.valueOf(r13), Integer.valueOf(r14)}));
    }

    public static boolean zzc(byte[] r32) {
        return zza.zzb(r32, 0, r32.length);
    }

    public static boolean zzd(byte[] r12, int r22, int r32) {
        return zza.zzb(r12, r22, r32);
    }
}
