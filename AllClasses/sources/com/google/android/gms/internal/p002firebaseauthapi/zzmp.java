package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzmp implements zzbg {
    private zzmp(zzbg r12, byte[] r22) {
    }

    public static zzbg zza(zzof r42) {
        zzqb r02 = r42.zza(zzbf.zza());
        zzbg r12 = (zzbg) zznq.zza().zza(r02.zzf(), zzbg.class).zzb(r02.zzd());
        zzxz r03 = r02.zzb();
        int r22 = zzmo.zza[r03.ordinal()];
        if (r22 != 1) goto L5;
        byte[] r43 = zzpe.zza.zzb();
    L16:
        return new zzmp(r12, r43);
    L5:
        if (r22 != 2) goto L7;
    L13:
        r43 = zzpe.zza(r42.zzb().intValue()).zzb();
        goto L16
    L7:
        if (r22 == 3) goto L13;
        if (r22 != 4) goto L12;
        r43 = zzpe.zzb(r42.zzb().intValue()).zzb();
        goto L16
    L12:
        throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(r03)));
    }
}
