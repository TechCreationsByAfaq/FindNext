package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class zzgu implements zzgx {
    public static final zzgu zza = null;

    static {
        zza = new zzgu();
    }

    private zzgu() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L29;
        Object r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L27;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof Integer)) goto L12;
        r92 = null;
    L12:
        Integer r93 = (Integer) r92;
        if (r93 == null) goto L25;
        int r94 = r93.intValue();
    L18:
        e = move-exception;
        throw new zzce(6, 21, e);
    L16:
        if ((r02 instanceof String) == false) goto L20;
        r02 = r8.zzh().zza((String) r02);     // Catch: Exception -> L18
    L20:
        r8.zzc().zze(r7, Array.newInstance(zzgc.zza(r02), r94));     // Catch: Exception -> L18
        return;
    L25:
        throw new zzce(4, 5, null);
    L27:
        throw new zzce(4, 5, null);
    L29:
        throw new zzce(4, 3, null);
    }
}
