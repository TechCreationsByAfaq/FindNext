package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwx;

/* loaded from: classes.dex */
public class zzod<P> implements zzbh<P> {
    final String zza;
    final zzwx.zzb zzb;
    private final Class<P> zzc;

    public zzod(String r12, Class<P> r22, zzwx.zzb r32, zzamv<? extends zzamm> r42) {
        this.zza = r12;
        this.zzc = r22;
        this.zzb = r32;
    }

    public static <P> zzbh<P> zza(String r12, Class<P> r22, zzwx.zzb r32, zzamv<? extends zzamm> r42) {
        return new zzod(r12, r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final P zzb(zzajv r52) {
        zzqb r53 = zzqb.zza(this.zza, r52, this.zzb, zzxz.zzd, null);
        zzbi r54 = zzoz.zza().zza(r53, zzbf.zza());
        return (P) zzpa.zza().zza(r54, this.zzc);
    }

    public static <P> zzcd<P> zza(String r12, Class<P> r22, zzamv<? extends zzamm> r32) {
        return new zzoc(r12, r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final zzwx zza(zzajv r42) {
        zzqe r43 = zzqe.zza((zzxb) ((zzalf) zzxb.zza().zza(this.zza).zza(r42).zza(zzxz.zzd).zze()));
        zzcb r44 = zzoz.zza().zza(r43);
        zzbi r45 = zzop.zza().zza(r44, null);
        zzqb r46 = (zzqb) zzoz.zza().zza(r45, zzqb.class, zzbf.zza());
        return (zzwx) ((zzalf) zzwx.zza().zza(r46.zzf()).zza(r46.zzd()).zza(r46.zza()).zze());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final Class<P> zza() {
        return this.zzc;
    }
}
