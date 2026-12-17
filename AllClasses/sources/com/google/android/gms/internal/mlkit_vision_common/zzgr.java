package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public final class zzgr {
    private Long zza;
    private zzgs zzb;
    private zzgn zzc;
    private Integer zzd;
    private Integer zze;
    private Integer zzf;
    private Integer zzg;

    public zzgr() {
    }

    public static /* bridge */ /* synthetic */ zzgn zza(zzgr r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ zzgs zzi(zzgr r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Integer zzk(zzgr r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ Integer zzl(zzgr r02) {
        return r02.zzf;
    }

    public static /* bridge */ /* synthetic */ Integer zzm(zzgr r02) {
        return r02.zze;
    }

    public static /* bridge */ /* synthetic */ Integer zzn(zzgr r02) {
        return r02.zzg;
    }

    public static /* bridge */ /* synthetic */ Long zzo(zzgr r02) {
        return r02.zza;
    }

    public final zzgr zzb(Long r52) {
        this.zza = Long.valueOf(r52.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzgr zzc(Integer r22) {
        this.zzd = Integer.valueOf(r22.intValue() & f.API_PRIORITY_OTHER);
        return this;
    }

    public final zzgr zzd(zzgn r12) {
        this.zzc = r12;
        return this;
    }

    public final zzgr zze(Integer r22) {
        this.zzf = Integer.valueOf(r22.intValue() & f.API_PRIORITY_OTHER);
        return this;
    }

    public final zzgr zzf(zzgs r12) {
        this.zzb = r12;
        return this;
    }

    public final zzgr zzg(Integer r22) {
        this.zze = Integer.valueOf(r22.intValue() & f.API_PRIORITY_OTHER);
        return this;
    }

    public final zzgr zzh(Integer r22) {
        this.zzg = Integer.valueOf(r22.intValue() & f.API_PRIORITY_OTHER);
        return this;
    }

    public final zzgu zzj() {
        return new zzgu(this, null);
    }
}
