package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzse implements zzqw {
    private static final zziv.zza zza = null;

    static {
        zza = zziv.zza.zza;
    }

    private zzse(zzqp r22, Provider r32) {
        if (r32 == null) goto L15;
        if (zza.zza() == false) goto L13;
        Mac.getInstance("AESCMAC", r32);     // Catch: NoSuchAlgorithmException -> L9
        r22.zze().zzb();
        new SecretKeySpec(r22.zzf().zza(zzbf.zza()), "AES");
        return;
    L9:
        e = move-exception;
        throw new GeneralSecurityException("AES-CMAC not available.", e);
    L13:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
    L15:
        throw new IllegalArgumentException("conscrypt is null");
    }

    public static zzqw zza(zzqp r12, Provider r22) {
        return new zzse(r12, r22);
    }
}
