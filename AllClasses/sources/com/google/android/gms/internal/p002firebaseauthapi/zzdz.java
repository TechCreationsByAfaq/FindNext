package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzeg;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzdz extends zzcw {
    private final zzeg zza;
    private final zzaal zzb;
    private final zzaaj zzc;
    private final Integer zzd;

    public static class zza {
        private zzeg zza;
        private zzaal zzb;
        private Integer zzc;

        public /* synthetic */ zza(zzeb r12) {
            this();
        }

        public final zza zza(Integer r12) {
            this.zzc = r12;
            return this;
        }

        private zza() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
        }

        public final zza zza(zzaal r12) {
            this.zzb = r12;
            return this;
        }

        public final zza zza(zzeg r12) {
            this.zza = r12;
            return this;
        }

        public final zzdz zza() {
            zzeg r02 = this.zza;
            if (r02 == null) goto L39;
            if (this.zzb == null) goto L39;
            if (r02.zzb() != this.zzb.zza()) goto L37;
            if (this.zza.zza() == false) goto L16;
            if (this.zzc != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.zza.zza() == true) goto L23;
            if (this.zzc == null) goto L23;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            if (this.zza.zzd() != zzeg.zzb.zzc) goto L27;
            zzaaj r03 = zzpe.zza;
        L25:
            zzaaj r42 = r03;
            return new zzdz(this.zza, this.zzb, r42, this.zzc, null);
        L27:
            if (this.zza.zzd() != zzeg.zzb.zzb) goto L30;
            r03 = zzpe.zza(this.zzc.intValue());
            goto L25
        L30:
            if (this.zza.zzd() != zzeg.zzb.zza) goto L35;
            r03 = zzpe.zzb(this.zzc.intValue());
            goto L25
        L35:
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
        L37:
            throw new GeneralSecurityException("Key size mismatch");
        L39:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
    }

    public /* synthetic */ zzdz(zzeg r12, zzaal r22, zzaaj r32, Integer r42, zzeb r52) {
        this(r12, r22, r32, r42);
    }

    public static zza zze() {
        return new zza(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzeg) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final /* synthetic */ zzcy zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final zzaaj zzd() {
        return this.zzc;
    }

    public final zzaal zzf() {
        return this.zzb;
    }

    private zzdz(zzeg r12, zzaal r22, zzaaj r32, Integer r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
