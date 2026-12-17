package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzfc extends zzcy {
    private final zzc zza;
    private final String zzb;
    private final zza zzc;
    private final zzcy zzd;

    public static final class zza {
        public static final zza zza = null;
        public static final zza zzb = null;
        public static final zza zzc = null;
        public static final zza zzd = null;
        public static final zza zze = null;
        public static final zza zzf = null;
        private final String zzg;

        static {
            zza = new zza("ASSUME_AES_GCM");
            zzb = new zza("ASSUME_XCHACHA20POLY1305");
            zzc = new zza("ASSUME_CHACHA20POLY1305");
            zzd = new zza("ASSUME_AES_CTR_HMAC");
            zze = new zza("ASSUME_AES_EAX");
            zzf = new zza("ASSUME_AES_GCM_SIV");
        }

        private zza(String r12) {
            this.zzg = r12;
        }

        public final String toString() {
            return this.zzg;
        }
    }

    public static class zzb {
        private zzc zza;
        private String zzb;
        private zza zzc;
        private zzcy zzd;

        private zzb() {
        }

        public final zzb zza(zzcy r12) {
            this.zzd = r12;
            return this;
        }

        public /* synthetic */ zzb(zzfe r12) {
            this();
        }

        public final zzb zza(zza r12) {
            this.zzc = r12;
            return this;
        }

        public final zzb zza(String r12) {
            this.zzb = r12;
            return this;
        }

        public final zzb zza(zzc r12) {
            this.zza = r12;
            return this;
        }

        public final zzfc zza() {
            if (this.zza != null) goto L6;
            this.zza = zzc.zzb;
        L6:
            if (this.zzb == null) goto L53;
            if (this.zzc == null) goto L51;
            zzcy r02 = this.zzd;
            if (r02 == null) goto L49;
            if (r02.zza() == true) goto L47;
            zza r03 = this.zzc;
            zzcy r12 = this.zzd;
            if (r03.equals(zza.zza) == false) goto L19;
            if ((r12 instanceof zzdx) == false) goto L19;
        L43:
            return new zzfc(this.zza, this.zzb, this.zzc, this.zzd, null);
        L19:
            if (r03.equals(zza.zzc) == false) goto L24;
            if ((r12 instanceof zzem) == true) goto L43;
        L24:
            if (r03.equals(zza.zzb) == false) goto L29;
            if ((r12 instanceof zzge) == true) goto L43;
        L29:
            if (r03.equals(zza.zzd) == false) goto L34;
            if ((r12 instanceof zzdi) == true) goto L43;
        L34:
            if (r03.equals(zza.zze) == false) goto L39;
            if ((r12 instanceof zzdq) == true) goto L43;
        L39:
            if (r03.equals(zza.zzf) == false) goto L45;
            if ((r12 instanceof zzeg) == true) goto L43;
        L45:
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.zzc.toString() + " when new keys are picked according to " + String.valueOf(this.zzd) + ".");
        L47:
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        L49:
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        L51:
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        L53:
            throw new GeneralSecurityException("kekUri must be set");
        }
    }

    public static final class zzc {
        public static final zzc zza = null;
        public static final zzc zzb = null;
        private final String zzc;

        static {
            zza = new zzc("TINK");
            zzb = new zzc("NO_PREFIX");
        }

        private zzc(String r12) {
            this.zzc = r12;
        }

        public final String toString() {
            return this.zzc;
        }
    }

    public /* synthetic */ zzfc(zzc r12, String r22, zza r32, zzcy r42, zzfe r52) {
        this(r12, r22, r32, r42);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzfc) == true) goto L5;
        return false;
    L5:
        zzfc r43 = (zzfc) r42;
        if (r43.zzc.equals(this.zzc) == true) goto L8;
    L15:
        return false;
    L8:
        if (r43.zzd.equals(this.zzd) == false) goto L15;
        if (r43.zzb.equals(this.zzb) == false) goto L15;
        if (r43.zza.equals(this.zza) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzfc.class, this.zzb, this.zzc, this.zzd, this.zza});
    }

    public final String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.zzb + ", dekParsingStrategy: " + String.valueOf(this.zzc) + ", dekParametersForNewKeys: " + String.valueOf(this.zzd) + ", variant: " + String.valueOf(this.zza) + ")";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zza == zzc.zzb) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzcy zzb() {
        return this.zzd;
    }

    public final zzc zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzb;
    }

    private zzfc(zzc r12, String r22, zza r32, zzcy r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }
}
