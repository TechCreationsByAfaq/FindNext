package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import f5.f;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzqu extends zzrn {
    private final int zza;
    private final int zzb;
    private final zza zzc;

    public static final class zza {
        public static final zza zza = null;
        public static final zza zzb = null;
        public static final zza zzc = null;
        public static final zza zzd = null;
        private final String zze;

        static {
            zza = new zza("TINK");
            zzb = new zza("CRUNCHY");
            zzc = new zza("LEGACY");
            zzd = new zza("NO_PREFIX");
        }

        private zza(String r12) {
            this.zze = r12;
        }

        public final String toString() {
            return this.zze;
        }
    }

    public static final class zzb {
        private Integer zza;
        private Integer zzb;
        private zza zzc;

        public /* synthetic */ zzb(zzqx r12) {
            this();
        }

        public final zzb zza(int r42) {
            if (r42 != 16) goto L5;
        L9:
            this.zza = Integer.valueOf(r42);
            return this;
        L5:
            if (r42 == 32) goto L9;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(r42 << 3)}));
        }

        public final zzb zzb(int r32) {
            if (r32 < 10) goto L9;
            if (16 < r32) goto L9;
            this.zzb = Integer.valueOf(r32);
            return this;
        L9:
            throw new GeneralSecurityException(f.q(r32, "Invalid tag size for AesCmacParameters: "));
        }

        private zzb() {
            this.zza = null;
            this.zzb = null;
            this.zzc = zza.zzd;
        }

        public final zzb zza(zza r12) {
            this.zzc = r12;
            return this;
        }

        public final zzqu zza() {
            Integer r02 = this.zza;
            if (r02 == null) goto L15;
            if (this.zzb == null) goto L13;
            if (this.zzc == null) goto L11;
            return new zzqu(r02.intValue(), this.zzb.intValue(), this.zzc, null);
        L11:
            throw new GeneralSecurityException("variant not set");
        L13:
            throw new GeneralSecurityException("tag size not set");
        L15:
            throw new GeneralSecurityException("key size not set");
        }
    }

    public /* synthetic */ zzqu(int r12, int r22, zza r32, zzqx r42) {
        this(r12, r22, r32);
    }

    public static zzb zzd() {
        return new zzb(null);
    }

    private final int zzf() {
        zza r02 = this.zzc;
        if (r02 != zza.zzd) goto L7;
        return this.zzb;
    L7:
        if (r02 != zza.zza) goto L12;
        int r03 = this.zzb;
    L10:
        return r03 + 5;
    L12:
        if (r02 != zza.zzb) goto L15;
        r03 = this.zzb;
        goto L10
    L15:
        if (r02 != zza.zzc) goto L18;
        r03 = this.zzb;
        goto L10
    L18:
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzqu) == true) goto L5;
        return false;
    L5:
        zzqu r43 = (zzqu) r42;
        if (r43.zza == this.zza) goto L8;
    L13:
        return false;
    L8:
        if (r43.zzf() != zzf()) goto L13;
        if (r43.zzc != this.zzc) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzqu.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc});
    }

    public final String toString() {
        String r02 = String.valueOf(this.zzc);
        int r12 = this.zzb;
        int r22 = this.zza;
        StringBuilder r32 = new StringBuilder("AES-CMAC Parameters (variant: ");
        r32.append(r02);
        r32.append(", ");
        r32.append(r12);
        r32.append("-byte tags, and ");
        return AbstractC0028w.p(r32, r22, "-byte key)");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzc == zza.zzd) goto L6;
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

    public final zza zze() {
        return this.zzc;
    }

    private zzqu(int r12, int r22, zza r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }
}
