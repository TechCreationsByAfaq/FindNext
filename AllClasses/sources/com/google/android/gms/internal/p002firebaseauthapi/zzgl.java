package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdq;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzgl {
    private static final zzaaj zza = null;
    private static final zzph<zzdq, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzdl, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zza = r02;
        zzb = zzph.zza(new zzgo(), zzdq.class, zzqe.class);
        zzc = zzpd.zza(new zzgn(), r02, zzqe.class);
        zzd = zznx.zza(new zzgq(), zzdl.class, zzqb.class);
        zze = zznt.zza(new zzgp(), r02, zzqb.class);
    }

    public static /* synthetic */ zzdl zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzdl zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.AesEaxKey") == false) goto L13;
        zztu r02 = zztu.zza(r32.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zza() != 0) goto L9;
        zzdq r12 = zzdq.zze().zzb(r02.zze().zzb()).zza(r02.zzd().zza()).zzc(16).zza(zza(r32.zzb())).zza();     // Catch: zzall -> L10
        return zzdl.zze().zza(r12).zza(zzaal.zza(r02.zze().zzd(), zzch.zza(r42))).zza(r32.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesEaxcKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzdq zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzdq.zzb zza(zzxz r22) {
        int r02 = zzgs.zza[r22.ordinal()];
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L15;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzdq.zzb.zzc;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzdq.zzb.zzb;
    L17:
        return zzdq.zzb.zza;
    }

    public static /* synthetic */ zzqb zza(zzdl r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zztu) ((zzalf) zztu.zzb().zza(zzb((zzdq) ((zzcy) r32.zza()))).zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzdq) ((zzcy) r32.zza())).zzf()), r32.zzb());
    }

    private static zzdq zzb(zzqe r32) {
        if (r32.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesEaxKey") == false) goto L11;
        zztx r02 = zztx.zza(r32.zza().zze(), zzaku.zza());     // Catch: zzall -> L7
        return zzdq.zze().zzb(r02.zza()).zza(r02.zzd().zza()).zzc(16).zza(zza(r32.zza().zzd())).zza();
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ", r32.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzdq r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesEaxKey").zza(((zztx) ((zzalf) zztx.zzb().zza(zzb(r32)).zza(r32.zzc()).zze())).zzj()).zza(zza(r32.zzf())).zze()));
    }

    private static zzxz zza(zzdq.zzb r22) {
        if (zzdq.zzb.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzdq.zzb.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzdq.zzb.zzc.equals(r22) == false) goto L15;
        return zzxz.zzd;
    L15:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r22)));
    }

    private static zzua zzb(zzdq r32) {
        if (r32.zzd() != 16) goto L7;
        return (zzua) ((zzalf) zzua.zzb().zza(r32.zzb()).zze());
    L7:
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", new Object[]{Integer.valueOf(r32.zzd())}));
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzb);
        r02.zza(zzc);
        r02.zza(zzd);
        r02.zza(zze);
    }
}
