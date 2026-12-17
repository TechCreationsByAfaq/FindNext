package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzge;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzij {
    private static final zzaaj zza = null;
    private static final zzph<zzge, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzgb, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zza = r02;
        zzb = zzph.zza(new zzim(), zzge.class, zzqe.class);
        zzc = zzpd.zza(new zzil(), r02, zzqe.class);
        zzd = zznx.zza(new zzio(), zzgb.class, zzqb.class);
        zze = zznt.zza(new zzin(), r02, zzqb.class);
    }

    public static /* synthetic */ zzgb zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzgb zzb(zzqb r22, zzch r32) {
        if (r22.zzf().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key") == false) goto L13;
        zzyo r02 = zzyo.zza(r22.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zza() != 0) goto L9;
        return zzgb.zza(zza(r22.zzb()), zzaal.zza(r02.zzd().zzd(), zzch.zza(r32)), r22.zze());
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzge zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzge.zza zza(zzxz r22) {
        int r02 = zziq.zza[r22.ordinal()];
        if (r02 == 1) goto L17;
        if (r02 == 2) goto L15;
        if (r02 == 3) goto L15;
        if (r02 != 4) goto L13;
        return zzge.zza.zzc;
    L13:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    L15:
        return zzge.zza.zzb;
    L17:
        return zzge.zza.zza;
    }

    private static zzge zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key") == false) goto L15;
        if (zzyr.zza(r22.zza().zze(), zzaku.zza()).zza() != 0) goto L10;
        return zzge.zza(zza(r22.zza().zzd()));
    L10:
        throw new GeneralSecurityException("Only version 0 parameters are accepted");
    L11:
        e = move-exception;
        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
    L15:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqb zza(zzgb r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzyo) ((zzalf) zzyo.zzb().zza(zzajv.zza(r32.zze().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzge) ((zzcy) r32.zza())).zzb()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzge r22) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key").zza(zzyr.zzc().zzj()).zza(zza(r22.zzb())).zze()));
    }

    private static zzxz zza(zzge.zza r22) {
        if (zzge.zza.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzge.zza.zzb.equals(r22) == false) goto L11;
        return zzxz.zze;
    L11:
        if (zzge.zza.zzc.equals(r22) == false) goto L15;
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
