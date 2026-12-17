package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzfc;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzfg {
    private static final zzaaj zza = null;
    private static final zzph<zzfc, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzfd, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        zza = r02;
        zzb = zzph.zza(new zzff(), zzfc.class, zzqe.class);
        zzc = zzpd.zza(new zzfi(), r02, zzqe.class);
        zzd = zznx.zza(new zzfh(), zzfd.class, zzqb.class);
        zze = zznt.zza(new zzfk(), r02, zzqb.class);
    }

    public static /* synthetic */ zzfc zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzfd zzb(zzqb r22, zzch r32) {
        if (r22.zzf().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey") == false) goto L15;
        zzxt r02 = zzxt.zza(r22.zzd(), zzaku.zza());     // Catch: zzall -> L8
        if (r02.zza() != 0) goto L11;
        return zzfd.zza(zza(r02.zzd(), r22.zzb()), r22.zze());
    L11:
        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(r02)));     // Catch: zzall -> L8
    L8:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
    L15:
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzfd zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzfc zza(zzxw r52, zzxz r6) {
        zzcb r02 = zzcj.zza(((zzxb) ((zzalf) zzxb.zza().zza(r52.zza().zzf()).zza(r52.zza().zze()).zza(zzxz.zzd).zze())).zzk());
        if ((r02 instanceof zzdx) == false) goto L6;
        zzfc.zza r12 = zzfc.zza.zza;
    L20:
        zzfc.zzb r22 = new zzfc.zzb(null);
        int r32 = zzfj.zza[r6.ordinal()];
        if (r32 != 1) goto L23;
        zzfc.zzc r62 = zzfc.zzc.zza;
    L29:
        return r22.zza(r62).zza(r52.zze()).zza((zzcy) r02).zza(r12).zza();
    L23:
        if (r32 != 2) goto L26;
        r62 = zzfc.zzc.zzb;
        goto L29
    L26:
        throw new GeneralSecurityException(f.q(r6.zza(), "Unable to parse OutputPrefixType: "));
    L6:
        if ((r02 instanceof zzem) == false) goto L9;
        r12 = zzfc.zza.zzc;
        goto L20
    L9:
        if ((r02 instanceof zzge) == false) goto L12;
        r12 = zzfc.zza.zzb;
        goto L20
    L12:
        if ((r02 instanceof zzdi) == false) goto L15;
        r12 = zzfc.zza.zzd;
        goto L20
    L15:
        if ((r02 instanceof zzdq) == false) goto L18;
        r12 = zzfc.zza.zze;
        goto L20
    L18:
        if ((r02 instanceof zzeg) == false) goto L31;
        r12 = zzfc.zza.zzf;
        goto L20
    L31:
        throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(r02)));
    }

    private static zzfc zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey") == false) goto L11;
        zzxw r02 = zzxw.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L7
        return zza(r02, r22.zza().zzd());
    L7:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
    L11:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ", r22.zza().zzf()));
    }

    private static zzxw zzb(zzfc r22) {
        byte[] r02 = zzcj.zza(r22.zzb());
        zzxb r03 = zzxb.zza(r02, zzaku.zza());     // Catch: zzall -> L5
        return (zzxw) ((zzalf) zzxw.zzb().zza(r22.zzd()).zza(r03).zze());
    L5:
        e = move-exception;
        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
    }

    public static /* synthetic */ zzqb zza(zzfd r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((zzxt) ((zzalf) zzxt.zzb().zza(zzb((zzfc) ((zzcy) r32.zza()))).zze())).zzj(), zzwx.zzb.zze, zza(((zzfc) ((zzcy) r32.zza())).zzc()), r32.zzb());
    }

    public static /* synthetic */ zzqe zza(zzfc r22) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").zza(zzb(r22).zzj()).zza(zza(r22.zzc())).zze()));
    }

    private static zzxz zza(zzfc.zzc r22) {
        if (zzfc.zzc.zza.equals(r22) == false) goto L7;
        return zzxz.zzb;
    L7:
        if (zzfc.zzc.zzb.equals(r22) == false) goto L11;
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
