package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzlm implements zzlr {
    private final zzdi zza;
    private final int zzb;

    public zzlm(zzdi r22) {
        this.zza = r22;
        int r02 = r22.zzb();
        this.zzb = r22.zzc() + r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final byte[] zza(byte[] r42, byte[] r52, int r6) {
        if (r52.length < r6) goto L7;
        byte[] r53 = Arrays.copyOfRange(r52, r6, r52.length);
        byte[] r62 = Arrays.copyOf(r42, this.zza.zzb());
        int r02 = this.zza.zzb();
        int r12 = this.zza.zzb();
        byte[] r43 = Arrays.copyOfRange(r42, r02, this.zza.zzc() + r12);
        return zzzk.zza(zzdd.zze().zza(this.zza).zza(zzaal.zza(r62, zzbf.zza())).zzb(zzaal.zza(r43, zzbf.zza())).zza()).zza(r53, zzln.zza());
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
