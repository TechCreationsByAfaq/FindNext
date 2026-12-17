package com.google.android.recaptcha.internal;

import java.util.Arrays;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class zzha implements zzgx {
    public static final zzha zza = null;

    static {
        zza = new zzha();
    }

    private zzha() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        int r02 = r9.length;
        if (r02 == 0) goto L18;
        Object r32 = r8.zzc().zza(r9[0]);
        if (true == (r32 instanceof Class)) goto L7;
        r32 = null;
    L7:
        Class r33 = (Class) r32;
        if (r33 == null) goto L16;
        Class[] r92 = r8.zzc().zzf(AbstractC1544j.k0(r9).subList(1, r02));
        r8.zzc().zze(r7, r33.getConstructor((Class[]) Arrays.copyOf(r92, r92.length)));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        throw new zzce(6, 9, e);
    L16:
        throw new zzce(4, 5, null);
    L18:
        throw new zzce(4, 3, null);
    }
}
