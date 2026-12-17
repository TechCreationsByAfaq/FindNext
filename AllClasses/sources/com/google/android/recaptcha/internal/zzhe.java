package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class zzhe implements zzgx {
    public static final zzhe zza = null;

    static {
        zza = new zzhe();
    }

    private zzhe() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r6, zzgd r7, zzue... r8) {
        if (r8.length != 1) goto L17;
        Object r82 = r7.zzc().zza(r8[0]);
        if (true == (r82 instanceof Field)) goto L7;
        r82 = null;
    L7:
        Field r83 = (Field) r82;
        if (r83 == null) goto L15;
        r7.zzc().zze(r6, r83.get(null));     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        throw new zzce(6, 16, e);
    L15:
        throw new zzce(4, 5, null);
    L17:
        throw new zzce(4, 3, null);
    }
}
