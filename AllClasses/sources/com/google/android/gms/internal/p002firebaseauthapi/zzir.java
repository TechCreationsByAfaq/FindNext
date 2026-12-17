package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzir extends ThreadLocal<Cipher> {
    public zzir() {
    }

    private static Cipher zza() {
        Cipher r02 = zzzj.zza.zza("AES/GCM-SIV/NoPadding");     // Catch: GeneralSecurityException -> L6
        if (zzgz.zza(r02) == true) goto L11;
        return null;
    L11:
        return r02;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
