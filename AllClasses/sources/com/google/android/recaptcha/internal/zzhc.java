package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class zzhc implements zzgx {
    public static final zzhc zza = null;

    static {
        zza = new zzhc();
    }

    private zzhc() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r10, zzgd r11, zzue... r12) {
        int r02 = r12.length;
        if (r02 < 2) goto L33;
        Class<?> r42 = r11.zzc().zza(r12[0]);
        if (true == (r42 instanceof Object)) goto L8;
        r42 = null;
    L8:
        if (r42 == null) goto L31;
        if ((r42 instanceof Class) == false) goto L12;
        Class<?> r43 = r42;
    L13:
        Object r7 = r11.zzc().zza(r12[1]);
        if (true == (r7 instanceof String)) goto L16;
        r7 = null;
    L16:
        String r72 = (String) r7;
        if (r72 == null) goto L29;
        String r13 = r11.zzh().zza(r72);
        if (l.c(r13, "forName") == true) goto L27;
        Class[] r122 = r11.zzc().zzf(AbstractC1544j.k0(r12).subList(2, r02));
        r11.zzc().zze(r10, r43.getMethod(r13, (Class[]) Arrays.copyOf(r122, r122.length)));     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        throw new zzce(6, 13, e);
    L27:
        throw new zzce(6, 48, null);
    L29:
        throw new zzce(4, 5, null);
    L12:
        r43 = r42.getClass();
        goto L13
    L31:
        throw new zzce(4, 5, null);
    L33:
        throw new zzce(4, 3, null);
    }
}
