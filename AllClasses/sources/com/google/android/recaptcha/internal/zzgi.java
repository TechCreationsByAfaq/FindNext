package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class zzgi implements zzgx {
    public static final zzgi zza = null;

    static {
        zza = new zzgi();
    }

    private zzgi() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 3) goto L34;
        Object r72 = r8.zzc().zza(r9[0]);
        if (true == (r72 instanceof Object)) goto L8;
        r72 = null;
    L8:
        if (r72 == null) goto L32;
        Object r42 = r8.zzc().zza(r9[1]);
        if (true == (r42 instanceof Integer)) goto L12;
        r42 = null;
    L12:
        Integer r43 = (Integer) r42;
        if (r43 == null) goto L30;
        int r44 = r43.intValue();
        Object r82 = r8.zzc().zza(r9[2]);
        if (true == (r82 instanceof Object)) goto L17;
        r82 = null;
    L17:
        if (r82 == null) goto L28;
        Array.set(r72, r44, r82);     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        if ((e instanceof ArrayIndexOutOfBoundsException) == false) goto L26;
        throw new zzce(4, 22, e);
    L26:
        throw new zzce(4, 25, e);
    L28:
        throw new zzce(4, 5, null);
    L30:
        throw new zzce(4, 5, null);
    L32:
        throw new zzce(4, 5, null);
    L34:
        throw new zzce(4, 3, null);
    }
}
