package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzfz extends zzcy {
    private final zza zza;
    private final int zzb;

    public static final class zza {
        public static final zza zza = null;
        public static final zza zzb = null;
        private final String zzc;

        static {
            zza = new zza("TINK");
            zzb = new zza("NO_PREFIX");
        }

        private zza(String r12) {
            this.zzc = r12;
        }

        public final String toString() {
            return this.zzc;
        }
    }

    private zzfz(zza r12, int r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public static zzfz zza(zza r12, int r22) {
        if (r22 < 8) goto L9;
        if (r22 > 12) goto L9;
        return new zzfz(r12, r22);
    L9:
        throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzfz) == true) goto L5;
        return false;
    L5:
        zzfz r43 = (zzfz) r42;
        if (r43.zza == this.zza) goto L8;
    L11:
        return false;
    L8:
        if (r43.zzb != this.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzfz.class, this.zza, Integer.valueOf(this.zzb)});
    }

    public final String toString() {
        return "X-AES-GCM Parameters (variant: " + String.valueOf(this.zza) + "salt_size_bytes: " + this.zzb + ")";
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zza zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zza == zza.zzb) goto L6;
        return true;
    L6:
        return false;
    }
}
