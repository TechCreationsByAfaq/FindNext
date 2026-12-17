package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzqu;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzqp extends zzrk {
    private final zzqu zza;
    private final zzaal zzb;
    private final zzaaj zzc;
    private final Integer zzd;

    public static class zza {
        private zzqu zza;
        private zzaal zzb;
        private Integer zzc;

        public /* synthetic */ zza(zzqr r12) {
            this();
        }

        public final zza zza(zzaal r12) {
            this.zzb = r12;
            return this;
        }

        private zza() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
        }

        public final zza zza(Integer r12) {
            this.zzc = r12;
            return this;
        }

        public final zza zza(zzqu r12) {
            this.zza = r12;
            return this;
        }

        public final zzqp zza() {
            zzqu r02 = this.zza;
            if (r02 == null) goto L42;
            if (this.zzb == null) goto L42;
            if (r02.zzc() != this.zzb.zza()) goto L40;
            if (this.zza.zza() == false) goto L16;
            if (this.zzc != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.zza.zza() == true) goto L23;
            if (this.zzc == null) goto L23;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            if (this.zza.zze() != zzqu.zza.zzd) goto L27;
            zzaaj r03 = zzpe.zza;
        L25:
            zzaaj r42 = r03;
            return new zzqp(this.zza, this.zzb, r42, this.zzc, null);
        L27:
            if (this.zza.zze() != zzqu.zza.zzc) goto L29;
        L36:
            r03 = zzpe.zza(this.zzc.intValue());
            goto L25
        L29:
            if (this.zza.zze() == zzqu.zza.zzb) goto L36;
            if (this.zza.zze() != zzqu.zza.zza) goto L35;
            r03 = zzpe.zzb(this.zzc.intValue());
            goto L25
        L35:
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.zza.zze())));
        L40:
            throw new GeneralSecurityException("Key size mismatch");
        L42:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
    }

    public /* synthetic */ zzqp(zzqu r12, zzaal r22, zzaaj r32, Integer r42, zzqr r52) {
        this(r12, r22, r32, r42);
    }

    public static zza zzc() {
        return new zza(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrk, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzqu) zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrk
    public final /* synthetic */ zzrn zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrk
    public final zzaaj zze() {
        return this.zzc;
    }

    public final zzaal zzf() {
        return this.zzb;
    }

    private zzqp(zzqu r12, zzaal r22, zzaaj r32, Integer r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
