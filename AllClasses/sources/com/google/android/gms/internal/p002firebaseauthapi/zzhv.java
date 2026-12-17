package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzhv {
    private static final zziv.zza zza = null;
    private final SecretKey zzb;

    static {
        zza = zziv.zza.zza;
    }

    private zzhv(byte[] r32) {
        if (zza.zza() == false) goto L15;
        if (zza() == false) goto L13;
        if (r32.length != 32) goto L11;
        this.zzb = new SecretKeySpec(r32, "ChaCha20");
        return;
    L11:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L13:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    L15:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static zzhv zza(byte[] r12) {
        return new zzhv(r12);
    }

    public static boolean zza() {
        if (zzhh.zza() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final byte[] zza(byte[] r42, byte[] r52, int r6, byte[] r7) {
        if (r52 == null) goto L19;
        if (r42.length != 12) goto L17;
        if (r52.length < (r6 + 16)) goto L15;
        IvParameterSpec r02 = new IvParameterSpec(r42);
        Cipher r43 = zzhh.zza();
        r43.init(2, this.zzb, r02);
        if (r7 == null) goto L13;
        if (r7.length == 0) goto L13;
        r43.updateAAD(r7);
    L13:
        return r43.doFinal(r52, r6, r52.length - r6);
    L15:
        throw new GeneralSecurityException("ciphertext too short");
    L17:
        throw new GeneralSecurityException("nonce length must be 12 bytes.");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
