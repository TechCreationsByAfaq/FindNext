package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdx;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzgt {
    private static final zzaaj zza = null;
    private static final zzph<zzdx, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzds, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zza = r02;
        zzb = zzph.zza(new zzgw(), zzdx.class, zzqe.class);
        zzc = zzpd.zza(new zzgv(), r02, zzqe.class);
        zzd = zznx.zza(new zzgy(), zzds.class, zzqb.class);
        zze = zznt.zza(new zzgx(), r02, zzqb.class);
    }

    public static /* synthetic */ zzds zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzds zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmKey") == false) goto L13;
        zzud r02 = zzud.zza(r32.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zza() != 0) goto L9;
        zzdx r12 = zzdx.zze().zzb(r02.zzd().zzb()).zza(12).zzc(16).zza(zza(r32.zzb())).zza();     // Catch: zzall -> L10
        return zzds.zze().zza(r12).zza(zzaal.zza(r02.zzd().zzd(), zzch.zza(r42))).zza(r32.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesGcmKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzdx zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzdx.zza zza(zzxz r22) {
        int r02 = zzha.zza[r22.ordinal()];
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L15;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzdx.zza.zzc;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzdx.zza.zzb;
    L17:
        return zzdx.zza.zza;
    }

    public static /* synthetic */ zzqb zza(zzds r32, zzch r42) {
        zzb((zzdx) ((zzcy) r32.zza()));
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", ((zzud) ((zzalf) zzud.zzb().zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzdx) ((zzcy) r32.zza())).zzf()), r32.zzb());
    }

    private static zzdx zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmKey") == false) goto L15;
        zzug r02 = zzug.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L11
        if (r02.zzb() != 0) goto L10;
        return zzdx.zze().zzb(r02.zza()).zza(12).zzc(16).zza(zza(r22.zza().zzd())).zza();
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzdx r32) {
        zzb(r32);
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesGcmKey").zza(((zzug) ((zzalf) zzug.zzc().zza(r32.zzc()).zze())).zzj()).zza(zza(r32.zzf())).zze()));
    }

    private static zzxz zza(zzdx.zza r22) {
        if (zzdx.zza.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzdx.zza.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzdx.zza.zzc.equals(r22) == false) goto L15;
        return zzxz.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r22)));
    }

    private static void zzb(zzdx r42) {
        if (r42.zzd() != 16) goto L10;
        if (r42.zzb() != 12) goto L8;
        return;
    L8:
        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", new Object[]{Integer.valueOf(r42.zzb())}));
    L10:
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", new Object[]{Integer.valueOf(r42.zzd())}));
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzb);
        r02.zza(zzc);
        r02.zza(zzd);
        r02.zza(zze);
    }
}
