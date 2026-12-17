package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* loaded from: classes.dex */
public final class zzzf {
    public static int zza(EllipticCurve r12) {
        return (zznj.zza(r12).subtract(BigInteger.ONE).bitLength() + 7) / 8;
    }

    private static BigInteger zza(BigInteger r10, boolean r11, EllipticCurve r12) {
        BigInteger r02 = zznj.zza(r12);
        BigInteger r13 = r12.getA();
        BigInteger r102 = r10.multiply(r10).add(r13).multiply(r10).add(r12.getB()).mod(r02);
        if (r02.signum() != 1) goto L53;
        BigInteger r103 = r102.mod(r02);
        BigInteger r122 = BigInteger.ZERO;
        if (r103.equals(r122) == true) goto L49;
        if (r02.testBit(0) == false) goto L13;
        if (r02.testBit(1) == false) goto L13;
        r122 = r103.modPow(r02.add(BigInteger.ONE).shiftRight(2), r02);
    L42:
        if (r122 == null) goto L49;
        if (r122.multiply(r122).mod(r02).compareTo(r103) == 0) goto L49;
        throw new GeneralSecurityException("Could not find a modular square root");
    L13:
        if (r02.testBit(0) == true) goto L15;
    L41:
        r122 = null;
        goto L42
    L15:
        if (r02.testBit(1) == true) goto L41;
        r122 = BigInteger.ONE;
        BigInteger r42 = r02.subtract(r122).shiftRight(1);
        int r52 = 0;
    L17:
        BigInteger r6 = r122.multiply(r122).subtract(r103).mod(r02);
        if (r6.equals(BigInteger.ZERO) == true) goto L49;
        BigInteger r7 = r6.modPow(r42, r02);
        BigInteger r8 = BigInteger.ONE;
        if (r7.add(r8).equals(r02) == true) goto L33;
        if (r7.equals(r8) == false) goto L32;
        r122 = r122.add(r8);
        r52 = r52 + 1;
        if (r52 != 128) goto L17;
        if (r02.isProbablePrime(80) == true) goto L17;
        throw new InvalidAlgorithmParameterException("p is not prime");
    L32:
        throw new InvalidAlgorithmParameterException("p is not prime");
    L33:
        BigInteger r14 = r02.add(r8).shiftRight(1);
        int r43 = r14.bitLength() - 2;
        BigInteger r22 = r122;
    L34:
        if (r43 < 0) goto L40;
        BigInteger r53 = r22.multiply(r8);
        r22 = r22.multiply(r22).add(r8.multiply(r8).mod(r02).multiply(r6)).mod(r02);
        BigInteger r54 = r53.add(r53).mod(r02);
        if (r14.testBit(r43) == false) goto L38;
        BigInteger r72 = r22.multiply(r122).add(r54.multiply(r6)).mod(r02);
        r8 = r122.multiply(r54).add(r22).mod(r02);
        r22 = r72;
    L39:
        r43 = r43 - 1;
        goto L34
    L38:
        r8 = r54;
        goto L39
    L40:
        r122 = r22;
    L49:
        if (r11 != r122.testBit(0)) goto L51;
        return r122;
    L51:
        return r02.subtract(r122).mod(r02);
    L53:
        throw new InvalidAlgorithmParameterException("p must be positive");
    }

    public static KeyPair zza(ECParameterSpec r22) {
        KeyPairGenerator r02 = zzzj.zzd.zza("EC");
        r02.initialize(r22);
        return r02.generateKeyPair();
    }

    public static ECPrivateKey zza(zzzi r12, byte[] r22) {
        ECParameterSpec r13 = zza(r12);
        ECPrivateKeySpec r02 = new ECPrivateKeySpec(zzne.zza(r22), r13);
        return (ECPrivateKey) zzzj.zze.zza("EC").generatePrivate(r02);
    }

    public static ECPublicKey zza(ECParameterSpec r12, zzzh r22, byte[] r32) {
        ECPublicKeySpec r33 = new ECPublicKeySpec(zza(r12.getCurve(), r22, r32), r12);
        return (ECPublicKey) zzzj.zze.zza("EC").generatePublic(r33);
    }

