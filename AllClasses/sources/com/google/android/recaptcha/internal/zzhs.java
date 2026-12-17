package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzhs implements zzgx {
    public static final zzhs zza = null;

    static {
        zza = new zzhs();
    }

    private zzhs() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        int r02 = r9.length;
        if (r02 == 2) goto L9;
        if (r02 != 0) goto L8;
        r8.zzc().zze(r7, new zzbn());
        return;
    L8:
        throw new zzce(4, 3, null);
    L9:
        Object r72 = r8.zzc().zza(r9[0]);
        if (true == (r72 instanceof String)) goto L12;
        r72 = null;
    L12:
        String r73 = (String) r72;
        if (r73 == null) goto L24;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof zzbn)) goto L17;
        r92 = null;
    L17:
        zzbn r93 = (zzbn) r92;
        if (r93 == null) goto L22;
        byte[] r94 = zzev.zza(r8.zzb(), r93).zzd();
        r8.zzi().zzb(r73, new String[]{zzkh.zzh().zzi(r94, 0, r94.length)});
        return;
    L22:
        throw new zzce(4, 5, null);
    L24:
        throw new zzce(4, 5, null);
    }
}
