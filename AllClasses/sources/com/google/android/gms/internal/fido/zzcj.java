package com.google.android.gms.internal.fido;

import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class zzcj {
    public static int zza(int r52, int r6, RoundingMode r7) {
        r7.getClass();
        if (r6 == 0) goto L32;
        int r02 = r52 / r6;
        int r12 = r52 - (r6 * r02);
        if (r12 != 0) goto L7;
        return r02;
    L7:
        int r32 = 1;
        int r53 = ((r52 ^ r6) >> 31) | 1;
        switch(zzci.zza[r7.ordinal()]) {
            case 1: goto L29;
            case 2: goto L30;
            case 3: goto L26;
            case 4: goto L28;
            case 5: goto L24;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int r13 = Math.abs(r12);
        int r14 = r13 - (Math.abs(r6) - r13);
        if (r14 == 0) goto L14;
        if (r14 <= 0) goto L30;
    L14:
        if (r7 == RoundingMode.HALF_UP) goto L28;
        if (r7 == RoundingMode.HALF_EVEN) goto L20;
        r32 = 0;
    L20:
        if (((r02 & 1) & r32) == 0) goto L30;
    L24:
        if (r53 <= 0) goto L30;
    L26:
        if (r53 >= 0) goto L30;
    L29:
        zzck.zza(false);
    L30:
        return r02;
    L10:
        throw new AssertionError();
    L28:
        return r02 + r53;
    L32:
        throw new ArithmeticException("/ by zero");
    }

    public static int zzb(int r12, RoundingMode r22) {
        if (r12 <= 0) goto L19;
        switch(zzci.zza[r22.ordinal()]) {
            case 1: goto L12;
            case 2: goto L17;
            case 3: goto L17;
            case 4: goto L10;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L7;
            default: goto L6;
        };
    L7:
        int r23 = Integer.numberOfLeadingZeros(r12);
        return (31 - r23) + ((((-1257966797) >>> r23) - r12) >>> 31);
    L6:
        throw new AssertionError();
    L10:
        return 32 - Integer.numberOfLeadingZeros(r12 - 1);
    L12:
        if (((r12 - 1) & r12) != 0) goto L14;
        boolean r24 = true;
    L15:
        zzck.zza(r24);
        goto L17
    L14:
        r24 = false;
    L17:
        return 31 - Integer.numberOfLeadingZeros(r12);
    L19:
        throw new IllegalArgumentException("x (0) must be > 0");
    }
}
