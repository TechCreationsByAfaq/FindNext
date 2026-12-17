package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* loaded from: classes.dex */
public final class zzsh implements zzqw {
    private static final zziv.zza zza = null;

    static {
        zza = zziv.zza.zza;
    }

    private zzsh(zzqp r12) {
    }

    public static zzqw zza(zzqp r12) {
        if (zza.zza() == false) goto L11;
        Provider r02 = zznh.zza();
        if (r02 == null) goto L9;
        return zzse.zza(r12, r02);
    L9:
        return new zzsh(r12);
    L11:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
    }
}
