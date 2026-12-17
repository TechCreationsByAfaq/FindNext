package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzev;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class zzex {
    private static final zzaaj zza = null;
    private static final zzph<zzev, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzet, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zza = r02;
        zzb = zzph.zza(new zzew(), zzev.class, zzqe.class);
        zzc = zzpd.zza(new zzez(), r02, zzqe.class);
        zzd = zznx.zza(new zzey(), zzet.class, zzqb.class);
        zze = zznt.zza(new zzfb(), r02, zzqb.class);
    }

    public static /* synthetic */ zzet zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzet zzb(zzqb r22, zzch r32) {
        if (r22.zzf().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey") == false) goto L15;
        zzxn r02 = zzxn.zza(r22.zzd(), zzaku.zza());     // Catch: zzall -> L8
        if (r02.zza() != 0) goto L11;
        return zzet.zza(zzev.zza(r02.zzd().zzd(), zza(r22.zzb())), r22.zze());
    L11:
        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(r02)));     // Catch: zzall -> L8
    L8:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzev zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzev.zza zza(zzxz r22) {
        int r02 = zzfa.zza[r22.ordinal()];
        if (r02 == 1) goto L11;
        if (r02 != 2) goto L9;
        return zzev.zza.zzb;
    L9:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L11:
        return zzev.zza.zza;
    }

    private static zzev zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey") == false) goto L11;
        return zzev.zza(zzxq.zza(r22.zza().zze(), zzaku.zza()).zzd(), zza(r22.zza().zzd()));
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqb zza(zzet r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzxn) ((zzalf) zzxn.zzb().zza((zzxq) ((zzalf) zzxq.zza().zza(((zzev) ((zzcy) r32.zza())).zzc()).zze())).zze())).zzj(), zzwx.zzb.zze, zza(((zzev) ((zzcy) r32.zza())).zzb()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzev r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.KmsAeadKey").zza(((zzxq) ((zzalf) zzxq.zza().zza(r32.zzc()).zze())).zzj()).zza(zza(r32.zzb())).zze()));
    }

    private static zzxz zza(zzev.zza r22) {
        if (zzev.zza.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzev.zza.zzb.equals(r22) == false) goto L11;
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
