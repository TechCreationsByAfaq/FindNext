package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzge extends zzcy {
    private final zza zza;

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

    private zzge(zza r12) {
        this.zza = r12;
    }

    public static zzge zza(zza r12) {
        return new zzge(r12);
    }

    public static zzge zzc() {
        return new zzge(zza.zzc);
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof zzge) == true) goto L6;
        return false;
    L6:
        if (((zzge) r32).zza != this.zza) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzge.class, this.zza});
    }

    public final String toString() {
        return f.s("XChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.zza), ")");
    }

    public final zza zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zza == zza.zzc) goto L6;
        return true;
    L6:
        return false;
    }
}
