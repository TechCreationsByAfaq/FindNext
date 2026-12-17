package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzhm implements zzgx {
    public static final zzhm zza = null;

    static {
        zza = new zzhm();
    }

    private zzhm() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r52, zzgd r6, zzue... r7) {
        if (r7.length != 1) goto L14;
        Object r53 = r6.zzc().zza(r7[0]);
        if (true == (r53 instanceof String)) goto L7;
        r53 = null;
    L7:
        String r54 = (String) r53;
        if (r54 == null) goto L12;
        r6.zzf(r54);
        return;
    L12:
        throw new zzce(4, 5, null);
    L14:
        throw new zzce(4, 3, null);
    }
}
