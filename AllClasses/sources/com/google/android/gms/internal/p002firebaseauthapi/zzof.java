package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzof extends zzbi {
    private final zzqb zza;

    public static class zza extends zzcb {
        private final String zza;
        private final zzxz zzb;

        public /* synthetic */ zza(String r12, zzxz r22, zzog r32) {
            this(r12, r22);
        }

        public final String toString() {
            String r02 = this.zza;
            int r12 = zzoe.zza[this.zzb.ordinal()];
            if (r12 != 1) goto L5;
            String r13 = "TINK";
        L16:
            return "(typeUrl=" + r02 + ", outputPrefixType=" + r13 + ")";
        L5:
            if (r12 != 2) goto L7;
            r13 = "LEGACY";
            goto L16
        L7:
            if (r12 != 3) goto L9;
            r13 = "RAW";
            goto L16
        L9:
            if (r12 == 4) goto L11;
            r13 = "UNKNOWN";
            goto L16
        L11:
            r13 = "CRUNCHY";
            goto L16
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
        public final boolean zza() {
            if (this.zzb == zzxz.zzd) goto L6;
            return true;
        L6:
            return false;
        }

        private zza(String r12, zzxz r22) {
            this.zza = r12;
            this.zzb = r22;
        }
    }

    public zzof(zzqb r12, zzch r22) {
        zza(r12, r22);
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final zzcb zza() {
        return new zza(this.zza.zzf(), this.zza.zzb(), null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zza.zze();
    }

    public final zzaaj zzc() {
        zzqb r02 = this.zza;
        if (r02.zzb().equals(zzxz.zzd) == false) goto L7;
        return zzaaj.zza(new byte[0]);
    L7:
        if (r02.zzb().equals(zzxz.zzb) == false) goto L11;
        return zzpe.zzb(r02.zze().intValue());
    L11:
        if (r02.zzb().equals(zzxz.zzc) == true) goto L18;
        if (r02.zzb().equals(zzxz.zze) == true) goto L18;
        throw new GeneralSecurityException("Unknown output prefix type");
    L18:
        return zzpe.zza(r02.zze().intValue());
    }

    public final zzqb zza(zzch r22) {
        zza(this.zza, r22);
        return this.zza;
    }

    private static void zza(zzqb r12, zzch r22) {
        int r13 = zzoe.zzb[r12.zza().ordinal()];
        if (r13 != 1) goto L5;
    L7:
        zzch.zza(r22);
        return;
    L5:
        if (r13 == 2) goto L7;
    }
}
