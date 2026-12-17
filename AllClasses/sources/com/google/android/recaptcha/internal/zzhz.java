package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class zzhz implements zzhx {
    private final zzhy zza;

    public zzhz(zzhy r12, zzhw r22) {
        this.zza = r12;
    }

    private final zztz zzb(String r9, List r10) {
        if (r9.length() == 0) goto L15;
        zzhv r102 = new zzhv(this.zza.zza(AbstractC1545k.K0(r10)), 255, zzhv.zzb());     // Catch: Exception -> L8
        StringBuilder r02 = new StringBuilder(r9.length());     // Catch: Exception -> L8
        int r22 = 0;
    L6:
        if (r22 >= r9.length()) goto L10;
        r02.append((char) (r9.charAt(r22) ^ ((int) r102.zza())));     // Catch: Exception -> L8
        r22 = r22 + 1;     // Catch: Exception -> L8
        goto L6
    L10:
        String r92 = r02.toString();     // Catch: Exception -> L8
        return zztz.zzg(zzkh.zzh().zzj(r92));
    L8:
        e = move-exception;
        throw new zzce(3, 18, e);
    L15:
        throw new zzce(3, 17, null);
    }

    @Override // com.google.android.recaptcha.internal.zzhx
    public final zztz zza(zzub r42) {
        zzjh r02 = zzjh.zzb();
        zztz r43 = zzb(r42.zzj(), r42.zzk());
        r02.zzf();
        long r03 = r02.zza(TimeUnit.MICROSECONDS);
        int r22 = zzbk.zza;
        zzbk.zza(zzbl.zzh.zza(), r03);
        return r43;
    }
}
