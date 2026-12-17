package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzjf;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzjb {
    private static final zzps<zzja, zzbe> zza = null;
    private static final zzbh<zzbe> zzb = null;
    private static final zzot<zzjf> zzc = null;
    private static final zzor<zzjf> zzd = null;

    static {
        zza = zzps.zza(new zzje(), zzja.class, zzbe.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.AesSivKey", zzbe.class, zzwx.zzb.zzb, zzup.zze());
        zzc = new zzjd();
        zzd = new zzjg();
    }

    public static /* synthetic */ zzbe zza(zzja r12) {
        zza((zzjf) ((zzjj) r12.zza()));
        return zzyx.zza(r12);
    }

    public static zzja zza(zzjf r12, Integer r22) {
        zza(r12);
        return zzja.zzc().zza(r12).zza(r22).zza(zzaal.zza(r12.zzb())).zza();
    }

    public static void zza(boolean r32) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzjs.zza();
        zzpa.zza().zza(zza);
        zzox r33 = zzox.zza();
        HashMap r02 = new HashMap();
        r02.put("AES256_SIV", zzjq.zza);
        r02.put("AES256_SIV_RAW", zzjf.zzc().zza(64).zza(zzjf.zza.zzc).zza());
        r33.zza(Collections.unmodifiableMap(r02));
        zzou.zza().zza(zzc, zzjf.class);
        zzop.zza().zza(zzd, zzjf.class);
        zznq.zza().zza(zzb, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
    }

    private static void zza(zzjf r32) {
        if (r32.zzb() != 64) goto L6;
        return;
    L6:
        throw new InvalidAlgorithmParameterException(AbstractC0028w.o("invalid key size: ", r32.zzb(), ". Valid keys must have 64 bytes."));
    }
}
