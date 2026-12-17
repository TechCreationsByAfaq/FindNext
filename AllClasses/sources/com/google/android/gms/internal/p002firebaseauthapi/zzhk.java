package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzhk extends ThreadLocal<Cipher> {
    public zzhk() {
    }

    private static Cipher zza() {
        Cipher r12 = zzzj.zza.zza("ChaCha20-Poly1305");     // Catch: GeneralSecurityException -> L7
        if (zzhh.zza(r12) == true) goto L6;
        return null;
    L6:
        return r12;
    L7:
        return null;
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
