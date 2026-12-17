package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public final class zzgs implements zzgx {
    public static final zzgs zza = null;

    static {
        zza = new zzgs();
    }

    private zzgs() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r12, zzgd r13, zzue... r14) {
        int r22 = r14.length;
        if (r22 == 4) goto L8;
        if (r22 == 5) goto L8;
        throw new zzce(4, 3, null);
    L8:
        Object r7 = r13.zzc().zza(r14[0]);
        if (true == (r7 instanceof String)) goto L11;
        r7 = null;
    L11:
        String r72 = (String) r7;
        if (r72 == null) goto L47;
        Object r8 = r13.zzc().zza(r14[1]);
        if (true == (r8 instanceof Object)) goto L16;
        r8 = null;
    L16:
        if (r8 == null) goto L45;
        Object r9 = r13.zzc().zza(r14[2]);
        if (true == (r9 instanceof String)) goto L20;
        r9 = null;
    L20:
        String r92 = (String) r9;
        if (r92 == null) goto L43;
        String r93 = r13.zzh().zza(r92);
        Object r32 = r13.zzc().zza(r14[3]);
        if (r22 != 5) goto L32;
        Object r142 = r13.zzc().zza(r14[4]);
        if (true == (r142 instanceof Integer)) goto L27;
        r142 = null;
    L27:
        Integer r143 = (Integer) r142;
        if (r143 == null) goto L31;
        int r144 = r143.intValue();
    L48:
    L36:
        e = move-exception;
        throw new zzce(6, 20, e);
    L34:
        if ((r8 instanceof String) == false) goto L38;
        r8 = r13.zzh().zza((String) r8);     // Catch: Exception -> L36
    L38:
        Class r23 = zzgc.zza(r8);     // Catch: Exception -> L36
        r13.zzc().zze(r12, Proxy.newProxyInstance(r23.getClassLoader(), new Class[]{r23}, new zzfy(new zzgr(r13, r72, r144), r93, r32)));     // Catch: Exception -> L36
        return;
    L31:
        throw new zzce(4, 5, null);
    L32:
        r144 = -1;
        goto L48
    L43:
        throw new zzce(4, 5, null);
    L45:
        throw new zzce(4, 5, null);
    L47:
        throw new zzce(4, 5, null);
    }
}
