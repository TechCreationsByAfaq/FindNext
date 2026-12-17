package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* loaded from: classes.dex */
public final class zznj {
    public static final ECParameterSpec zza = null;
    public static final ECParameterSpec zzb = null;
    public static final ECParameterSpec zzc = null;
    private static final BigInteger zzd = null;
    private static final BigInteger zze = null;
    private static final BigInteger zzf = null;
    private static final BigInteger zzg = null;

    static {
        zza = zza("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5");
        zzb = zza("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f");
        zzc = zza("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650");
        zzd = BigInteger.valueOf(2);
        zze = BigInteger.valueOf(3);
        zzf = BigInteger.valueOf(4);
        zzg = BigInteger.valueOf(8);
    }

    private static zzni zza(zzni r9, zzni r10, BigInteger r11, BigInteger r12) {
        if (r9.zza() == false) goto L6;
        return r10;
    L6:
        if (r10.zza() == false) goto L8;
        return r9;
    L8:
        BigInteger r02 = r9.zzd;
        BigInteger r03 = r02.multiply(r02).mod(r12);
        BigInteger r13 = r10.zzd;
        BigInteger r14 = r13.multiply(r13).mod(r12);
        BigInteger r22 = r9.zzb.multiply(r14).mod(r12);
        BigInteger r32 = r10.zzb.multiply(r03).mod(r12);
        BigInteger r42 = r9.zzc.multiply(r10.zzd).mod(r12).multiply(r14).mod(r12);
        BigInteger r52 = r10.zzc.multiply(r9.zzd).mod(r12).multiply(r03).mod(r12);
        if (r22.equals(r32) == true) goto L11;
        BigInteger r112 = r32.subtract(r22).mod(r12);
        BigInteger r33 = r112.multiply(zzf).multiply(r112).mod(r12);
        BigInteger r6 = r112.multiply(r33).mod(r12);
        BigInteger r53 = r52.subtract(r42);
        BigInteger r7 = zzd;
        BigInteger r54 = r53.multiply(r7).mod(r12);
        BigInteger r23 = r22.multiply(r33).mod(r12);
        BigInteger r34 = r54.multiply(r54).mod(r12).subtract(r6).subtract(r23.multiply(r7)).mod(r12);
        BigInteger r24 = r54.multiply(r23.subtract(r34)).subtract(r42.multiply(r7).multiply(r6)).mod(r12);
        BigInteger r92 = r9.zzd.add(r10.zzd);
        return new zzni(r34, r24, r92.multiply(r92).mod(r12).subtract(r03).subtract(r14).multiply(r112).mod(r12));
    L11:
        if (r42.equals(r52) == true) goto L15;
        return zzni.zza;
    L15:
        return zza(r9, r11, r12);
    }

    private static zzni zza(zzni r7, BigInteger r8, BigInteger r9) {
        if (r7.zzc.equals(BigInteger.ZERO) == true) goto L5;
        BigInteger r02 = r7.zzb;
        BigInteger r03 = r02.multiply(r02).mod(r9);
        BigInteger r12 = r7.zzc;
        BigInteger r13 = r12.multiply(r12).mod(r9);
        BigInteger r22 = r13.multiply(r13).mod(r9);
        BigInteger r32 = r7.zzd;
        BigInteger r33 = r32.multiply(r32).mod(r9);
        BigInteger r42 = r7.zzb.add(r13);
        BigInteger r43 = r42.multiply(r42).mod(r9).subtract(r03).subtract(r22);
        BigInteger r52 = zzd;
        BigInteger r44 = r43.multiply(r52);
        BigInteger r82 = r03.multiply(zze).add(r8.multiply(r33).multiply(r33).mod(r9));
        BigInteger r04 = r82.multiply(r82).mod(r9).subtract(r44.multiply(r52)).mod(r9);
        BigInteger r83 = r82.multiply(r44.subtract(r04)).mod(r9).subtract(r22.multiply(zzg)).mod(r9);
        BigInteger r72 = r7.zzc.add(r7.zzd);
        return new zzni(r04, r83, r72.multiply(r72).mod(r9).subtract(r13).subtract(r33).mod(r9));
    L5:
        return zzni.zza;
    }

    private static zzni zza(ECPoint r52, BigInteger r6) {
        if (r52.equals(ECPoint.POINT_INFINITY) == true) goto L5;
        BigInteger r02 = new BigInteger(1, zzqd.zza((r6.bitLength() + 8) / 8)).mod(r6);
        BigInteger r12 = r02.multiply(r02).mod(r6);
        BigInteger r22 = r12.multiply(r02).mod(r6);
        return new zzni(r52.getAffineX().multiply(r12).mod(r6), r52.getAffineY().multiply(r22).mod(r6), r02);
    L5:
        return zzni.zza;
    }

