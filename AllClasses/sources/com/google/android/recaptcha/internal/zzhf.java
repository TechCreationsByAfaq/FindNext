package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class zzhf implements zzgx {
    public static final zzhf zza = null;

    static {
        zza = new zzhf();
    }

    private zzhf() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        int r02 = r10.length;
        if (r02 < 2) goto L18;
        Object r42 = r9.zzc().zza(r10[0]);
        if (true == (r42 instanceof Method)) goto L7;
        r42 = null;
    L7:
        Method r43 = (Method) r42;
        if (r43 == null) goto L16;
        Object r12 = r9.zzc().zza(r10[1]);
        Object[] r102 = r9.zzc().zzg(AbstractC1544j.k0(r10).subList(2, r02));
        r9.zzc().zze(r8, r43.invoke(r12, Arrays.copyOf(r102, r102.length)));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        throw new zzce(6, 15, e);
    L16:
        throw new zzce(4, 5, null);
    L18:
        throw new zzce(4, 3, null);
    }
}
