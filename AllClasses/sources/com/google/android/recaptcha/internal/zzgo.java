package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgo implements zzgx {
    public static final zzgo zza = null;

    static {
        zza = new zzgo();
    }

    private zzgo() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L21;
        Object r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof String)) goto L7;
        r02 = null;
    L7:
        String r03 = (String) r02;
        if (r03 == null) goto L19;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof String)) goto L12;
        r92 = null;
    L12:
        String r93 = (String) r92;
        if (r93 == null) goto L17;
        r8.zzc().zze(r7, r03.concat(r93));
        return;
    L17:
        throw new zzce(4, 5, null);
    L19:
        throw new zzce(4, 5, null);
    L21:
        throw new zzce(4, 3, null);
    }
}
