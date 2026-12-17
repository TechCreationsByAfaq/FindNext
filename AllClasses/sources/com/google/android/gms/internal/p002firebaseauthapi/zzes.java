package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzes {
    private static final zzbh<zzba> zza = null;
    private static final zzor<zzfc> zzb = null;
    private static final zzps<zzfd, zzba> zzc = null;

    static {
        zza = zzod.zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzba.class, zzwx.zzb.zzb, zzxt.zze());
        zzb = new zzer();
        zzc = zzps.zza(new zzeu(), zzfd.class, zzba.class);
    }

    public static /* synthetic */ zzba zza(zzfd r32) {
        String r02 = ((zzfc) ((zzcy) r32.zza())).zzd();
        return zzia.zza(zzep.zza(((zzfc) ((zzcy) r32.zza())).zzb(), zzca.zza(r02).zza(r02)), r32.zzd());
    }

    public static /* synthetic */ zzfd zza(zzfc r02, Integer r12) {
        return zzfd.zza(r02, r12);
    }

    public static void zza(boolean r22) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzfg.zza();
        zzop.zza().zza(zzb, zzfc.class);
        zzpa.zza().zza(zzc);
        zznq.zza().zza(zza, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
    }
}
