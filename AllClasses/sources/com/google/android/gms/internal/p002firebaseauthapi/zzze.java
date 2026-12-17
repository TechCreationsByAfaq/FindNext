package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkb;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

/* loaded from: classes.dex */
public final class zzze implements zzbg {
    static final zznl<zzzi, zzkb.zzc> zza = null;
    static final zznl<zzzh, zzkb.zze> zzb = null;

    static {
        zza = zznl.zza().zza(zzzi.zza, zzkb.zzc.zza).zza(zzzi.zzb, zzkb.zzc.zzb).zza(zzzi.zzc, zzkb.zzc.zzc).zza();
        zzb = zznl.zza().zza(zzzh.zza, zzkb.zze.zzb).zza(zzzh.zzb, zzkb.zze.zza).zza(zzzh.zzc, zzkb.zze.zzc).zza();
    }

    private zzze(ECPublicKey r12, byte[] r22, String r32, zzzh r42, zzlr r52, byte[] r6) {
        zznj.zza(r12.getW(), r12.getParams().getCurve());
        new zzzg(r12);
    }

    public static zzbg zza(zzkh r8) {
        zzzi r02 = (zzzi) zza.zza(((zzkb) ((zzlg) r8.zza())).zzd());
        byte[] r12 = r8.zzf().getAffineX().toByteArray();
        byte[] r22 = r8.zzf().getAffineY().toByteArray();
        ECParameterSpec r03 = zzzf.zza(r02);
        ECPoint r23 = new ECPoint(new BigInteger(1, r12), new BigInteger(1, r22));
        zznj.zza(r23, r03.getCurve());
        ECPublicKeySpec r13 = new ECPublicKeySpec(r23, r03);
        ECPublicKey r24 = (ECPublicKey) zzzj.zze.zza("EC").generatePublic(r13);
        byte[] r04 = new byte[0];
        if (((zzkb) ((zzlg) r8.zza())).zzh() == null) goto L6;
        r04 = ((zzkb) ((zzlg) r8.zza())).zzh().zzb();
    L6:
        return new zzze(r24, r04, zza(((zzkb) ((zzlg) r8.zza())).zze()), (zzzh) zzb.zza(((zzkb) ((zzlg) r8.zza())).zzf()), zzln.zza((zzkb) ((zzlg) r8.zza())), r8.zzd().zzb());
    }

    public static final String zza(zzkb.zzb r22) {
        if (r22.equals(zzkb.zzb.zza) == false) goto L7;
        return "HmacSha1";
    L7:
        if (r22.equals(zzkb.zzb.zzb) == false) goto L11;
        return "HmacSha224";
    L11:
        if (r22.equals(zzkb.zzb.zzc) == false) goto L15;
        return "HmacSha256";
    L15:
        if (r22.equals(zzkb.zzb.zzd) == false) goto L19;
        return "HmacSha384";
    L19:
        if (r22.equals(zzkb.zzb.zze) == false) goto L23;
        return "HmacSha512";
    L23:
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: ".concat(String.valueOf(r22)));
    }
}
