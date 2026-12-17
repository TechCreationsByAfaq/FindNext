package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* loaded from: classes.dex */
public final class zzmv implements zzmt {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private final Provider zzc;

    static {
        zza = new byte[]{48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};
        zzb = new byte[]{48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};
    }

    private zzmv(Provider r12) {
        this.zzc = r12;
    }

    public static zzmt zzb() {
        Provider r02 = zznh.zza();
        if (r02 == null) goto L7;
        KeyFactory.getInstance("XDH", r02);
        KeyAgreement.getInstance("XDH", r02);
        zzmv r12 = new zzmv(r02);
        r12.zza();
        return r12;
    L7:
        throw new GeneralSecurityException("Conscrypt is not available.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmt
    public final zzms zza() {
        KeyPairGenerator r02 = KeyPairGenerator.getInstance("XDH", this.zzc);
        r02.initialize(255);
        KeyPair r03 = r02.generateKeyPair();
        byte[] r12 = r03.getPrivate().getEncoded();
        int r22 = r12.length;
        byte[] r32 = zza;
        if (r22 != (r32.length + 32)) goto L19;
        if (zzqn.zza(r32, r12) == false) goto L17;
        byte[] r13 = Arrays.copyOfRange(r12, r32.length, r12.length);
        byte[] r04 = r03.getPublic().getEncoded();
        int r23 = r04.length;
        byte[] r33 = zzb;
        if (r23 != (r33.length + 32)) goto L15;
        if (zzqn.zza(r33, r04) == false) goto L13;
        return new zzms(r13, Arrays.copyOfRange(r04, r33.length, r04.length));
    L13:
        throw new GeneralSecurityException("Invalid encoded public key prefix");
    L15:
        throw new GeneralSecurityException("Invalid encoded public key length");
    L17:
        throw new GeneralSecurityException("Invalid encoded private key prefix");
    L19:
        throw new GeneralSecurityException("Invalid encoded private key length");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmt
    public final byte[] zza(byte[] r10, byte[] r11) {
        KeyFactory r32 = KeyFactory.getInstance("XDH", this.zzc);
        if (r10.length != 32) goto L11;
        PrivateKey r102 = r32.generatePrivate(new PKCS8EncodedKeySpec(zzyz.zza(new byte[][]{zza, r10})));
        if (r11.length != 32) goto L9;
        PublicKey r112 = r32.generatePublic(new X509EncodedKeySpec(zzyz.zza(new byte[][]{zzb, r11})));
        KeyAgreement r02 = KeyAgreement.getInstance("XDH", this.zzc);
        r02.init(r102);
        r02.doPhase(r112, true);
        return r02.generateSecret();
    L9:
        throw new InvalidKeyException("Invalid X25519 public key");
    L11:
        throw new InvalidKeyException("Invalid X25519 private key");
    }
}
