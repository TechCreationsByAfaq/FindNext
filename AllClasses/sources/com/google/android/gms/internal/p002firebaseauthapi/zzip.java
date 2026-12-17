package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class zzip implements zzba {
    private static final ThreadLocal<Cipher> zza = null;

    static {
        zza = new zzir();
    }

    public static /* synthetic */ Cipher zza() {
        return zzb();
    }

    private static Cipher zzb() {
        Cipher r02 = zza.get();     // Catch: IllegalStateException -> L7
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");     // Catch: IllegalStateException -> L7
    L7:
        e = move-exception;
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e);
    }

    public static zzba zza(zzdz r12) {
        return zzgz.zza(r12, new zzis());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r12, byte[] r22) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r12, byte[] r22) {
        throw new NoSuchMethodError();
    }
}
