package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzeg;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzhb {
    private static final zzaaj zza = null;
    private static final zzph<zzeg, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzdz, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zza = r02;
        zzb = zzph.zza(new zzhe(), zzeg.class, zzqe.class);
        zzc = zzpd.zza(new zzhd(), r02, zzqe.class);
        zzd = zznx.zza(new zzhg(), zzdz.class, zzqb.class);
        zze = zznt.zza(new zzhf(), r02, zzqb.class);
    }

    public static /* synthetic */ zzdz zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzdz zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey") == false) goto L13;
        zzuj r02 = zzuj.zza(r32.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zza() != 0) goto L9;
        zzeg r12 = zzeg.zzc().zza(r02.zzd().zzb()).zza(zza(r32.zzb())).zza();     // Catch: zzall -> L10
        return zzdz.zze().zza(r12).zza(zzaal.zza(r02.zzd().zzd(), zzch.zza(r42))).zza(r32.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzeg zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzeg.zzb zza(zzxz r22) {
        int r02 = zzhi.zza[r22.ordinal()];
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L15;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzeg.zzb.zzc;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzeg.zzb.zzb;
    L17:
        return zzeg.zzb.zza;
    }

    public static /* synthetic */ zzqb zza(zzdz r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzuj) ((zzalf) zzuj.zzb().zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzeg) ((zzcy) r32.zza())).zzd()), r32.zzb());
    }

    private static zzeg zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey") == false) goto L15;
        zzum r02 = zzum.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L11
        if (r02.zzb() != 0) goto L10;
        return zzeg.zzc().zza(r02.zza()).zza(zza(r22.zza().zzd())).zza();
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzeg r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey").zza(((zzum) ((zzalf) zzum.zzc().zza(r32.zzb()).zze())).zzj()).zza(zza(r32.zzd())).zze()));
    }

    private static zzxz zza(zzeg.zzb r22) {
        if (zzeg.zzb.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzeg.zzb.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzeg.zzb.zzc.equals(r22) == false) goto L15;
        return zzxz.zzd;
    L15:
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
