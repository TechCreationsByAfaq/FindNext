package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzfz;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzie {
    private static final zzaaj zza = null;
    private static final zzph<zzfz, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzfw, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        zza = r02;
        zzb = zzph.zza(new zzid(), zzfz.class, zzqe.class);
        zzc = zzpd.zza(new zzig(), r02, zzqe.class);
        zzd = zznx.zza(new zzif(), zzfw.class, zzqb.class);
        zze = zznt.zza(new zzii(), r02, zzqb.class);
    }

    public static /* synthetic */ zzfw zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzfw zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey") == false) goto L17;
        zzyf r02 = zzyf.zza(r32.zzd(), zzaku.zza());     // Catch: zzall -> L14
        if (r02.zza() != 0) goto L13;
        if (r02.zze().zzb() != 32) goto L11;
        return zzfw.zza(zzfz.zza(zza(r32.zzb()), r02.zzd().zza()), zzaal.zza(r02.zze().zzd(), zzch.zza(r42)), r32.zze());
    L11:
        throw new GeneralSecurityException("Only 32 byte key size is accepted");     // Catch: zzall -> L14
    L13:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L14
    L15:
        throw new GeneralSecurityException("Parsing XAesGcmKey failed");
    L17:
        throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzfz zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzfz.zza zza(zzxz r22) {
        int r02 = zzih.zza[r22.ordinal()];
        if (r02 == 1) goto L11;
        if (r02 != 2) goto L9;
        return zzfz.zza.zzb;
    L9:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L11:
        return zzfz.zza.zza;
    }

    public static /* synthetic */ zzqb zza(zzfw r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((zzyf) ((zzalf) zzyf.zzb().zza(zzajv.zza(r32.zze().zza(zzch.zza(r42)))).zza((zzyl) ((zzalf) zzyl.zzb().zza(((zzfz) ((zzcy) r32.zza())).zzb()).zze())).zze())).zzj(), zzwx.zzb.zzb, zza(((zzfz) ((zzcy) r32.zza())).zzc()), r32.zzb());
    }

    private static zzfz zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey") == false) goto L15;
        zzyi r02 = zzyi.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L11
        if (r02.zza() != 0) goto L10;
        return zzfz.zza(zza(r22.zza().zzd()), r02.zzd().zza());
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzfz r42) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.XAesGcmKey").zza(((zzyi) ((zzalf) zzyi.zzb().zza((zzyl) ((zzalf) zzyl.zzb().zza(r42.zzb()).zze())).zze())).zzj()).zza(zza(r42.zzc())).zze()));
    }

    private static zzxz zza(zzfz.zza r22) {
        if (Objects.equals(r22, zzfz.zza.zza) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (Objects.equals(r22, zzfz.zza.zzb) == false) goto L11;
        return zzxz.zzd;
    L11:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r22)));
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzb);
        r02.zza(zzc);
        r02.zza(zzd);
        r02.zza(zze);
    }
}
