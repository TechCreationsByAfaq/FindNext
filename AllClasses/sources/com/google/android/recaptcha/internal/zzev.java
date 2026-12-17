package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zzev {
    public static final zzrl zza(zzbn r42, zzbn r52) {
        zzrj r02 = zzrl.zzf();
        r02.zzq(zzqb.zzb(r42.zzb()));
        TimeUnit r12 = TimeUnit.NANOSECONDS;
        r02.zzr(zzpz.zza(r42.zza(r12)));
        r02.zze(zzqb.zzb(r52.zzb()));
        r02.zzf(zzpz.zza(r52.zza(r12)));
        return (zzrl) r02.zzi();
    }
}
