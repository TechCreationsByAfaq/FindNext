package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgz implements zzgx {
    public static final zzgz zza = null;

    static {
        zza = new zzgz();
    }

    private zzgz() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r6, zzgd r7, zzue... r8) {
        if (r8.length != 1) goto L23;
        Object r82 = r7.zzc().zza(r8[0]);
        if (true == (r82 instanceof Object)) goto L7;
        r82 = null;
    L7:
        if (r82 == null) goto L21;
    L13:
        e = move-exception;
        throw e;
    L11:
        e = move-exception;
        throw new zzce(6, 8, e);
    L9:
        if ((r82 instanceof String) == false) goto L15;
        r82 = r7.zzh().zza((String) r82);     // Catch: Exception -> L11 zzce -> L13
    L15:
        r7.zzc().zze(r6, zzgc.zza(r82));     // Catch: Exception -> L11 zzce -> L13
        return;
    L21:
        throw new zzce(4, 5, null);
    L23:
        throw new zzce(4, 3, null);
    }
}
