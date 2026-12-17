package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdi;
import com.google.android.gms.internal.p002firebaseauthapi.zzdx;
import com.google.android.gms.internal.p002firebaseauthapi.zzjf;
import f5.f;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzkb extends zzlg {
    private static final Set<zzcb> zza = null;
    private final zzc zzb;
    private final zzb zzc;
    private final zze zzd;
    private final zzd zze;
    private final zzcb zzf;
    private final zzaaj zzg;

    public static final class zza {
        private zzc zza;
        private zzb zzb;
        private zze zzc;
        private zzcb zzd;
        private zzd zze;
        private zzaaj zzf;

        public /* synthetic */ zza(zzkf r12) {
            this();
        }

        public final zza zza(zzc r12) {
            this.zza = r12;
            return this;
        }

        private zza() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = zzd.zzc;
            this.zzf = null;
        }

        public final zza zza(zzcb r42) {
            if (zzkb.zzi().contains(r42) == false) goto L7;
            this.zzd = r42;
            return this;
        L7:
            throw new GeneralSecurityException(f.s("Invalid DEM parameters ", String.valueOf(r42), "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported."));
        }

        public final zza zza(zzb r12) {
            this.zzb = r12;
            return this;
        }

        public final zza zza(zze r12) {
            this.zzc = r12;
            return this;
        }

        public final zza zza(zzaaj r22) {
            if (r22.zza() != 0) goto L6;
            this.zzf = null;
            return this;
        L6:
            this.zzf = r22;
            return this;
        }

        public final zza zza(zzd r12) {
            this.zze = r12;
            return this;
        }

        public final zzkb zza() {
            zzc r02 = this.zza;
            if (r02 == null) goto L32;
            if (this.zzb == null) goto L30;
            if (this.zzd == null) goto L28;
            if (this.zze == null) goto L26;
            zzc r12 = zzc.zzd;
            if (r02 != r12) goto L13;
        L17:
            if (r02 != r12) goto L24;
            if (this.zzc == null) goto L24;
            throw new GeneralSecurityException("For Curve25519 point format must not be set");
        L24:
            return new zzkb(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
        L13:
            if (this.zzc != null) goto L17;
            throw new GeneralSecurityException("Point format is not set");
        L26:
            throw new GeneralSecurityException("Variant is not set");
        L28:
            throw new GeneralSecurityException("DEM parameters are not set");
        L30:
            throw new GeneralSecurityException("Hash type is not set");
        L32:
            throw new GeneralSecurityException("Elliptic curve type is not set");
        }
    }

    public static final class zzb {
        public static final zzb zza = null;
        public static final zzb zzb = null;
        public static final zzb zzc = null;
        public static final zzb zzd = null;
        public static final zzb zze = null;
        private final String zzf;

        static {
            zza = new zzb("SHA1");
            zzb = new zzb("SHA224");
            zzc = new zzb("SHA256");
            zzd = new zzb("SHA384");
            zze = new zzb("SHA512");
        }

        private zzb(String r12) {
            this.zzf = r12;
        }

        public final String toString() {
            return this.zzf;
        }
    }

    public static final class zzc {
        public static final zzc zza = null;
        public static final zzc zzb = null;
        public static final zzc zzc = null;
        public static final zzc zzd = null;
        private final String zze;

        static {
            zza = new zzc("NIST_P256");
            zzb = new zzc("NIST_P384");
            zzc = new zzc("NIST_P521");
            zzd = new zzc("X25519");
        }

        private zzc(String r12) {
            this.zze = r12;
        }

        public final String toString() {
            return this.zze;
        }
    }

    public static final class zzd {
        public static final zzd zza = null;
        public static final zzd zzb = null;
        public static final zzd zzc = null;
        private final String zzd;

        static {
            zza = new zzd("TINK");
            zzb = new zzd("CRUNCHY");
            zzc = new zzd("NO_PREFIX");
        }

        private zzd(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    public static final class zze {
        public static final zze zza = null;
        public static final zze zzb = null;
        public static final zze zzc = null;
        private final String zzd;

        static {
            zza = new zze("COMPRESSED");
            zzb = new zze("UNCOMPRESSED");
            zzc = new zze("LEGACY_UNCOMPRESSED");
        }

        private zze(String r12) {
            this.zzd = r12;
        }

        public final String toString() {
            return this.zzd;
        }
    }

    static {
        zza = (Set) zzql.zza(new zzkd());
    }

    public /* synthetic */ zzkb(zzc r12, zzb r22, zze r32, zzcb r42, zzd r52, zzaaj r6, zzkf r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    public static zza zzc() {
        return new zza(null);
    }

    public static /* bridge */ /* synthetic */ Set zzi() {
        return zza;
    }

    public static /* synthetic */ Set zzj() {
        HashSet r02 = new HashSet();
        zzdx.zzb r12 = zzdx.zze().zza(12).zzb(16).zzc(16);
        zzdx.zza r42 = zzdx.zza.zzc;
        r02.add(r12.zza(r42).zza());
        r02.add(zzdx.zze().zza(12).zzb(32).zzc(16).zza(r42).zza());
        zzdi.zzb r13 = zzdi.zzf().zza(16).zzb(32).zzd(16).zzc(16);
        zzdi.zza r43 = zzdi.zza.zzc;
        zzdi.zzb r14 = r13.zza(r43);
        zzdi.zzc r52 = zzdi.zzc.zzc;
        r02.add(r14.zza(r52).zza());
        r02.add(zzdi.zzf().zza(32).zzb(32).zzd(32).zzc(16).zza(r43).zza(r52).zza());
        r02.add(zzge.zzc());
        r02.add(zzjf.zzc().zza(64).zza(zzjf.zza.zzc).zza());
        return Collections.unmodifiableSet(r02);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzkb) == true) goto L5;
        return false;
    L5:
        zzkb r43 = (zzkb) r42;
        if (Objects.equals(r43.zzb, this.zzb) == true) goto L8;
    L19:
        return false;
    L8:
        if (Objects.equals(r43.zzc, this.zzc) == false) goto L19;
        if (Objects.equals(r43.zzd, this.zzd) == false) goto L19;
        if (Objects.equals(r43.zzf, this.zzf) == false) goto L19;
        if (Objects.equals(r43.zze, this.zze) == false) goto L19;
        if (Objects.equals(r43.zzg, this.zzg) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzkb.class, this.zzb, this.zzc, this.zzd, this.zzf, this.zze, this.zzg});
    }

    public final String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", new Object[]{this.zzb, this.zzc, this.zzd, this.zzf, this.zze, this.zzg});
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zze == zzd.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzcb zzb() {
        return this.zzf;
    }

    public final zzc zzd() {
        return this.zzb;
    }

    public final zzb zze() {
        return this.zzc;
    }

    public final zze zzf() {
        return this.zzd;
    }

    public final zzd zzg() {
        return this.zze;
    }

    public final zzaaj zzh() {
        return this.zzg;
    }

    private zzkb(zzc r12, zzb r22, zze r32, zzcb r42, zzd r52, zzaaj r6) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        this.zzf = r42;
        this.zze = r52;
        this.zzg = r6;
    }
}
