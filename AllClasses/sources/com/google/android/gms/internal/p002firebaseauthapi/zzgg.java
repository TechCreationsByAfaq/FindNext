package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdi;
import com.google.android.gms.internal.p002firebaseauthapi.zzwh;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzgg {
    private static final zzaaj zza = null;
    private static final zzph<zzdi, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzdd, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zza = r02;
        zzb = zzph.zza(new zzgi(), zzdi.class, zzqe.class);
        zzc = zzpd.zza(new zzgh(), r02, zzqe.class);
        zzd = zznx.zza(new zzgk(), zzdd.class, zzqb.class);
        zze = zznt.zza(new zzgj(), r02, zzqb.class);
    }

    public static /* synthetic */ zzdd zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzdd zzb(zzqb r42, zzch r52) {
        if (r42.zzf().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey") == false) goto L21;
        zztf r02 = zztf.zza(r42.zzd(), zzaku.zza());     // Catch: zzall -> L18
        if (r02.zza() != 0) goto L17;
        if (r02.zzd().zza() != 0) goto L15;
        if (r02.zze().zza() != 0) goto L13;
        zzdi r12 = zzdi.zzf().zza(r02.zzd().zzf().zzb()).zzb(r02.zze().zzf().zzb()).zzc(r02.zzd().zze().zza()).zzd(r02.zze().zze().zza()).zza(zza(r02.zze().zze().zzb())).zza(zza(r42.zzb())).zza();     // Catch: zzall -> L18
        return zzdd.zze().zza(r12).zza(zzaal.zza(r02.zzd().zzf().zzd(), zzch.zza(r52))).zzb(zzaal.zza(r02.zze().zzf().zzd(), zzch.zza(r52))).zza(r42.zze()).zza();
    L13:
        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");     // Catch: zzall -> L18
    L15:
        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");     // Catch: zzall -> L18
    L17:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L18
    L19:
        throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
    L21:
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzdi zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzdi.zza zza(zzvy r22) {
        int r02 = zzgm.zzb[r22.ordinal()];
        if (r02 == 1) goto L23;
        if (r02 == 2) goto L21;
        if (r02 == 3) goto L19;
        if (r02 == 4) goto L17;
        if (r02 != 5) goto L15;
        return zzdi.zza.zze;
    L15:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse HashType: "));
    L17:
        return zzdi.zza.zzd;
    L19:
        return zzdi.zza.zzc;
    L21:
        return zzdi.zza.zzb;
    L23:
        return zzdi.zza.zza;
    }

    private static zzdi.zzc zza(zzxz r22) {
        int r02 = zzgm.zza[r22.ordinal()];
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L15;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzdi.zzc.zzc;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzdi.zzc.zzb;
    L17:
        return zzdi.zzc.zza;
    }

    public static /* synthetic */ zzqb zza(zzdd r42, zzch r52) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((zztf) ((zzalf) zztf.zzb().zza((zztl) ((zzalf) zztl.zzb().zza((zztr) ((zzalf) zztr.zzb().zza(((zzdi) ((zzcy) r42.zza())).zzd()).zze())).zza(zzajv.zza(r42.zzf().zza(zzch.zza(r52)))).zze())).zza((zzwb) ((zzalf) zzwb.zzb().zza(zzb((zzdi) ((zzcy) r42.zza()))).zza(zzajv.zza(r42.zzg().zza(zzch.zza(r52)))).zze())).zze())).zzj(), zzwx.zzb.zzb, zza(((zzdi) ((zzcy) r42.zza())).zzh()), r42.zzb());
    }

    private static zzdi zzb(zzqe r32) {
        if (r32.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey") == false) goto L15;
        zzti r02 = zzti.zza(r32.zza().zze(), zzaku.zza());     // Catch: zzall -> L11
        if (r02.zzd().zzb() != 0) goto L10;
        return zzdi.zzf().zza(r02.zzc().zza()).zzb(r02.zzd().zza()).zzc(r02.zzc().zze().zza()).zzd(r02.zzd().zzf().zza()).zza(zza(r02.zzd().zzf().zzb())).zza(zza(r32.zza().zzd())).zza();
    L10:
        throw new GeneralSecurityException("Only version 0 keys are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", r32.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzdi r52) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").zza(((zzti) ((zzalf) zzti.zza().zza((zzto) ((zzalf) zzto.zzb().zza((zztr) ((zzalf) zztr.zzb().zza(r52.zzd()).zze())).zza(r52.zzb()).zze())).zza((zzwe) ((zzalf) zzwe.zzc().zza(zzb(r52)).zza(r52.zzc()).zze())).zze())).zzj()).zza(zza(r52.zzh())).zze()));
    }

    private static zzwh zzb(zzdi r22) {
        zzwh.zza r02 = zzwh.zzc().zza(r22.zze());
        zzdi.zza r23 = r22.zzg();
        if (zzdi.zza.zza.equals(r23) == false) goto L6;
        zzvy r24 = zzvy.zza;
    L18:
        return (zzwh) ((zzalf) r02.zza(r24).zze());
    L6:
        if (zzdi.zza.zzb.equals(r23) == false) goto L9;
        r24 = zzvy.zze;
        goto L18
    L9:
        if (zzdi.zza.zzc.equals(r23) == false) goto L12;
        r24 = zzvy.zzc;
        goto L18
    L12:
        if (zzdi.zza.zzd.equals(r23) == false) goto L15;
        r24 = zzvy.zzb;
        goto L18
    L15:
        if (zzdi.zza.zze.equals(r23) == false) goto L20;
        r24 = zzvy.zzd;
        goto L18
    L20:
        throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(r23)));
    }

    private static zzxz zza(zzdi.zzc r22) {
        if (zzdi.zzc.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzdi.zzc.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzdi.zzc.zzc.equals(r22) == false) goto L15;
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
