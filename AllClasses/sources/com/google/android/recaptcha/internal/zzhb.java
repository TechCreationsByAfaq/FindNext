package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzhb implements zzgx {
    public static final zzhb zza = null;

    static {
        zza = new zzhb();
    }

    private zzhb() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L28;
        Class<?> r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L26;
        if ((r02 instanceof Class) == false) goto L12;
        Class<?> r03 = r02;
    L13:
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof String)) goto L16;
        r92 = null;
    L16:
        String r93 = (String) r92;
        if (r93 == null) goto L24;
        r8.zzc().zze(r7, r03.getField(r8.zzh().zza(r93)));     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        throw new zzce(6, 10, e);
    L24:
        throw new zzce(4, 5, null);
    L12:
        r03 = r02.getClass();
        goto L13
    L26:
        throw new zzce(4, 5, null);
    L28:
        throw new zzce(4, 3, null);
    }
}
