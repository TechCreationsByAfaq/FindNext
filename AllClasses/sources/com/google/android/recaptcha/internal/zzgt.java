package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public final class zzgt implements zzgx {
    public static final zzgt zza = null;

    static {
        zza = new zzgt();
    }

    private zzgt() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r12, zzgd r13, zzue... r14) {
        int r22 = r14.length;
        Object r52 = null;
        if (r22 == 4) goto L8;
        if (r22 == 5) goto L8;
        throw new zzce(4, 3, null);
    L8:
        Object r7 = r13.zzc().zza(r14[0]);
        if (true == (r7 instanceof Integer)) goto L11;
        r7 = null;
    L11:
        Integer r72 = (Integer) r7;
        if (r72 == null) goto L44;
        int r73 = r72.intValue();
        Object r8 = r13.zzc().zza(r14[1]);
        if (true == (r8 instanceof Integer)) goto L16;
        r8 = null;
    L16:
        Integer r82 = (Integer) r8;
        if (r82 == null) goto L42;
        int r83 = r82.intValue();
        Object r9 = r13.zzc().zza(r14[2]);
        if (true == (r9 instanceof String)) goto L21;
        r9 = null;
    L21:
        String r92 = (String) r9;
        if (r92 == null) goto L40;
        String r93 = r13.zzh().zza(r92);
        Object r32 = r13.zzc().zza(r14[3]);
        if (true == (r32 instanceof String)) goto L26;
        r32 = null;
    L26:
        String r33 = (String) r32;
        if (r33 == null) goto L38;
        String r34 = r13.zzh().zza(r33);
        if (r22 != 5) goto L31;
        r52 = r13.zzc().zza(r14[4]);
    L31:
        zzfz r142 = new zzfz(r83);
        Class r23 = zzgc.zza(r93);     // Catch: Exception -> L34
        r13.zzc().zze(r73, Proxy.newProxyInstance(r23.getClassLoader(), new Class[]{r23}, new zzga(r142, r34, r52)));     // Catch: Exception -> L34
        r13.zzc().zze(r12, r142);     // Catch: Exception -> L34
        return;
    L34:
        e = move-exception;
        throw new zzce(6, 20, e);
    L38:
        throw new zzce(4, 5, null);
    L40:
        throw new zzce(4, 5, null);
    L42:
        throw new zzce(4, 5, null);
    L44:
        throw new zzce(4, 5, null);
    }
}
