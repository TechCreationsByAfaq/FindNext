package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkb;
import com.google.android.gms.internal.p002firebaseauthapi.zzvn;
import com.google.android.gms.internal.p002firebaseauthapi.zzvt;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* loaded from: classes.dex */
public final class zzlq {
    private static final zzaaj zza = null;
    private static final zzaaj zzb = null;
    private static final zzph<zzkb, zzqe> zzc = null;
    private static final zzpd<zzqe> zzd = null;
    private static final zznx<zzkh, zzqb> zze = null;
    private static final zznt<zzqb> zzf = null;
    private static final zznx<zzke, zzqb> zzg = null;
    private static final zznt<zzqb> zzh = null;
    private static final zznl<zzxz, zzkb.zzd> zzi = null;
    private static final zznl<zzvy, zzkb.zzb> zzj = null;
    private static final zznl<zzvw, zzkb.zzc> zzk = null;
    private static final zznl<zzvb, zzkb.zze> zzl = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zza = r02;
        zzaaj r12 = zzqn.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
        zzb = r12;
        zzc = zzph.zza(new zzlt(), zzkb.class, zzqe.class);
        zzd = zzpd.zza(new zzls(), r02, zzqe.class);
        zze = zznx.zza(new zzlv(), zzkh.class, zzqb.class);
        zzf = zznt.zza(new zzlu(), r12, zzqb.class);
        zzg = zznx.zza(new zzlx(), zzke.class, zzqb.class);
        zzh = zznt.zza(new zzlw(), r02, zzqb.class);
        zznk r03 = zznl.zza().zza(zzxz.zzd, zzkb.zzd.zzc).zza(zzxz.zzb, zzkb.zzd.zza);
        zzxz r13 = zzxz.zzc;
        zzkb.zzd r22 = zzkb.zzd.zzb;
        zzi = r03.zza(r13, r22).zza(zzxz.zze, r22).zza();
        zzj = zznl.zza().zza(zzvy.zza, zzkb.zzb.zza).zza(zzvy.zze, zzkb.zzb.zzb).zza(zzvy.zzc, zzkb.zzb.zzc).zza(zzvy.zzb, zzkb.zzb.zzd).zza(zzvy.zzd, zzkb.zzb.zze).zza();
        zzk = zznl.zza().zza(zzvw.zza, zzkb.zzc.zza).zza(zzvw.zzb, zzkb.zzc.zzb).zza(zzvw.zzc, zzkb.zzc.zzc).zza(zzvw.zzd, zzkb.zzc.zzd).zza();
        zzl = zznl.zza().zza(zzvb.zza, zzkb.zze.zzb).zza(zzvb.zzb, zzkb.zze.zza).zza(zzvb.zzc, zzkb.zze.zzc).zza();
    }

    public static /* synthetic */ zzkb zza(zzqe r02) {
        return zzb(r02);
    }

    public static /* synthetic */ zzkh zzb(zzqb r02, zzch r12) {
        return zzd(r02, r12);
    }

    private static zzke zzc(zzqb r52, zzch r6) {
        if (r52.zzf().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") == false) goto L22;
        zzvn r02 = zzvn.zza(r52.zzd(), zzaku.zza());     // Catch: Throwable -> L19
        if (r02.zza() != 0) goto L18;
        zzvq r12 = r02.zzd();     // Catch: Throwable -> L19 Throwable -> L19
        if (r12.zza() != 0) goto L16;
        zzkb r22 = zza(r52.zzb(), r12.zzb());     // Catch: Throwable -> L19 Throwable -> L19
        if (r22.zzd().equals(zzkb.zzc.zzd) == false) goto L14;
        return zzke.zza(zzkh.zza(r22, zzaaj.zza(r12.zzf().zzd()), r52.zze()), zzaal.zza(r02.zze().zzd(), zzch.zza(r6)));
    L14:
        return zzke.zza(zzkh.zza(r22, new ECPoint(zzne.zza(r12.zzf().zzd()), zzne.zza(r12.zzg().zzd())), r52.zze()), zzaam.zza(zzne.zza(r02.zze().zzd()), zzch.zza(r6)));
    L16:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L19 Throwable -> L19
    L18:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L19 Throwable -> L19
    L20:
        throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
    L22:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ", r52.zzf()));
    }

    private static zzkh zzd(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey") == false) goto L21;
        zzvq r43 = zzvq.zza(r32.zzd(), zzaku.zza());     // Catch: Throwable -> L18
        if (r43.zza() != 0) goto L17;
        zzkb r02 = zza(r32.zzb(), r43.zzb());     // Catch: Throwable -> L18
        if (r02.zzd().equals(zzkb.zzc.zzd) == false) goto L15;
        if (r43.zzg().zzb() != 0) goto L13;
        return zzkh.zza(r02, zzaaj.zza(r43.zzf().zzd()), r32.zze());
    L13:
        throw new GeneralSecurityException("Y must be empty for X25519 points");     // Catch: Throwable -> L18
    L15:
        return zzkh.zza(r02, new ECPoint(zzne.zza(r43.zzf().zzd()), zzne.zza(r43.zzg().zzd())), r32.zze());
    L17:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L18
    L19:
        throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
    L21:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ", r32.zzf()));
    }

    public static /* synthetic */ zzke zza(zzqb r02, zzch r12) {
        return zzc(r02, r12);
    }

    private static zzkb zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") == false) goto L11;
        zzvh r02 = zzvh.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L7
        return zza(r22.zza().zzd(), r02.zzc());
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to EciesProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    private static int zza(zzkb.zzc r22) {
        if (zzkb.zzc.zza.equals(r22) == false) goto L7;
        return 33;
    L7:
        if (zzkb.zzc.zzb.equals(r22) == false) goto L11;
        return 49;
    L11:
        if (zzkb.zzc.zzc.equals(r22) == false) goto L15;
        return 67;
    L15:
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(r22)));
    }

    private static zzkb zza(zzxz r32, zzvk r42) {
        zzxb r02 = (zzxb) ((zzalf) zzxb.zza().zza(r42.zzb().zzd().zzf()).zza(zzxz.zzd).zza(r42.zzb().zzd().zze()).zze());
        zzkb.zza r33 = zzkb.zzc().zza(zzi.zza(r32)).zza(zzk.zza(r42.zzf().zzd())).zza(zzj.zza(r42.zzf().zze())).zza(zzcj.zza(r02.zzk())).zza(zzaaj.zza(r42.zzf().zzf().zzd()));
        if (r42.zzf().zzd().equals(zzvw.zzd) == true) goto L6;
        r33.zza(zzl.zza(r42.zza()));
    L8:
        return r33.zza();
    L6:
        if (r42.zza().equals(zzvb.zzb) == true) goto L8;
        throw new GeneralSecurityException("For CURVE25519 EcPointFormat must be compressed");
    }

    private static zzvk zzb(zzkb r52) {
        zzvt.zza r02 = zzvt.zza().zza((zzvw) zzk.zza(r52.zzd())).zza((zzvy) zzj.zza(r52.zze()));
        if (r52.zzh() != null) goto L5;
    L7:
        zzvt r03 = (zzvt) ((zzalf) r02.zze());
        zzxb r12 = zzxb.zza(zzcj.zza(r52.zzb()), zzaku.zza());     // Catch: zzall -> L14
        zzve r13 = (zzve) ((zzalf) zzve.zza().zza((zzxb) ((zzalf) zzxb.zza().zza(r12.zzf()).zza(zzxz.zzb).zza(r12.zze()).zze())).zze());     // Catch: zzall -> L14
        zzkb.zze r53 = r52.zzf();
        if (r53 != null) goto L13;
        r53 = zzkb.zze.zza;
    L13:
        return (zzvk) ((zzalf) zzvk.zzc().zza(r03).zza(r13).zza((zzvb) zzl.zza(r53)).zze());
    L14:
        e = move-exception;
        throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
    L5:
        if (r52.zzh().zza() <= 0) goto L7;
        r02.zza(zzajv.zza(r52.zzh().zzb()));
        goto L7
    }

    public static /* synthetic */ zzqb zza(zzke r32, zzch r42) {
        zzvn.zza r02 = zzvn.zzb().zza(0).zza(zza((zzkh) ((zzli) r32.zzc())));
        if (((zzkb) ((zzlg) r32.zza())).zzd().equals(zzkb.zzc.zzd) == false) goto L5;
        r02.zza(zzajv.zza(r32.zzg().zza(zzch.zza(r42))));
    L7:
        return zzqb.zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((zzvn) ((zzalf) r02.zze())).zzj(), zzwx.zzb.zzc, (zzxz) zzi.zza(((zzkb) ((zzlg) r32.zza())).zzg()), r32.zzb());
    L5:
        int r12 = zza(((zzkb) ((zzlg) r32.zza())).zzd());
        r02.zza(zzajv.zza(zzne.zza(r32.zzf().zza(zzch.zza(r42)), r12)));
        goto L7
    }

    public static /* synthetic */ zzqb zza(zzkh r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zza(r32).zzj(), zzwx.zzb.zzd, (zzxz) zzi.zza(((zzkb) ((zzlg) r32.zza())).zzg()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzkb r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zza(((zzvh) ((zzalf) zzvh.zza().zza(zzb(r32)).zze())).zzj()).zza((zzxz) zzi.zza(r32.zzg())).zze()));
    }

    private static zzvq zza(zzkh r42) {
        if (((zzkb) ((zzlg) r42.zza())).zzd().equals(zzkb.zzc.zzd) == true) goto L5;
        int r02 = zza(((zzkb) ((zzlg) r42.zza())).zzd());
        ECPoint r22 = r42.zzf();
        if (r22 == null) goto L11;
        return (zzvq) ((zzalf) zzvq.zzc().zza(0).zza(zzb((zzkb) ((zzlg) r42.zza()))).zza(zzajv.zza(zzne.zza(r22.getAffineX(), r02))).zzb(zzajv.zza(zzne.zza(r22.getAffineY(), r02))).zze());
    L11:
        throw new GeneralSecurityException("NistCurvePoint was null for NIST curve");
    L5:
        return (zzvq) ((zzalf) zzvq.zzc().zza(0).zza(zzb((zzkb) ((zzlg) r42.zza()))).zza(zzajv.zza(r42.zze().zzb())).zzb(zzajv.zza).zze());
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzc);
        r02.zza(zzd);
        r02.zza(zze);
        r02.zza(zzf);
        r02.zza(zzg);
        r02.zza(zzh);
    }
}
