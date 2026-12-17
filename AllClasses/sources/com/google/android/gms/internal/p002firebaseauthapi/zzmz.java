package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

/* loaded from: classes.dex */
public final class zzmz {
    public static zzba zza(String r22) {
        return new zznc(r22, zza());
    }

    public static boolean zzb(String r12) {
        return zza().containsAlias(r12);
    }

    private static KeyStore zza() {
        KeyStore r02 = KeyStore.getInstance("AndroidKeyStore");     // Catch: IOException -> L4
        r02.load(null);     // Catch: IOException -> L4
        return r02;
    L4:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }
}
