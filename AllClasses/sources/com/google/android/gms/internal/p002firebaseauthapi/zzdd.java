package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzdd extends zzcw {
    private final zzdi zza;
    private final zzaal zzb;
    private final zzaal zzc;
    private final zzaaj zzd;
    private final Integer zze;

    public static class zza {
        private zzdi zza;
        private zzaal zzb;
        private zzaal zzc;
        private Integer zzd;

        public /* synthetic */ zza(zzdf r12) {
            this();
        }

        public final zza zza(zzaal r12) {
            this.zzb = r12;
            return this;
        }

        public final zza zzb(zzaal r12) {
            this.zzc = r12;
            return this;
        }

        private zza() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
        }

        public final zza zza(Integer r12) {
            this.zzd = r12;
            return this;
        }

        public final zza zza(zzdi r12) {
            this.zza = r12;
            return this;
        }

        public final zzdd zza() {
            zzdi r02 = this.zza;
            if (r02 == null) goto L47;
            if (this.zzb == null) goto L45;
            if (this.zzc == null) goto L45;
            if (r02.zzb() != this.zzb.zza()) goto L43;
            if (this.zza.zzc() != this.zzc.zza()) goto L41;
            if (this.zza.zza() == false) goto L20;
            if (this.zzd != null) goto L20;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L20:
            if (this.zza.zza() == true) goto L27;
            if (this.zzd == null) goto L27;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L27:
            if (this.zza.zzh() != zzdi.zzc.zzc) goto L31;
            zzaaj r03 = zzpe.zza;
        L29:
            zzaaj r52 = r03;
            return new zzdd(this.zza, this.zzb, this.zzc, r52, this.zzd, null);
        L31:
            if (this.zza.zzh() != zzdi.zzc.zzb) goto L34;
            r03 = zzpe.zza(this.zzd.intValue());
            goto L29
        L34:
            if (this.zza.zzh() != zzdi.zzc.zza) goto L39;
            r03 = zzpe.zzb(this.zzd.intValue());
            goto L29
        L39:
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.zza.zzh())));
        L41:
            throw new GeneralSecurityException("HMAC key size mismatch");
        L43:
            throw new GeneralSecurityException("AES key size mismatch");
        L45:
            throw new GeneralSecurityException("Cannot build without key material");
        L47:
            throw new GeneralSecurityException("Cannot build without parameters");
        }
    }

    public /* synthetic */ zzdd(zzdi r12, zzaal r22, zzaal r32, zzaaj r42, Integer r52, zzdf r6) {
        this(r12, r22, r32, r42, r52);
    }

    public static zza zze() {
        return new zza(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzdi) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final /* synthetic */ zzcy zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final zzaaj zzd() {
        return this.zzd;
    }

    public final zzaal zzf() {
        return this.zzb;
    }

    public final zzaal zzg() {
        return this.zzc;
    }

    private zzdd(zzdi r12, zzaal r22, zzaal r32, zzaaj r42, Integer r52) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
    }
}
