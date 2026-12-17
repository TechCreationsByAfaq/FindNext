package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzjn implements zzbe {
    private final zzpl<zzjo> zza;
    private final zzoo zzb;

    public zzjn(zzjo r12, zzpl<zzjo> r22, zzoo r32, zzoo r42) {
        this.zza = r22;
        this.zzb = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] r7, byte[] r8) {
        Iterator<zzjo> r02 = this.zza.zza(r7).iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        zzjo r12 = r02.next();
        byte[] r22 = r12.zza.zza(r7, r8);     // Catch: GeneralSecurityException -> L10
        this.zzb.zza(r12.zzb, r7.length);     // Catch: GeneralSecurityException -> L10
        return r22;
    L8:
        this.zzb.zza();
        throw new GeneralSecurityException("decryption failed");
    }
}
