package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzeo {
    private static final zzps<zzet, zzba> zza = null;
    private static final zzbh<zzba> zzb = null;
    private static final zzor<zzev> zzc = null;

    static {
        zza = zzps.zza(new zzen(), zzet.class, zzba.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzba.class, zzwx.zzb.zze, zzxn.zze());
        zzc = new zzeq();
    }

    public static /* synthetic */ zzba zza(zzet r22) {
        return zzia.zza(zzca.zza(((zzev) ((zzcy) r22.zza())).zzc()).zza(((zzev) ((zzcy) r22.zza())).zzc()), r22.zzd());
    }

    public static /* synthetic */ zzet zza(zzev r02, Integer r12) {
        return zzet.zza(r02, r12);
    }

    public static void zza(boolean r22) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzex.zza();
        zzpa.zza().zza(zza);
        zzop.zza().zza(zzc, zzev.class);
        zznq.zza().zza(zzb, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
    }
}
