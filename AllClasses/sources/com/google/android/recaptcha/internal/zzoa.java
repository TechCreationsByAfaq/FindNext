package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzoa implements zzox {
    private static final zzog zza = null;
    private final zzog zzb;

    static {
        zza = new zzny();
    }

    public zzoa() {
        zzmw r12 = zzmw.zza();
        int r22 = zzos.zza;
        zznz r02 = new zznz(new zzog[]{r12, zza});
        byte[] r13 = zznl.zzb;
        this.zzb = r02;
    }

    @Override // com.google.android.recaptcha.internal.zzox
    public final zzow zza(Class r9) {
        int r02 = zzoy.zza;
        if (zznd.class.isAssignableFrom(r9) == true) goto L5;
        int r03 = zzos.zza;
    L5:
        zzof r22 = this.zzb.zzb(r9);
        if (r22.zzb() == true) goto L14;
        int r04 = zzos.zza;
        zzoo r32 = zzop.zza();
        zznv r42 = zznw.zza();
        zzpl r52 = zzoy.zzm();
        if ((r22.zzc() - 1) == 1) goto L11;
        zzmp r05 = zzmr.zza();
    L13:
        return zzol.zzm(r9, r22, r32, r42, r52, r05, zzoe.zza());
    L11:
        r05 = null;
        goto L13
    L14:
        int r92 = zzos.zza;
        return zzom.zzc(zzoy.zzm(), zzmr.zza(), r22.zza());
    }
}
