package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzla implements zzbd {
    private final zzpl<zzlb> zza;
    private final zzoo zzb;

    public zzla(zzpl<zzlb> r12, zzoo r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] r7, byte[] r8) {
        Iterator<zzlb> r02 = this.zza.zza(r7).iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        zzlb r12 = r02.next();
        byte[] r22 = r12.zza.zza(r7, r8);     // Catch: GeneralSecurityException -> L10
        this.zzb.zza(r12.zzb, r7.length);     // Catch: GeneralSecurityException -> L10
        return r22;
    L8:
        this.zzb.zza();
        throw new GeneralSecurityException("decryption failed");
    }
}
