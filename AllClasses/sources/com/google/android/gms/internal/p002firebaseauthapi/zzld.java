package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzld implements zzpz<zzbg, zzbg> {
    private static final zzld zza = null;
    private static final zzps<zzof, zzbg> zzb = null;

    static {
        zza = new zzld();
        zzb = zzps.zza(new zzlc(), zzof.class, zzbg.class);
    }

    public zzld() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbg> zza() {
        return zzbg.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbg> zzb() {
        return zzbg.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzbg zza(zzob r42, zzok r52, zzqc<zzbg> r6) {
        if (r52.zza() == true) goto L5;
        zzoo r53 = zzow.zzb().zza().zza(r42, r52, "hybrid_encrypt", "encrypt");
    L6:
        zzoa r43 = r42.zzc();
        return new zzle(new zzlf(r6.zza(r43), r43.zza()), r53);
    L5:
        r53 = zzon.zza;
        goto L6
    }

    public static void zza(zzpy r12) {
        r12.zza(zza);
    }
}
