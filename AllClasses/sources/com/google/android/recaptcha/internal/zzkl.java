package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzkl {
    public static void zza(boolean r22, String r32, long r42, long r6) {
        if (r22 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("overflow: " + r32 + "(" + r42 + ", " + r6 + ")");
    }

    public static void zzb(boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }
}
