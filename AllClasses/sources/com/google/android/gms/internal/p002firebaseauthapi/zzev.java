package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
public final class zzev extends zzcy {
    private final String zza;
    private final zza zzb;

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

    private zzev(String r12, zza r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public static zzev zza(String r12, zza r22) {
        return new zzev(r12, r22);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzev) == true) goto L5;
        return false;
    L5:
        zzev r43 = (zzev) r42;
        if (r43.zza.equals(this.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (r43.zzb.equals(this.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzev.class, this.zza, this.zzb});
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.zza + ", variant: " + String.valueOf(this.zzb) + ")";
    }

    public final zza zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        if (this.zzb == zza.zzb) goto L6;
        return true;
    L6:
        return false;
    }
}
