package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzbq {
    private boolean zza;
    private zzbk zzb;
    private final zzcb zzc;
    private zzbp zzd;
    private zzbn zze;

    public /* synthetic */ zzbq(zzcb r12, zzbt r22) {
        this(r12);
    }

    public static /* bridge */ /* synthetic */ zzbk zza(zzbq r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ zzbp zzb(zzbq r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ zzbn zzc(zzbq r02) {
        return r02.zze;
    }

    public static /* bridge */ /* synthetic */ zzcb zzd(zzbq r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ boolean zze(zzbq r02) {
        return r02.zza;
    }

    private zzbq(zzcb r22) {
        this.zzb = zzbk.zza;
        this.zzd = null;
        this.zze = null;
        this.zzc = r22;
    }

    public static /* bridge */ /* synthetic */ void zza(zzbq r02, zzbn r12) {
        r02.zze = r12;
    }

    public final zzbq zzb() {
        this.zzd = zzbp.zzb();
        return this;
    }

    public static /* bridge */ /* synthetic */ void zza(zzbq r02, boolean r12) {
        r02.zza = false;
    }

    public final zzbq zza() {
        zzbn r02 = this.zze;
        if (r02 == null) goto L5;
        zzbn.zza(r02);
    L5:
        this.zza = true;
        return this;
    }
}
