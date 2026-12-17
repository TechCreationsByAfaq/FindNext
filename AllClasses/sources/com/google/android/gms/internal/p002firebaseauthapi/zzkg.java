package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzkg extends zzlg {
    private final zzf zza;
    private final zzc zzb;
    private final zzb zzc;
    private final zze zzd;

    public static class zza {
        private final String zza;
        private final int zzb;

        public /* synthetic */ zza(String r12, int r22, zzkj r32) {
            this(r12, r22);
        }

        public String toString() {
            return String.format("%s(0x%04x)", new Object[]{this.zza, Integer.valueOf(this.zzb)});
        }

        private zza(String r12, int r22) {
            this.zza = r12;
            this.zzb = r22;
        }
    }

    public static final class zzb extends zza {
        public static final zzb zza = null;
        public static final zzb zzb = null;
        public static final zzb zzc = null;

        static {
            zza = new zzb("AES_128_GCM", 1);
            zzb = new zzb("AES_256_GCM", 2);
            zzc = new zzb("CHACHA20_POLY1305", 3);
        }

        private zzb(String r22, int r32) {
            super(r22, r32, null);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzkg.zza
        public final /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public static final class zzc extends zza {
        public static final zzc zza = null;
        public static final zzc zzb = null;
        public static final zzc zzc = null;

        static {
            zza = new zzc("HKDF_SHA256", 1);
            zzb = new zzc("HKDF_SHA384", 2);
            zzc = new zzc("HKDF_SHA512", 3);
        }

        private zzc(String r22, int r32) {
            super(r22, r32, null);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzkg.zza
        public final /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public static final class zzd {
        private zzf zza;
        private zzc zzb;
        private zzb zzc;
        private zze zzd;

        public /* synthetic */ zzd(zzkj r12) {
            this();
        }

        public final zzd zza(zzb r12) {
            this.zzc = r12;
            return this;
        }

        private zzd() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = zze.zzc;
        }

        public final zzd zza(zzc r12) {
            this.zzb = r12;
            return this;
        }

        public final zzd zza(zzf r12) {
            this.zza = r12;
            return this;
        }

        public final zzd zza(zze r12) {
            this.zzd = r12;
            return this;
        }

        public final zzkg zza() {
            zzf r12 = this.zza;
            if (r12 == null) goto L19;
            zzc r22 = this.zzb;
            if (r22 == null) goto L17;
            zzb r32 = this.zzc;
            if (r32 == null) goto L15;
            zze r42 = this.zzd;
            if (r42 == null) goto L13;
            return new zzkg(r12, r22, r32, r42, null);
        L13:
            throw new GeneralSecurityException("HPKE variant is not set");
        L15:
            throw new GeneralSecurityException("HPKE AEAD parameter is not set");
        L17:
            throw new GeneralSecurityException("HPKE KDF parameter is not set");
        L19:
            throw new GeneralSecurityException("HPKE KEM parameter is not set");
        }
    }

    public static final class zze {
        public static final zze zza = null;
        public static final zze zzb = null;
        public static final zze zzc = null;
        private final String zzd;

        static {
            zza = new zze("TINK");
            zzb = new zze("CRUNCHY");
            zzc = new zze("NO_PREFIX");
        }

        private zze(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    public static final class zzf extends zza {
        public static final zzf zza = null;
        public static final zzf zzb = null;
        public static final zzf zzc = null;
        public static final zzf zzd = null;

        static {
            zza = new zzf("DHKEM_P256_HKDF_SHA256", 16);
            zzb = new zzf("DHKEM_P384_HKDF_SHA384", 17);
            zzc = new zzf("DHKEM_P521_HKDF_SHA512", 18);
            zzd = new zzf("DHKEM_X25519_HKDF_SHA256", 32);
        }

        private zzf(String r22, int r32) {
            super(r22, r32, null);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzkg.zza
        public final /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public /* synthetic */ zzkg(zzf r12, zzc r22, zzb r32, zze r42, zzkj r52) {
        this(r12, r22, r32, r42);
    }

    public static zzd zzc() {
        return new zzd(null);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzkg) == true) goto L5;
        return false;
    L5:
        zzkg r43 = (zzkg) r42;
        if (this.zza == r43.zza) goto L8;
    L15:
        return false;
    L8:
        if (this.zzb != r43.zzb) goto L15;
        if (this.zzc != r43.zzc) goto L15;
        if (this.zzd != r43.zzd) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzkg.class, this.zza, this.zzb, this.zzc, this.zzd});
    }

    public final String toString() {
        return "HPKE Parameters (Variant: " + String.valueOf(this.zzd) + ", KemId: " + String.valueOf(this.zza) + ", KdfId: " + String.valueOf(this.zzb) + ", AeadId: " + String.valueOf(this.zzc) + ")";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzd == zze.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzb zzb() {
        return this.zzc;
    }

    public final zzc zzd() {
        return this.zzb;
    }

    public final zzf zze() {
        return this.zza;
    }

    public final zze zzf() {
        return this.zzd;
    }

    private zzkg(zzf r12, zzc r22, zzb r32, zze r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
