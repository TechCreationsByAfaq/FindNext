package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzdx extends zzcy {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final zza zzd;

    public static final class zza {
        public static final zza zza = null;
        public static final zza zzb = null;
        public static final zza zzc = null;
        private final String zzd;

        static {
            zza = new zza("TINK");
            zzb = new zza("CRUNCHY");
            zzc = new zza("NO_PREFIX");
        }

        private zza(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    public static final class zzb {
        private Integer zza;
        private Integer zzb;
        private Integer zzc;
        private zza zzd;

        public /* synthetic */ zzb(zzea r12) {
            this();
        }

        public final zzb zza(int r12) {
            this.zzb = 12;
            return this;
        }

        public final zzb zzb(int r42) {
            if (r42 != 16) goto L5;
        L11:
            this.zza = Integer.valueOf(r42);
            return this;
        L5:
            if (r42 == 24) goto L11;
            if (r42 == 32) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r42)}));
        }

        public final zzb zzc(int r12) {
            this.zzc = 16;
            return this;
        }

        private zzb() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = zza.zzc;
        }

        public final zzb zza(zza r12) {
            this.zzd = r12;
            return this;
        }

        public final zzdx zza() {
            Integer r02 = this.zza;
            if (r02 == null) goto L19;
            if (this.zzd == null) goto L17;
            if (this.zzb == null) goto L15;
            if (this.zzc == null) goto L13;
            return new zzdx(r02.intValue(), this.zzb.intValue(), this.zzc.intValue(), this.zzd, null);
        L13:
            throw new GeneralSecurityException("Tag size is not set");
        L15:
            throw new GeneralSecurityException("IV size is not set");
        L17:
            throw new GeneralSecurityException("Variant is not set");
        L19:
            throw new GeneralSecurityException("Key size is not set");
        }
    }

    public /* synthetic */ zzdx(int r12, int r22, int r32, zza r42, zzea r52) {
        this(r12, r22, r32, r42);
    }

    public static zzb zze() {
        return new zzb(null);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzdx) == true) goto L5;
        return false;
    L5:
        zzdx r43 = (zzdx) r42;
        if (r43.zza == this.zza) goto L8;
    L15:
        return false;
    L8:
        if (r43.zzb != this.zzb) goto L15;
        if (r43.zzc != this.zzc) goto L15;
        if (r43.zzd != this.zzd) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzdx.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), this.zzd});
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte IV, " + this.zzc + "-byte tag, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzd == zza.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final zza zzf() {
        return this.zzd;
    }

    private zzdx(int r12, int r22, int r32, zza r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
