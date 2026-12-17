package com.google.android.recaptcha.internal;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class zzhj implements zzgx {
    public static final zzhj zza = null;

    static {
        zza = new zzhj();
    }

    private zzhj() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        int r02 = r10.length;
        if (r02 == 0) goto L21;
        Constructor<?> r32 = r9.zzc().zza(r10[0]);
        if (true == (r32 instanceof Object)) goto L7;
        r32 = null;
    L7:
        if (r32 == null) goto L19;
        if ((r32 instanceof Constructor) == false) goto L11;
        Constructor<?> r33 = r32;
    L12:
        Object[] r102 = r9.zzc().zzg(AbstractC1544j.k0(r10).subList(1, r02));
        r9.zzc().zze(r8, r33.newInstance(Arrays.copyOf(r102, r102.length)));     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        throw new zzce(6, 14, e);
    L11:
        r33 = r32.getClass().getConstructor(new Class[0]);
        goto L12
    L19:
        throw new zzce(4, 5, null);
    L21:
        throw new zzce(4, 3, null);
    }
}
