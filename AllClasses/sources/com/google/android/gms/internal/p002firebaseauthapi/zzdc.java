package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzdc implements zzba {
    private final zzcz zza;
    private final zzpl<zzcz> zzb;
    private final zzoo zzc;
    private final zzoo zzd;

    public /* synthetic */ zzdc(zzcz r12, zzpl r22, zzoo r32, zzoo r42, zzdb r52) {
        this(r12, r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r7, byte[] r8) {
        Iterator<zzcz> r02 = this.zzb.zza(r7).iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        zzcz r12 = r02.next();
        byte[] r22 = r12.zza.zza(r7, r8);     // Catch: GeneralSecurityException -> L10
        this.zzd.zza(r12.zzb, r7.length);     // Catch: GeneralSecurityException -> L10
        return r22;
    L8:
        this.zzd.zza();
        throw new GeneralSecurityException("decryption failed");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r52, byte[] r6) {
        byte[] r62 = this.zza.zza.zzb(r52, r6);     // Catch: GeneralSecurityException -> L4
        this.zzc.zza(this.zza.zzb, r52.length);     // Catch: GeneralSecurityException -> L4
        return r62;
    L4:
        e = move-exception;
        this.zzc.zza();
        throw e;
    }

    private zzdc(zzcz r12, zzpl<zzcz> r22, zzoo r32, zzoo r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