    public static ECParameterSpec zza(zzzi r22) {
        int r02 = r22.ordinal();
        if (r02 == 0) goto L15;
        if (r02 == 1) goto L13;
        if (r02 != 2) goto L11;
        return zznj.zzc;
    L11:
        throw new NoSuchAlgorithmException("curve not implemented:".concat(String.valueOf(r22)));
    L13:
        return zznj.zzb;
    L15:
        return zznj.zza;
    }

    public static ECPoint zza(EllipticCurve r6, zzzh r7, byte[] r8) {
        int r02 = zza(r6);
        int r12 = r7.ordinal();
        boolean r32 = false;
        if (r12 == 0) goto L36;
        if (r12 == 1) goto L15;
        if (r12 != 2) goto L14;
        if (r8.length != (r02 * 2)) goto L12;
        ECPoint r82 = new ECPoint(new BigInteger(1, Arrays.copyOf(r8, r02)), new BigInteger(1, Arrays.copyOfRange(r8, r02, r8.length)));
        zznj.zza(r82, r6);
        return r82;
    L12:
        throw new GeneralSecurityException("invalid point size");
    L14:
        throw new GeneralSecurityException("invalid format:".concat(String.valueOf(r7)));
    L15:
        BigInteger r72 = zznj.zza(r6);
        if (r8.length != (r02 + 1)) goto L34;
        byte r03 = r8[0];
        if (r03 != 2) goto L21;
    L23:
        BigInteger r04 = new BigInteger(1, Arrays.copyOfRange(r8, 1, r8.length));
        if (r04.signum() == (-1)) goto L30;
        if (r04.compareTo(r72) >= 0) goto L30;
        return new ECPoint(r04, zza(r04, r32, r6));
    L30:
        throw new GeneralSecurityException("x is out of range");
    L21:
        if (r03 != 3) goto L32;
        r32 = true;
        goto L23
    L32:
        throw new GeneralSecurityException("invalid format");
    L34:
        throw new GeneralSecurityException("compressed point has wrong length");
    L36:
        if (r8.length != ((r02 * 2) + 1)) goto L44;
        if (r8[0] != 4) goto L42;
        int r05 = r02 + 1;
        ECPoint r83 = new ECPoint(new BigInteger(1, Arrays.copyOfRange(r8, 1, r05)), new BigInteger(1, Arrays.copyOfRange(r8, r05, r8.length)));
        zznj.zza(r83, r6);
        return r83;
    L42:
        throw new GeneralSecurityException("invalid point format");
    L44:
        throw new GeneralSecurityException("invalid point size");
    }

    public static byte[] zza(ECPrivateKey r22, ECPublicKey r32) {
    L10:
        e = move-exception;
        throw new GeneralSecurityException(e);
    L3:
        if (zznj.zza(r32.getParams(), r22.getParams()) == false) goto L7;
        return zza(r22, r32.getW());
    L7:
        throw new GeneralSecurityException("invalid public key spec");     // Catch: NullPointerException -> L8 Throwable -> L10
    }

    private static byte[] zza(ECPrivateKey r42, ECPoint r52) {
        zznj.zza(r52, r42.getParams().getCurve());
        ECPublicKeySpec r12 = new ECPublicKeySpec(r52, r42.getParams());
        PublicKey r53 = zzzj.zze.zza("EC").generatePublic(r12);
        KeyAgreement r02 = zzzj.zzc.zza("ECDH");
        r02.init(r42);
        r02.doPhase(r53, true);     // Catch: IllegalStateException -> L9
        byte[] r54 = r02.generateSecret();     // Catch: IllegalStateException -> L9
        EllipticCurve r43 = r42.getParams().getCurve();     // Catch: IllegalStateException -> L9
        BigInteger r03 = new BigInteger(1, r54);     // Catch: IllegalStateException -> L9
        if (r03.signum() == (-1)) goto L12;
        if (r03.compareTo(zznj.zza(r43)) >= 0) goto L12;
        zza(r03, true, r43);     // Catch: IllegalStateException -> L9
        return r54;
    L12:
        throw new GeneralSecurityException("shared secret is out of range");     // Catch: IllegalStateException -> L9
    L9:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }
}
