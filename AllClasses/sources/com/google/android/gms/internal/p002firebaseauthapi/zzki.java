package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzki extends zzlj {
    private final zzkq zza;
    private final zzaal zzb;

    private zzki(zzkq r12, zzaal r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzkg) zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj, com.google.android.gms.internal.p002firebaseauthapi.zzce
    public final /* synthetic */ zzbi zzc() {
        return (zzkq) zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj
    public final /* synthetic */ zzlg zzd() {
        return (zzkg) ((zzlg) this.zza.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlj
    public final /* synthetic */ zzli zze() {
        return this.zza;
    }

    public final zzaal zzf() {
        return this.zzb;
    }

    public static zzki zza(zzkq r8, zzaal r9) {
        if (r8 == null) goto L73;
        if (r9 == null) goto L71;
        zzkg.zzf r22 = ((zzkg) ((zzlg) r8.zza())).zze();
        int r32 = r9.zza();
        String r42 = "Encoded private key byte length for " + String.valueOf(r22) + " must be %d, not " + r32;
        zzkg.zzf r52 = zzkg.zzf.zza;
        if (r22 != r52) goto L12;
        if (r32 != 32) goto L10;
    L28:
        zzkg.zzf r02 = ((zzkg) ((zzlg) r8.zza())).zze();
        byte[] r12 = r8.zze().zzb();
        byte[] r23 = r9.zza(zzbf.zza());
        if (r02 != r52) goto L31;
    L44:
        if (r02 != r52) goto L47;
        ECParameterSpec r03 = zznj.zza;
    L52:
        BigInteger r43 = r03.getOrder();
        BigInteger r24 = zzne.zza(r23);
        if (r24.signum() <= 0) goto L63;
        if (r24.compareTo(r43) >= 0) goto L63;
        if (zznj.zza(r24, r03).equals(zzzf.zza(r03.getCurve(), zzzh.zza, r12)) == false) goto L61;
    L59:
        return new zzki(r8, r9);
    L61:
        throw new GeneralSecurityException("Invalid private key for public key.");
    L63:
        throw new GeneralSecurityException("Invalid private key.");
    L47:
        if (r02 != zzkg.zzf.zzb) goto L50;
        r03 = zznj.zzb;
        goto L52
    L50:
        if (r02 != zzkg.zzf.zzc) goto L65;
        r03 = zznj.zzc;
        goto L52
    L65:
        throw new IllegalArgumentException("Unable to determine NIST curve params for ".concat(String.valueOf(r02)));
    L31:
        if (r02 == zzkg.zzf.zzb) goto L44;
        if (r02 == zzkg.zzf.zzc) goto L44;
        if (r02 != zzkg.zzf.zzd) goto L43;
        if (Arrays.equals(zzaah.zza(r23), r12) == true) goto L59;
        throw new GeneralSecurityException("Invalid private key for public key.");
    L43:
        throw new IllegalArgumentException("Unable to validate key pair for ".concat(String.valueOf(r02)));
    L10:
        throw new GeneralSecurityException(String.format(r42, new Object[]{32}));
    L12:
        if (r22 != zzkg.zzf.zzb) goto L19;
        if (r32 == 48) goto L28;
        throw new GeneralSecurityException(String.format(r42, new Object[]{48}));
    L19:
        if (r22 != zzkg.zzf.zzc) goto L26;
        if (r32 == 66) goto L28;
        throw new GeneralSecurityException(String.format(r42, new Object[]{66}));
    L26:
        if (r22 != zzkg.zzf.zzd) goto L69;
        if (r32 == 32) goto L28;
        throw new GeneralSecurityException(String.format(r42, new Object[]{32}));
    L69:
        throw new GeneralSecurityException("Unable to validate private key length for ".concat(String.valueOf(r22)));
    L71:
        throw new GeneralSecurityException("HPKE private key cannot be constructed without secret");
    L73:
        throw new GeneralSecurityException("HPKE private key cannot be constructed without an HPKE public key");
    }
}
