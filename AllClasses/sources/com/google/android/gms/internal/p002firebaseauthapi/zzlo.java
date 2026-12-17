package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzlo implements zzlr {
    private final zzjf zza;
    private final int zzb;

    public zzlo(zzjf r12) {
        this.zza = r12;
        this.zzb = r12.zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final byte[] zza(byte[] r22, byte[] r32, int r42) {
        if (r32.length < r42) goto L7;
        byte[] r33 = Arrays.copyOfRange(r32, r42, r32.length);
        return zzyx.zza(zzja.zzc().zza(this.zza).zza(zzaal.zza(r22, zzbf.zza())).zza()).zza(r33, zzln.zza());
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
