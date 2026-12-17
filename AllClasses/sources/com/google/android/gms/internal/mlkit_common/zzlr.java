package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzlr {
    private zzmd zza;
    private Long zzb;
    private zzlm zzc;
    private Long zzd;
    private zzls zze;
    private Long zzf;

    public zzlr() {
    }

    public static /* bridge */ /* synthetic */ zzlm zza(zzlr r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ zzls zzh(zzlr r02) {
        return r02.zze;
    }

    public static /* bridge */ /* synthetic */ zzmd zzj(zzlr r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Long zzk(zzlr r02) {
        return r02.zzf;
    }

    public static /* bridge */ /* synthetic */ Long zzl(zzlr r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ Long zzm(zzlr r02) {
        return r02.zzb;
    }

    public final zzlr zzb(Long r12) {
        this.zzf = r12;
        return this;
    }

    public final zzlr zzc(zzls r12) {
        this.zze = r12;
        return this;
    }

    public final zzlr zzd(zzlm r12) {
        this.zzc = r12;
        return this;
    }

    public final zzlr zze(Long r52) {
        this.zzd = Long.valueOf(r52.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzlr zzf(zzmd r12) {
        this.zza = r12;
        return this;
    }

    public final zzlr zzg(Long r52) {
        this.zzb = Long.valueOf(r52.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzlu zzi() {
        return new zzlu(this, null);
    }
}
