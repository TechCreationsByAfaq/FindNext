package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzqu;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzrz {
    private static final zzaaj zza = null;
    private static final zzph<zzqu, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzqp, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zza = r02;
        zzb = zzph.zza(new zzry(), zzqu.class, zzqe.class);
        zzc = zzpd.zza(new zzsb(), r02, zzqe.class);
        zzd = zznx.zza(new zzsa(), zzqp.class, zzqb.class);
        zze = zznt.zza(new zzsd(), r02, zzqb.class);
    }

    public static /* synthetic */ zzqp zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzqp zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.AesCmacKey") == false) goto L13;
        zzsw r02 = zzsw.zza(r32.zzd(), zzaku.zza());     // Catch: Throwable -> L10
        if (r02.zza() != 0) goto L9;
        zzqu r12 = zzqu.zzd().zza(r02.zze().zzb()).zzb(r02.zzd().zza()).zza(zza(r32.zzb())).zza();     // Catch: Throwable -> L10
        return zzqp.zzc().zza(r12).zza(zzaal.zza(r02.zze().zzd(), zzch.zza(r42))).zza(r32.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: Throwable -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesCmacKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzqu zza(zzqe r02) {
        return zzb(r02);
    }

    public static /* synthetic */ zzqb zza(zzqp r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", ((zzsw) ((zzalf) zzsw.zzb().zza(zzb((zzqu) ((zzrn) r32.zza()))).zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzqu) ((zzrn) r32.zza())).zze()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzqu r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesCmacKey").zza(((zzsz) ((zzalf) zzsz.zzb().zza(zzb(r32)).zza(r32.zzc()).zze())).zzj()).zza(zza(r32.zze())).zze()));
    }

    private static zzqu zzb(zzqe r32) {
        if (r32.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesCmacKey") == false) goto L11;
        zzsz r02 = zzsz.zza(r32.zza().zze(), zzaku.zza());     // Catch: zzall -> L7
        return zzqu.zzd().zza(r02.zza()).zzb(r02.zzd().zza()).zza(zza(r32.zza().zzd())).zza();
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ", r32.zza().zzf()));
    }

    private static zzqu.zza zza(zzxz r22) {
        int r02 = zzsc.zza[r22.ordinal()];
        if (r02 == 1) goto L19;
        if (r02 == 2) goto L17;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzqu.zza.zzd;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzqu.zza.zzc;
    L17:
        return zzqu.zza.zzb;
    L19:
        return zzqu.zza.zza;
    }

    private static zztc zzb(zzqu r12) {
        return (zztc) ((zzalf) zztc.zzb().zza(r12.zzb()).zze());
    }

    private static zzxz zza(zzqu.zza r22) {
        if (zzqu.zza.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzqu.zza.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzqu.zza.zzd.equals(r22) == false) goto L15;
        return zzxz.zzd;
    L15:
        if (zzqu.zza.zzc.equals(r22) == false) goto L19;
        return zzxz.zzc;
    L19:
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
