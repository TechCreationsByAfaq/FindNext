package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;

/* loaded from: classes.dex */
final class zzaoa {
    private static final zzaob zza = null;

    static {
        if (zzanz.zzc() == false) goto L5;
        zzanz.zzd();
    L5:
        zza = new zzaoe();
    }

    public static /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        byte r02 = r6[r7 - 1];
        int r82 = r8 - r7;
        if (r82 != 0) goto L5;
        if (r02 <= (-12)) goto L27;
        return -1;
    L27:
        return r02;
    L5:
        if (r82 != 1) goto L7;
        byte r62 = r6[r7];
        if (r02 > (-12)) goto L24;
        if (r62 > (-65)) goto L24;
        return (r62 << 8) ^ r02;
    L24:
        return -1;
    L7:
        if (r82 != 2) goto L17;
        byte r83 = r6[r7];
        byte r63 = r6[r7 + 1];
        if (r02 > (-12)) goto L15;
        if (r83 > (-65)) goto L15;
        if (r63 > (-65)) goto L15;
        return (r63 << 16) ^ ((r83 << 8) ^ r02);
    L15:
        return -1;
    L17:
        throw new AssertionError();
    }

    public static String zzb(byte[] r12, int r22, int r32) {
        return zza.zza(r12, r22, r32);
    }

    public static boolean zzc(byte[] r22, int r32, int r42) {
        if (zza.zza(0, r22, r32, r42) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static int zza(String r12, byte[] r22, int r32, int r42) {
        return zza.zza(r12, r22, r32, r42);
    }

    public static int zza(String r8) {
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
        if (55296 > r6) goto L26;
        if (r6 > 57343) goto L26;
        if (Character.codePointAt(r8, r22) < 65536) goto L25;
        r22 = r22 + 1;
        goto L26
    L25:
        throw new zzaod(r22, r43);
    L27:
        r32 = r32 + r12;
    L28:
        if (r32 < r02) goto L31;
        return r32;
    L31:
        throw new IllegalArgumentException(r.p("UTF-8 length does not fit in int: ", r32 + 4294967296L));
    }
}
