package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;
import java.util.List;

/* loaded from: classes.dex */
public final class zzgh implements zzgx {
    public static final zzgh zza = null;

    static {
        zza = new zzgh();
    }

    private zzgh() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L37;
        Object r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L35;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof Integer)) goto L12;
        r92 = null;
    L12:
        Integer r93 = (Integer) r92;
        if (r93 == null) goto L33;
        int r94 = r93.intValue();
    L18:
        e = move-exception;
        if ((e instanceof ArrayIndexOutOfBoundsException) == false) goto L31;
        throw new zzce(4, 22, e);
    L31:
        throw new zzce(4, 23, e);
    L16:
        if ((r02 instanceof String) == false) goto L21;
        Object r95 = String.valueOf(((String) r02).charAt(r94));     // Catch: Exception -> L18
    L24:
        r8.zzc().zze(r7, r95);     // Catch: Exception -> L18
        return;
    L21:
        if ((r02 instanceof List) == false) goto L23;
        r95 = ((List) r02).get(r94);     // Catch: Exception -> L18
        goto L24
    L23:
        r95 = Array.get(r02, r94);     // Catch: Exception -> L18
        goto L24
    L33:
        throw new zzce(4, 5, null);
    L35:
        throw new zzce(4, 5, null);
    L37:
        throw new zzce(4, 3, null);
    }
}
