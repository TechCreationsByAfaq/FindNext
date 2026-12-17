package com.google.android.gms.internal.mlkit_code_scanner;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public final class zziv {
    private Integer zza;
    private Long zzb;
    private zzka zzc;
    private Boolean zzd;

    public zziv() {
    }

    public static /* bridge */ /* synthetic */ zzka zzf(zziv r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Boolean zzg(zziv r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ Integer zzh(zziv r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Long zzi(zziv r02) {
        return r02.zzb;
    }

    public final zziv zza(Boolean r12) {
        this.zzd = r12;
        return this;
    }

    public final zziv zzb(Long r52) {
        this.zzb = Long.valueOf(r52.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zziv zzc(zzka r12) {
        this.zzc = r12;
        return this;
    }

    public final zziv zzd(Integer r22) {
        this.zza = Integer.valueOf(r22.intValue() & f.API_PRIORITY_OTHER);
        return this;
    }

    public final zzix zze() {
        return new zzix(this, null);
    }
}
