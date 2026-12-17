package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzkl {
    private static final zzaaj zza = null;
    private static final zzaaj zzb = null;
    private static final zzph<zzkg, zzqe> zzc = null;
    private static final zzpd<zzqe> zzd = null;
    private static final zznx<zzkq, zzqb> zze = null;
    private static final zznt<zzqb> zzf = null;
    private static final zznx<zzki, zzqb> zzg = null;
    private static final zznt<zzqb> zzh = null;
    private static final zznl<zzxz, zzkg.zze> zzi = null;
    private static final zznl<zzwm, zzkg.zzf> zzj = null;
    private static final zznl<zzwj, zzkg.zzc> zzk = null;
    private static final zznl<zzwk, zzkg.zzb> zzl = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.HpkePrivateKey");
        zza = r02;
        zzaaj r12 = zzqn.zzb("type.googleapis.com/google.crypto.tink.HpkePublicKey");
        zzb = r12;
        zzc = zzph.zza(new zzkk(), zzkg.class, zzqe.class);
        zzd = zzpd.zza(new zzkn(), r02, zzqe.class);
        zze = zznx.zza(new zzkm(), zzkq.class, zzqb.class);
        zzf = zznt.zza(new zzkp(), r12, zzqb.class);
        zzg = zznx.zza(new zzko(), zzki.class, zzqb.class);
        zzh = zznt.zza(new zzkr(), r02, zzqb.class);
        zznk r03 = zznl.zza().zza(zzxz.zzd, zzkg.zze.zzc).zza(zzxz.zzb, zzkg.zze.zza);
        zzxz r13 = zzxz.zzc;
        zzkg.zze r22 = zzkg.zze.zzb;
        zzi = r03.zza(r13, r22).zza(zzxz.zze, r22).zza();
        zzj = zznl.zza().zza(zzwm.zzb, zzkg.zzf.zza).zza(zzwm.zzc, zzkg.zzf.zzb).zza(zzwm.zzd, zzkg.zzf.zzc).zza(zzwm.zza, zzkg.zzf.zzd).zza();
        zzk = zznl.zza().zza(zzwj.zza, zzkg.zzc.zza).zza(zzwj.zzb, zzkg.zzc.zzb).zza(zzwj.zzc, zzkg.zzc.zzc).zza();
        zzl = zznl.zza().zza(zzwk.zza, zzkg.zzb.zza).zza(zzwk.zzb, zzkg.zzb.zzb).zza(zzwk.zzc, zzkg.zzb.zzc).zza();
    }

    public static /* synthetic */ zzkg zza(zzqe r02) {
        return zzb(r02);
    }

    public static /* synthetic */ zzkq zzb(zzqb r02, zzch r12) {
        return zzd(r02, r12);
    }

    private static zzki zzc(zzqb r42, zzch r52) {
        if (r42.zzf().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey") == false) goto L18;
        zzwr r02 = zzwr.zza(r42.zzd(), zzaku.zza());     // Catch: zzall -> L15
        if (r02.zza() != 0) goto L14;
        zzwu r12 = r02.zzd();     // Catch: zzall -> L15
        if (r12.zza() != 0) goto L12;
        zzkg r22 = zza(r42.zzb(), r12.zzb());     // Catch: zzall -> L15
        zzkq r43 = zzkq.zza(r22, zza(r22.zze(), r12.zzf().zzd()), r42.zze());     // Catch: zzall -> L15
        zzkg.zzf r13 = r22.zze();     // Catch: zzall -> L15
        return zzki.zza(r43, zzaal.zza(zzne.zza(zzne.zza(r02.zze().zzd()), zzmk.zza(r13)), zzch.zza(r52)));
    L12:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L15
    L14:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L15
    L16:
        throw new GeneralSecurityException("Parsing HpkePrivateKey failed");
    L18:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ", r42.zzf()));
    }

    private static zzkq zzd(zzqb r22, zzch r32) {
        if (r22.zzf().equals("type.googleapis.com/google.crypto.tink.HpkePublicKey") == false) goto L13;
        zzwu r33 = zzwu.zza(r22.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r33.zza() != 0) goto L9;
        zzkg r02 = zza(r22.zzb(), r33.zzb());     // Catch: zzall -> L10
        return zzkq.zza(r02, zza(r02.zze(), r33.zzf().zzd()), r22.zze());
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing HpkePublicKey failed");
    L13:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ", r22.zzf()));
    }

    public static /* synthetic */ zzki zza(zzqb r02, zzch r12) {
        return zzc(r02, r12);
    }

    private static zzkg zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey") == false) goto L11;
        zzwl r02 = zzwl.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L7
        return zza(r22.zza().zzd(), r02.zzc());
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    private static zzkg zza(zzxz r22, zzwo r32) {
        return zzkg.zzc().zza(zzi.zza(r22)).zza(zzj.zza(r32.zzc())).zza(zzk.zza(r32.zzb())).zza(zzl.zza(r32.zza())).zza();
    }

    public static /* synthetic */ zzqb zza(zzki r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.HpkePrivateKey", ((zzwr) ((zzalf) zzwr.zzb().zza(0).zza(zza((zzkq) ((zzli) r32.zzc()))).zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzc, (zzxz) zzi.zza(((zzkg) ((zzlg) r32.zza())).zzf()), r32.zzb());
    }

    private static zzwo zzb(zzkg r32) {
        return (zzwo) ((zzalf) zzwo.zzd().zza((zzwm) zzj.zza(r32.zze())).zza((zzwj) zzk.zza(r32.zzd())).zza((zzwk) zzl.zza(r32.zzb())).zze());
    }

    public static /* synthetic */ zzqb zza(zzkq r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.HpkePublicKey", zza(r32).zzj(), zzwx.zzb.zzd, (zzxz) zzi.zza(((zzkg) ((zzlg) r32.zza())).zzf()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzkg r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.HpkePrivateKey").zza(((zzwl) ((zzalf) zzwl.zza().zza(zzb(r32)).zze())).zzj()).zza((zzxz) zzi.zza(r32.zzf())).zze()));
    }

    private static zzwu zza(zzkq r22) {
        return (zzwu) ((zzalf) zzwu.zzc().zza(0).zza(zzb((zzkg) ((zzlg) r22.zza()))).zza(zzajv.zza(r22.zze().zzb())).zze());
    }

    private static zzaaj zza(zzkg.zzf r02, byte[] r12) {
        return zzaaj.zza(zzne.zza(zzne.zza(r12), zzmk.zzb(r02)));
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
