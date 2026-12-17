package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzsg implements zzqw {
    private static final zziv.zza zza = null;

    static {
        zza = zziv.zza.zzb;
    }

    public zzsg(zzra r22) {
        if (zza.zza() == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
