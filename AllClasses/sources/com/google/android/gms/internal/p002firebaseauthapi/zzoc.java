package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class zzoc<P> extends zzod<P> implements zzcd<P> {
    public zzoc(String r22, Class<P> r32, zzamv<? extends zzamm> r42) {
        super(r22, r32, zzwx.zzb.zzc, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcd
    public final zzwx zzc(zzajv r52) {
        zzqb r53 = zzqb.zza(this.zza, r52, this.zzb, zzxz.zzd, null);
        Object r54 = zzoz.zza().zza(r53, zzbf.zza());
        if ((r54 instanceof zzce) == false) goto L7;
        zzbi r55 = ((zzce) r54).zzc();
        zzqb r56 = (zzqb) zzoz.zza().zza(r55, zzqb.class, zzbf.zza());
        return (zzwx) ((zzalf) zzwx.zza().zza(r56.zzf()).zza(r56.zzd()).zza(r56.zza()).zze());
    L7:
        throw new GeneralSecurityException("Key not private key");
    }
}
