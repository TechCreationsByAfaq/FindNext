package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgm implements zzgx {
    public static final zzgm zza = null;

    static {
        zza = new zzgm();
    }

    private zzgm() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r6, zzgd r7, zzue... r8) {
        boolean r32 = true;
        if (r8.length != 1) goto L37;
        Object r82 = r7.zzc().zza(r8[0]);
        if (true == (r82 instanceof Object)) goto L7;
        r82 = null;
    L7:
        if (r82 == null) goto L35;
    L14:
        e = move-exception;
        throw e;
    L12:
        e = move-exception;
        throw new zzce(6, 8, e);
    L10:
        if ((r82 instanceof String) == false) goto L16;
        r82 = r7.zzh().zza((String) r82);     // Catch: Exception -> L12 zzce -> L14
    L16:
        zzge r72 = r7.zzc();     // Catch: Exception -> L12 zzce -> L14
        zzgc.zza(r82);     // Catch: Exception -> L12 zzce -> L19
    L29:
        r72.zze(r6, Boolean.valueOf(r32));     // Catch: Exception -> L12 zzce -> L14
        return;
    L19:
        e = move-exception;
        if (e.zzb() != 8) goto L23;
    L24:
        r32 = false;
        goto L29
    L23:
        if (e.zzb() == 6) goto L24;
        if (e.zzb() == 47) goto L29;
        throw e;     // Catch: Exception -> L12 zzce -> L14
    L35:
        throw new zzce(4, 5, null);
    L37:
        throw new zzce(4, 3, null);
    }
}
