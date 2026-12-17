package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkb;
import f5.f;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* loaded from: classes.dex */
public final class zzkh extends zzli {
    private final zzkb zza;
    private final ECPoint zzb;
    private final zzaaj zzc;
    private final zzaaj zzd;
    private final Integer zze;

    private zzkh(zzkb r12, ECPoint r22, zzaaj r32, zzaaj r42, Integer r52) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzkb) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli
    public final /* synthetic */ zzlg zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzli
    public final zzaaj zzd() {
        return this.zzd;
    }

    public final zzaaj zze() {
        return this.zzc;
    }

    public final ECPoint zzf() {
        return this.zzb;
    }

    public static zzkh zza(zzkb r7, zzaaj r8, Integer r9) {
        if (r7.zzd().equals(zzkb.zzc.zzd) == false) goto L11;
        zzb(r7.zzg(), r9);
        if (r8.zza() != 32) goto L9;
        return new zzkh(r7, null, r8, zza(r7.zzg(), r9), r9);
    L9:
        throw new GeneralSecurityException("Encoded public point byte length for X25519 curve must be 32");
    L11:
        throw new GeneralSecurityException("createForCurveX25519 may only be called with parameters for curve X25519");
    }

    private static void zzb(zzkb.zzd r22, Integer r32) {
        zzkb.zzd r02 = zzkb.zzd.zzc;
        if (r22.equals(r02) == true) goto L9;
        if (r32 != null) goto L9;
        throw new GeneralSecurityException(f.s("'idRequirement' must be non-null for ", String.valueOf(r22), " variant."));
    L9:
        if (r22.equals(r02) == false) goto L14;
        if (r32 != null) goto L13;
        return;
    L13:
        throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
    }

    public static zzkh zza(zzkb r7, ECPoint r8, Integer r9) {
        if (r7.zzd().equals(zzkb.zzc.zzd) == true) goto L18;
        zzb(r7.zzg(), r9);
        zzkb.zzc r02 = r7.zzd();
        if (r02 != zzkb.zzc.zza) goto L8;
        EllipticCurve r03 = zznj.zza.getCurve();
    L13:
        zznj.zza(r8, r03);
        return new zzkh(r7, r8, null, zza(r7.zzg(), r9), r9);
    L8:
        if (r02 != zzkb.zzc.zzb) goto L11;
        r03 = zznj.zzb.getCurve();
        goto L13
    L11:
        if (r02 != zzkb.zzc.zzc) goto L16;
        r03 = zznj.zzc.getCurve();
        goto L13
    L16:
        throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(r02)));
    L18:
        throw new GeneralSecurityException("createForNistCurve may only be called with parameters for NIST curve");
    }

    private static zzaaj zza(zzkb.zzd r12, Integer r22) {
        if (r12 == zzkb.zzd.zzc) goto L5;
        if (r22 == null) goto L18;
        if (r12 != zzkb.zzd.zzb) goto L12;
        return zzpe.zza(r22.intValue());
    L12:
        if (r12 != zzkb.zzd.zza) goto L16;
        return zzpe.zzb(r22.intValue());
    L16:
        throw new IllegalStateException("Unknown EciesParameters.Variant: ".concat(String.valueOf(r12)));
    L18:
        throw new IllegalStateException("idRequirement must be non-null for EciesParameters.Variant: ".concat(String.valueOf(r12)));
    L5:
        return zzpe.zza;
    }
}
