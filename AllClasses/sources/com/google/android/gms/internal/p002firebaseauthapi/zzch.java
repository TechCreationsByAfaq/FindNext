package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzch {
    private static final zzch zza = null;

    static {
        zza = new zzch();
    }

    private zzch() {
    }

    public static zzch zza() {
        return zza;
    }

    public static zzch zza(zzch r12) {
        if (r12 == null) goto L5;
        return r12;
    L5:
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
