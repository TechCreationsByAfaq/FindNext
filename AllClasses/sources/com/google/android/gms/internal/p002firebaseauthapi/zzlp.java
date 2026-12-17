package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdx;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: classes.dex */
final class zzlp implements zzlr {
    private final int zza;

    public zzlp(zzdx r32) {
        if (r32.zzb() != 12) goto L15;
        if (r32.zzd() != 16) goto L13;
        if (r32.zzf() != zzdx.zza.zzc) goto L11;
        this.zza = r32.zzc();
        return;
    L11:
        throw new GeneralSecurityException("invalid variant");
    L13:
        throw new GeneralSecurityException("invalid tag size");
    L15:
        throw new GeneralSecurityException("invalid IV size");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlr
    public final byte[] zza(byte[] r6, byte[] r7, int r8) {
        if (r7.length < r8) goto L15;
        if (r6.length != this.zza) goto L13;
        SecretKey r62 = zzgr.zzb(r6);
        int r22 = r8 + 12;
        if (r7.length < (r8 + 28)) goto L11;
        AlgorithmParameterSpec r12 = zzgr.zza(r7, r8, 12);
        Cipher r32 = zzgr.zza();
        r32.init(2, r62, r12);
        return r32.doFinal(r7, r22, (r7.length - r8) - 12);
    L11:
        throw new GeneralSecurityException("ciphertext too short");
    L13:
        throw new GeneralSecurityException("invalid key size");
    L15:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
