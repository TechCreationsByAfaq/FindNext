package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzbs implements zzoa {
    private static final zzbu zza = null;
    private final zzbi zzb;
    private final zzxc zzc;
    private final zzbk zzd;
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final zzbu zzh;

    static {
        zza = new zzbr();
    }

    public /* synthetic */ zzbs(zzbi r12, zzxc r22, int r32, boolean r42, boolean r52, zzbu r6, zzbt r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    public static /* bridge */ /* synthetic */ int zza(zzbs r02) {
        return r02.zze;
    }

    public static /* bridge */ /* synthetic */ zzbi zzb(zzbs r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ zzxc zzc(zzbs r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ zzbu zzd() {
        return zza;
    }

    public static /* bridge */ /* synthetic */ boolean zze(zzbs r02) {
        return r02.zzf;
    }

    public static /* bridge */ /* synthetic */ boolean zzf(zzbs r02) {
        return r02.zzg;
    }

    private zzbs(zzbi r12, zzxc r22, int r32, boolean r42, boolean r52, zzbu r6) {
        this.zzb = r12;
        this.zzc = r22;
        int r13 = zzbo.zza[r22.ordinal()];
        if (r13 != 1) goto L5;
        zzbk r14 = zzbk.zza;
    L9:
        this.zzd = r14;
        this.zze = r32;
        this.zzf = r42;
        this.zzg = r52;
        this.zzh = r6;
        return;
    L5:
        if (r13 == 2) goto L7;
        r14 = zzbk.zzb;
        goto L9
    L7:
        r14 = zzbk.zzc;
        goto L9
    }

    public static /* synthetic */ void zzd(zzbs r02) {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoa
    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoa
    public final zzbi zzb() {
        this.zzh.zza(this);
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoa
    public final zzbk zzc() {
        return this.zzd;
    }

    public final boolean zze() {
        return this.zzf;
    }
}
