package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzeg extends zzcy {
    private final int zza;
    private final zzb zzb;

    public static final class zza {
        private Integer zza;
        private zzb zzb;

        public /* synthetic */ zza(zzeh r12) {
            this();
        }

        public final zza zza(int r42) {
            if (r42 != 16) goto L5;
        L9:
            this.zza = Integer.valueOf(r42);
            return this;
        L5:
            if (r42 == 32) goto L9;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r42)}));
        }

        private zza() {
            this.zza = null;
            this.zzb = zzb.zzc;
        }

        public final zza zza(zzb r12) {
            this.zzb = r12;
            return this;
        }

        public final zzeg zza() {
            Integer r02 = this.zza;
            if (r02 == null) goto L11;
            if (this.zzb == null) goto L9;
            return new zzeg(r02.intValue(), this.zzb, null);
        L9:
            throw new GeneralSecurityException("Variant is not set");
        L11:
            throw new GeneralSecurityException("Key size is not set");
        }
    }

    public static final class zzb {
        public static final zzb zza = null;
        public static final zzb zzb = null;
        public static final zzb zzc = null;
        private final String zzd;

        static {
            zza = new zzb("TINK");
            zzb = new zzb("CRUNCHY");
            zzc = new zzb("NO_PREFIX");
        }

        private zzb(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    public /* synthetic */ zzeg(int r12, zzb r22, zzeh r32) {
        this(r12, r22);
    }

    public static zza zzc() {
        return new zza(null);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzeg) == true) goto L5;
        return false;
    L5:
        zzeg r43 = (zzeg) r42;
        if (r43.zza == this.zza) goto L8;
    L11:
        return false;
    L8:
        if (r43.zzb != this.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzeg.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzb == zzb.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzb zzd() {
        return this.zzb;
    }

    private zzeg(int r12, zzb r22) {
        this.zza = r12;
        this.zzb = r22;
    }
}
