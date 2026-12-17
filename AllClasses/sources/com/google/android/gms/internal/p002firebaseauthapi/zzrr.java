package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzrr implements zzcc {
    private final zzro zza;
    private final zzpl<zzro> zzb;
    private final zzoo zzc;
    private final zzoo zzd;

    public /* synthetic */ zzrr(zzro r12, zzpl r22, zzoo r32, zzoo r42, zzrq r52) {
        this(r12, r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final void zza(byte[] r6, byte[] r7) {
        Iterator<zzro> r02 = this.zzb.zza(r6).iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        zzro r12 = r02.next();
        r12.zza.zza(r6, r7);     // Catch: GeneralSecurityException -> L10
        this.zzd.zza(r12.zzb, r7.length);     // Catch: GeneralSecurityException -> L10
        return;
    L8:
        this.zzd.zza();
        throw new GeneralSecurityException("invalid MAC");
    }

    private zzrr(zzro r12, zzpl<zzro> r22, zzoo r32, zzoo r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final byte[] zza(byte[] r6) {
        byte[] r02 = this.zza.zza.zza(r6);     // Catch: GeneralSecurityException -> L4
        this.zzc.zza(this.zza.zzb, r6.length);     // Catch: GeneralSecurityException -> L4
        return r02;
    L4:
        e = move-exception;
        this.zzc.zza();
        throw e;
    }
}
