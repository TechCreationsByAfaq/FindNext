package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import java.security.Security;

/* loaded from: classes.dex */
public final class zznh {
    private static final String[] zza = null;

    static {
        zza = new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
    }

    public static Provider zza() {
        String[] r02 = zza;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        Provider r32 = Security.getProvider(r02[r22]);
        if (r32 != null) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L8:
        return null;
    }

    public static Provider zzb() {
        return (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", new Class[0]).invoke(null, new Object[0]);
    L5:
        return null;
    }
}