    public static BigInteger zza(EllipticCurve r12) {
        ECField r13 = r12.getField();
        if ((r13 instanceof ECFieldFp) == false) goto L7;
        return ((ECFieldFp) r13).getP();
    L7:
        throw new GeneralSecurityException("Only curves over prime order fields are supported");
    }

    private static ECParameterSpec zza(String r32, String r42, String r52, String r6, String r7) {
        BigInteger r02 = new BigInteger(r32);
        BigInteger r33 = new BigInteger(r42);
        BigInteger r43 = r02.subtract(new BigInteger("3"));
        BigInteger r12 = new BigInteger(r52, 16);
        BigInteger r53 = new BigInteger(r6, 16);
        BigInteger r62 = new BigInteger(r7, 16);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(r02), r43, r12), new ECPoint(r53, r62), r33, 1);
    }

    public static ECPoint zza(BigInteger r6, ECParameterSpec r7) {
        if (zza(r7, zza) == true) goto L12;
        if (zza(r7, zzb) == true) goto L12;
        if (zza(r7, zzc) == true) goto L12;
        throw new GeneralSecurityException("spec must be NIST P256, P384 or P521");
    L12:
        if (r6.signum() != 1) goto L31;
        if (r6.compareTo(r7.getOrder()) >= 0) goto L29;
        EllipticCurve r02 = r7.getCurve();
        ECPoint r12 = r7.getGenerator();
        zza(r12, r02);
        BigInteger r72 = r7.getCurve().getA();
        BigInteger r22 = zza(r02);
        zzni r32 = zza(ECPoint.POINT_INFINITY, r22);
        zzni r13 = zza(r12, r22);
        int r42 = r6.bitLength();
    L16:
        if (r42 < 0) goto L23;
        if (r6.testBit(r42) == false) goto L20;
        r32 = zza(r32, r13, r72, r22);
        r13 = zza(r13, r72, r22);
    L21:
        r42 = r42 - 1;
        goto L16
    L20:
        r13 = zza(r32, r13, r72, r22);
        r32 = zza(r32, r72, r22);
        goto L21
    L23:
        if (r32.zza() == false) goto L25;
        ECPoint r62 = ECPoint.POINT_INFINITY;
    L26:
        zza(r62, r02);
        return r62;
    L25:
        BigInteger r63 = r32.zzd.modInverse(r22);
        BigInteger r73 = r63.multiply(r63).mod(r22);
        r62 = new ECPoint(r32.zzb.multiply(r73).mod(r22), r32.zzc.multiply(r73).mod(r22).multiply(r63).mod(r22));
        goto L26
    L29:
        throw new GeneralSecurityException("k must be smaller than the order of the generator");
    L31:
        throw new GeneralSecurityException("k must be positive");
    }

    public static void zza(ECPoint r42, EllipticCurve r52) {
        BigInteger r02 = zza(r52);
        BigInteger r12 = r42.getAffineX();
        BigInteger r43 = r42.getAffineY();
        if (r12 == null) goto L23;
        if (r43 == null) goto L23;
        if (r12.signum() == (-1)) goto L21;
        if (r12.compareTo(r02) >= 0) goto L21;
        if (r43.signum() == (-1)) goto L19;
        if (r43.compareTo(r02) >= 0) goto L19;
        if (r43.multiply(r43).mod(r02).equals(r12.multiply(r12).add(r52.getA()).multiply(r12).add(r52.getB()).mod(r02)) == false) goto L17;
        return;
    L17:
        throw new GeneralSecurityException("Point is not on curve");
    L19:
        throw new GeneralSecurityException("y is out of range");
    L21:
        throw new GeneralSecurityException("x is out of range");
    L23:
        throw new GeneralSecurityException("point is at infinity");
    }

    public static boolean zza(ECParameterSpec r22, ECParameterSpec r32) {
        if (r22.getCurve().equals(r32.getCurve()) == true) goto L5;
        return false;
    L5:
        if (r22.getGenerator().equals(r32.getGenerator()) == true) goto L7;
        return false;
    L7:
        if (r22.getOrder().equals(r32.getOrder()) == true) goto L9;
        return false;
    L9:
        if (r22.getCofactor() != r32.getCofactor()) goto L16;
        return true;
    L16:
        return false;
    }
}
