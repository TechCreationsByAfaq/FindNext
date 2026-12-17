package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* loaded from: classes.dex */
final class zznc implements zzba {
    private final SecretKey zza;

    public zznc(String r22, KeyStore r32) {
        SecretKey r33 = (SecretKey) r32.getKey(r22, null);
        this.zza = r33;
        if (r33 == null) goto L6;
        return;
    L6:
        throw new InvalidKeyException(f.r("Keystore cannot load the key with ID: ", r22));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        if (r6.length < 28) goto L7;
        GCMParameterSpec r02 = new GCMParameterSpec(128, r6, 0, 12);
        Cipher r12 = Cipher.getInstance("AES/GCM/NoPadding");
        r12.init(2, this.zza, r02);
        r12.updateAAD(r7);
        return r12.doFinal(r6, 12, r6.length - 12);
    L7:
        throw new BadPaddingException("ciphertext too short");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r9, byte[] r10) {
        if (r9.length > 2147483619) goto L15;
        byte[] r02 = new byte[r9.length + 28];
        Cipher r7 = Cipher.getInstance("AES/GCM/NoPadding");
        r7.init(1, this.zza);
        r7.updateAAD(r10);
        if (r7.doFinal(r9, 0, r9.length, r02, 12) != (r9.length + 16)) goto L13;
        byte[] r92 = r7.getIV();
        if (r92.length != 12) goto L11;
        System.arraycopy(r92, 0, r02, 0, 12);
        return r02;
    L11:
        throw new GeneralSecurityException("IV has unexpected length");
    L13:
        throw new GeneralSecurityException("encryption failed: bytesWritten is wrong");
    L15:
        throw new GeneralSecurityException("plaintext too long");
    }
}
