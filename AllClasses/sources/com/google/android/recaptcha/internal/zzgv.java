package com.google.android.recaptcha.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzgv implements zzgx {
    public static final zzgv zza = null;

    static {
        zza = new zzgv();
    }

    private zzgv() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        if (r10.length != 2) goto L37;
        Object r02 = r9.zzc().zza(r10[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L35;
        Object r102 = r9.zzc().zza(r10[1]);
        if (true == (r102 instanceof Integer)) goto L12;
        r102 = null;
    L12:
        Integer r103 = (Integer) r102;
        if (r103 == null) goto L33;
        int r104 = r103.intValue();
    L18:
        e = move-exception;
        throw new zzce(4, 6, e);
    L16:
        if ((r02 instanceof Integer) == false) goto L21;
        Object r105 = Integer.valueOf(((Number) r02).intValue() / r104);     // Catch: ArithmeticException -> L18
    L26:
        r9.zzc().zze(r8, r105);     // Catch: ArithmeticException -> L18
        return;
    L21:
        if ((r02 instanceof int[]) == false) goto L29;
        int[] r03 = (int[]) r02;     // Catch: ArithmeticException -> L18
        int r42 = r03.length;     // Catch: ArithmeticException -> L18
        ArrayList r32 = new ArrayList(r42);     // Catch: ArithmeticException -> L18
        int r52 = 0;
    L23:
        if (r52 >= r42) goto L25;
        r32.add(Integer.valueOf(r03[r52] / r104));     // Catch: ArithmeticException -> L18
        r52 = r52 + 1;     // Catch: ArithmeticException -> L18
        goto L23
    L25:
        r105 = r32.toArray(new Integer[0]);     // Catch: ArithmeticException -> L18
        goto L26
    L29:
        throw new zzce(4, 5, null);     // Catch: ArithmeticException -> L18
    L33:
        throw new zzce(4, 5, null);
    L35:
        throw new zzce(4, 5, null);
    L37:
        throw new zzce(4, 3, null);
    }
}
