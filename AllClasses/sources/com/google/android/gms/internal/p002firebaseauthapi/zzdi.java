package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzdi extends zzcy {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzc zze;
    private final zza zzf;

    public static final class zza {
        public static final zza zza = null;
        public static final zza zzb = null;
        public static final zza zzc = null;
        public static final zza zzd = null;
        public static final zza zze = null;
        private final String zzf;

        static {
            zza = new zza("SHA1");
            zzb = new zza("SHA224");
            zzc = new zza("SHA256");
            zzd = new zza("SHA384");
            zze = new zza("SHA512");
        }

        private zza(String r12) {
            this.zzf = r12;
        }

        public final String toString() {
            return this.zzf;
        }
    }

    public static final class zzb {
        private Integer zza;
        private Integer zzb;
        private Integer zzc;
        private Integer zzd;
        private zza zze;
        private zzc zzf;

        public /* synthetic */ zzb(zzdk r12) {
            this();
        }

        public final zzb zza(int r42) {
            if (r42 != 16) goto L5;
        L11:
            this.zza = Integer.valueOf(r42);
            return this;
        L5:
            if (r42 == 24) goto L11;
            if (r42 == 32) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r42)}));
        }

        public final zzb zzb(int r42) {
            if (r42 < 16) goto L7;
            this.zzb = Integer.valueOf(r42);
            return this;
        L7:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", new Object[]{Integer.valueOf(r42)}));
        }

        public final zzb zzc(int r42) {
            if (r42 < 12) goto L9;
            if (r42 > 16) goto L9;
            this.zzc = Integer.valueOf(r42);
            return this;
        L9:
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", new Object[]{Integer.valueOf(r42)}));
        }

        public final zzb zzd(int r42) {
            if (r42 < 10) goto L7;
            this.zzd = Integer.valueOf(r42);
            return this;
        L7:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(r42)}));
        }

        private zzb() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzf = zzc.zzc;
        }

        public final zzb zza(zza r12) {
            this.zze = r12;
            return this;
        }

        public final zzb zza(zzc r12) {
            this.zzf = r12;
            return this;
        }

        public final zzdi zza() {
            if (this.zza == null) goto L63;
            if (this.zzb == null) goto L61;
            if (this.zzc == null) goto L59;
            Integer r22 = this.zzd;
            if (r22 == null) goto L57;
            if (this.zze == null) goto L55;
            if (this.zzf == null) goto L53;
            int r32 = r22.intValue();
            zza r42 = this.zze;
            if (r42 != zza.zza) goto L22;
            if (r32 <= 20) goto L47;
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{r22}));
        L47:
            return new zzdi(this.zza.intValue(), this.zzb.intValue(), this.zzc.intValue(), this.zzd.intValue(), this.zzf, this.zze, null);
        L22:
            if (r42 != zza.zzb) goto L29;
            if (r32 <= 28) goto L47;
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{r22}));
        L29:
            if (r42 != zza.zzc) goto L36;
            if (r32 <= 32) goto L47;
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{r22}));
        L36:
            if (r42 != zza.zzd) goto L43;
            if (r32 <= 48) goto L47;
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{r22}));
        L43:
            if (r42 != zza.zze) goto L51;
            if (r32 <= 64) goto L47;
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{r22}));
        L51:
            throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
        L53:
            throw new GeneralSecurityException("variant is not set");
        L55:
            throw new GeneralSecurityException("hash type is not set");
        L57:
            throw new GeneralSecurityException("tag size is not set");
        L59:
            throw new GeneralSecurityException("iv size is not set");
        L61:
            throw new GeneralSecurityException("HMAC key size is not set");
        L63:
            throw new GeneralSecurityException("AES key size is not set");
        }
    }

    public static final class zzc {
        public static final zzc zza = null;
        public static final zzc zzb = null;
        public static final zzc zzc = null;
        private final String zzd;

        static {
            zza = new zzc("TINK");
            zzb = new zzc("CRUNCHY");
            zzc = new zzc("NO_PREFIX");
        }

        private zzc(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    public /* synthetic */ zzdi(int r12, int r22, int r32, int r42, zzc r52, zza r6, zzdk r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    public static zzb zzf() {
        return new zzb(null);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzdi) == true) goto L5;
        return false;
    L5:
        zzdi r43 = (zzdi) r42;
        if (r43.zza == this.zza) goto L8;
    L19:
        return false;
    L8:
        if (r43.zzb != this.zzb) goto L19;
        if (r43.zzc != this.zzc) goto L19;
        if (r43.zzd != this.zzd) goto L19;
        if (r43.zze != this.zze) goto L19;
        if (r43.zzf != this.zzf) goto L19;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzdi.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf});
    }

    public final String toString() {
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zze) + ", hashType: " + String.valueOf(this.zzf) + ", " + this.zzc + "-byte IV, and " + this.zzd + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zze == zzc.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zza zzg() {
        return this.zzf;
    }

    public final zzc zzh() {
        return this.zze;
    }

    private zzdi(int r12, int r22, int r32, int r42, zzc r52, zza r6) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
    }
}
