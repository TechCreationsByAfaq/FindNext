package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class zzbk {
    public static final /* synthetic */ int zza = 0;
    private static final ConcurrentHashMap zzb = null;

    static {
        zzb = new ConcurrentHashMap();
    }

    public static final void zza(int r42, long r52) {
        ConcurrentHashMap r02 = zzb;
        Integer r43 = Integer.valueOf(r42);
        Object r12 = r02.get(r43);
        if (r12 != null) goto L5;
        r12 = new zzbj();
    L5:
        zzbj r13 = (zzbj) r12;
        r13.zzg(r13.zzb() + 1);
        r13.zzf(r13.zzd() + r52);
        r13.zze(Math.max(r52, r13.zzc()));
        r02.put(r43, r13);
    }
}
