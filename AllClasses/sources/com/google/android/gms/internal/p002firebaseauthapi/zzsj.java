package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzrh;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzsj {
    private static final zzaaj zza = null;
    private static final zznl<zzxz, zzrh.zzc> zzb = null;
    private static final zznl<zzvy, zzrh.zza> zzc = null;
    private static final zzph<zzrh, zzqe> zzd = null;
    private static final zzpd<zzqe> zze = null;
    private static final zznx<zzra, zzqb> zzf = null;
    private static final zznt<zzqb> zzg = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.HmacKey");
        zza = r02;
        zzb = zznl.zza().zza(zzxz.zzd, zzrh.zzc.zzd).zza(zzxz.zzb, zzrh.zzc.zza).zza(zzxz.zzc, zzrh.zzc.zzc).zza(zzxz.zze, zzrh.zzc.zzb).zza();
        zzc = zznl.zza().zza(zzvy.zza, zzrh.zza.zza).zza(zzvy.zze, zzrh.zza.zzb).zza(zzvy.zzc, zzrh.zza.zzc).zza(zzvy.zzb, zzrh.zza.zzd).zza(zzvy.zzd, zzrh.zza.zze).zza();
        zzd = zzph.zza(new zzsi(), zzrh.class, zzqe.class);
        zze = zzpd.zza(new zzsl(), r02, zzqe.class);
        zzf = zznx.zza(new zzsk(), zzra.class, zzqb.class);
        zzg = zznt.zza(new zzsn(), r02, zzqb.class);
    }

    public static /* synthetic */ zzra zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzra zzb(zzqb r42, zzch r52) {
        if (r42.zzf().equals("type.googleapis.com/google.crypto.tink.HmacKey") == false) goto L13;
        zzwb r02 = zzwb.zza(r42.zzd(), zzaku.zza());     // Catch: Throwable -> L10
        if (r02.zza() != 0) goto L9;
        zzrh r12 = zzrh.zzd().zza(r02.zzf().zzb()).zzb(r02.zze().zza()).zza(zzc.zza(r02.zze().zzb())).zza(zzb.zza(r42.zzb())).zza();     // Catch: Throwable -> L10
        return zzra.zzc().zza(r12).zza(zzaal.zza(r02.zzf().zzd(), zzch.zza(r52))).zza(r42.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L10
    L11:
        throw new GeneralSecurityException("Parsing HmacKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzrh zza(zzqe r02) {
        return zzb(r02);
    }

    public static /* synthetic */ zzqb zza(zzra r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.HmacKey", ((zzwb) ((zzalf) zzwb.zzb().zza(zzb((zzrh) ((zzrn) r32.zza()))).zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, (zzxz) zzb.zza(((zzrh) ((zzrn) r32.zza())).zzf()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzrh r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.HmacKey").zza(((zzwe) ((zzalf) zzwe.zzc().zza(zzb(r32)).zza(r32.zzc()).zze())).zzj()).zza((zzxz) zzb.zza(r32.zzf())).zze()));
    }

    private static zzrh zzb(zzqe r32) {
        if (r32.zza().zzf().equals("type.googleapis.com/google.crypto.tink.HmacKey") == false) goto L15;
        zzwe r02 = zzwe.zza(r32.zza().zze(), zzaku.zza());     // Catch: zzall -> L11
        if (r02.zzb() != 0) goto L10;
        return zzrh.zzd().zza(r02.zza()).zzb(r02.zzf().zza()).zza(zzc.zza(r02.zzf().zzb())).zza(zzb.zza(r32.zza().zzd())).zza();
    L10:
        throw new GeneralSecurityException(f.q(r02.zzb(), "Parsing HmacParameters failed: unknown Version "));
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", r32.zza().zzf()));
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzd);
        r02.zza(zze);
        r02.zza(zzf);
        r02.zza(zzg);
    }

    private static zzwh zzb(zzrh r22) {
        return (zzwh) ((zzalf) zzwh.zzc().zza(r22.zzb()).zza((zzvy) zzc.zza(r22.zze())).zze());
    }
}
