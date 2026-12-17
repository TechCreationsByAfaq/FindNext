package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class zzho implements zzgx {
    public static final zzho zza = null;

    static {
        zza = new zzho();
    }

    private zzho() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r52, zzgd r6, zzue... r7) {
        if (r7.length != 2) goto L18;
        Object r53 = r6.zzc().zza(r7[0]);
        if (true == (r53 instanceof Field)) goto L7;
        r53 = null;
    L7:
        Field r54 = (Field) r53;
        if (r54 == null) goto L16;
        r54.set(null, r6.zzc().zza(r7[1]));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        throw new zzce(6, 11, e);
    L16:
        throw new zzce(4, 5, null);
    L18:
        throw new zzce(4, 3, null);
    }
}
