package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;
import f5.f;
import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;

/* loaded from: classes.dex */
public final class zzkq extends zzli {
    private final zzkg zza;
    private final zzaaj zzb;
    private final zzaaj zzc;
    private final Integer zzd;

    private zzkq(zzkg r12, zzaaj r22, zzaaj r32, Integer r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzkg) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli
    public final /* synthetic */ zzlg zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli
    public final zzaaj zzd() {
        return this.zzc;
    }

    public final zzaaj zze() {
        return this.zzb;
    }

    public static zzkq zza(zzkg r8, zzaaj r9, Integer r10) {
        zzkg.zze r22 = r8.zzf();
        zzkg.zze r32 = zzkg.zze.zzc;
        if (r22.equals(r32) == true) goto L9;
        if (r10 != null) goto L9;
        throw new GeneralSecurityException(f.s("'idRequirement' must be non-null for ", String.valueOf(r22), " variant."));
    L9:
        if (r22.equals(r32) == false) goto L14;
        if (r10 == null) goto L14;
        throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
    L14:
        zzkg.zzf r23 = r8.zze();
        int r42 = r9.zza();
        String r52 = "Encoded public key byte length for " + String.valueOf(r23) + " must be %d, not " + r42;
        zzkg.zzf r6 = zzkg.zzf.zza;
        if (r23 != r6) goto L22;
        if (r42 != 65) goto L20;
    L39:
        if (r23 != r6) goto L41;
    L44:
        if (r23 != r6) goto L47;
        EllipticCurve r02 = zznj.zza.getCurve();
    L52:
        zznj.zza(zzzf.zza(r02, zzzh.zza, r9.zzb()), r02);
    L53:
        zzkg.zze r03 = r8.zzf();
        if (r03 != r32) goto L56;
        zzaaj r04 = zzpe.zza;
    L64:
        return new zzkq(r8, r9, r04, r10);
    L56:
        if (r10 == null) goto L68;
        if (r03 != zzkg.zze.zzb) goto L61;
        r04 = zzpe.zza(r10.intValue());
        goto L64
    L61:
        if (r03 != zzkg.zze.zza) goto L66;
        r04 = zzpe.zzb(r10.intValue());
        goto L64
    L66:
        throw new IllegalStateException("Unknown HpkeParameters.Variant: ".concat(String.valueOf(r03)));
    L68:
        throw new IllegalStateException("idRequirement must be non-null for HpkeParameters.Variant ".concat(String.valueOf(r03)));
    L47:
        if (r23 != zzkg.zzf.zzb) goto L50;
        r02 = zznj.zzb.getCurve();
        goto L52
    L50:
        if (r23 != zzkg.zzf.zzc) goto L70;
        r02 = zznj.zzc.getCurve();
        goto L52
    L70:
        throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(r23)));
    L41:
        if (r23 == zzkg.zzf.zzb) goto L44;
        if (r23 != zzkg.zzf.zzc) goto L53;
    L20:
        throw new GeneralSecurityException(String.format(r52, new Object[]{65}));
    L22:
        if (r23 != zzkg.zzf.zzb) goto L29;
        if (r42 == 97) goto L39;
        throw new GeneralSecurityException(String.format(r52, new Object[]{97}));
    L29:
        if (r23 != zzkg.zzf.zzc) goto L36;
        if (r42 == 133) goto L39;
        throw new GeneralSecurityException(String.format(r52, new Object[]{133}));
    L36:
        if (r23 != zzkg.zzf.zzd) goto L74;
        if (r42 == 32) goto L39;
        throw new GeneralSecurityException(String.format(r52, new Object[]{32}));
    L74:
        throw new GeneralSecurityException("Unable to validate public key length for ".concat(String.valueOf(r23)));
    }
}
