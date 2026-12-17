package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class zzhd implements zzgx {
    public static final zzhd zza = null;

    static {
        zza = new zzhd();
    }

    private zzhd() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r6, zzgd r7, zzue... r8) {
        if (r8.length != 2) goto L18;
        Object r02 = r7.zzc().zza(r8[0]);
        if (true == (r02 instanceof Field)) goto L7;
        r02 = null;
    L7:
        Field r03 = (Field) r02;
        if (r03 == null) goto L16;
        r7.zzc().zze(r6, r03.get(r7.zzc().zza(r8[1])));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        throw new zzce(6, 16, e);
    L16:
        throw new zzce(4, 5, null);
    L18:
        throw new zzce(4, 3, null);
    }
}
