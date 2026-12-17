package com.google.android.gms.internal.mlkit_common;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzi {
    public static final zzi zza = null;
    public static final zzi zzb = null;
    public static final zzi zzc = null;
    private final boolean zzd;
    private final boolean zze;
    private final zzar zzf;

    static {
        zzf r12 = null;
        zzg r02 = new zzg(r12);
        r02.zzb();
        zza = r02.zzd();
        zzg r03 = new zzg(r12);
        r03.zzb();
        r03.zza(new zze());
        zzb = r03.zzd();
        zzg r04 = new zzg(r12);
        r04.zzc();
        zzc = r04.zzd();
    }

    public /* synthetic */ zzi(boolean r12, boolean r22, zzar r32, zzh r42) {
        this.zzd = r12;
        this.zze = false;
        this.zzf = r32;
    }

    public static /* bridge */ /* synthetic */ boolean zza(zzi r02) {
        boolean r03 = r02.zze;
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean zzb(zzi r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ int zzc(zzi r52, Context r6, zzr r7) {
        zzar r02 = r52.zzf;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        int r32 = ((zzs) r02.get(r22)).zza(r6, r7, r52.zzd) - 1;
        r22 = r22 + 1;
        if (r32 != 1) goto L3;
        return 2;
    L8:
        return 3;
    }
}
