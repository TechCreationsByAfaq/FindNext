package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
public final class zzoi extends zzcb {
    private final zzqe zza;

    public zzoi(zzqe r12) {
        this.zza = r12;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzoi) == true) goto L5;
        return false;
    L5:
        zzqe r43 = ((zzoi) r42).zza;
        if (this.zza.zza().zzd().equals(r43.zza().zzd()) == true) goto L8;
    L13:
        return false;
    L8:
        if (this.zza.zza().zzf().equals(r43.zza().zzf()) == false) goto L13;
        if (this.zza.zza().zze().equals(r43.zza().zze()) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza.zza(), this.zza.zzc()});
    }

    public final String toString() {
        String r02 = this.zza.zza().zzf();
        int r12 = zzoh.zza[this.zza.zza().zzd().ordinal()];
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
        if (this.zza.zza().zzd() == zzxz.zzd) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzqe zzb() {
        return this.zza;
    }
}
