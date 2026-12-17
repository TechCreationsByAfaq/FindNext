package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzjf extends zzjj {
    private final int zza;
    private final zza zzb;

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
        private zza zzb;

        public /* synthetic */ zzb(zzji r12) {
            this();
        }

        public final zzb zza(int r42) {
            if (r42 != 32) goto L5;
        L11:
            this.zza = Integer.valueOf(r42);
            return this;
        L5:
            if (r42 == 48) goto L11;
            if (r42 == 64) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", new Object[]{Integer.valueOf(r42)}));
        }

        private zzb() {
            this.zza = null;
            this.zzb = zza.zzc;
        }

        public final zzb zza(zza r12) {
            this.zzb = r12;
            return this;
        }

        public final zzjf zza() {
            Integer r02 = this.zza;
            if (r02 == null) goto L11;
            if (this.zzb == null) goto L9;
            return new zzjf(r02.intValue(), this.zzb, null);
        L9:
            throw new GeneralSecurityException("Variant is not set");
        L11:
            throw new GeneralSecurityException("Key size is not set");
        }
    }

    public /* synthetic */ zzjf(int r12, zza r22, zzji r32) {
        this(r12, r22);
    }

    public static zzb zzc() {
        return new zzb(null);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzjf) == true) goto L5;
        return false;
    L5:
        zzjf r43 = (zzjf) r42;
        if (r43.zza == this.zza) goto L8;
    L11:
        return false;
    L8:
        if (r43.zzb != this.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzjf.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzb == zza.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zza zzd() {
        return this.zzb;
    }

    private zzjf(int r12, zza r22) {
        this.zza = r12;
        this.zzb = r22;
    }
}
