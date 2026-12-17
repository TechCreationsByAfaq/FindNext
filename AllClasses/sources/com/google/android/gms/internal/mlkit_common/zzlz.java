package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzlz {
    private final String zza;
    private final String zzb;
    private final zzlx zzc;
    private final String zzd;
    private final String zze;
    private final zzlw zzf;
    private final Long zzg;
    private final Boolean zzh;
    private final Boolean zzi;

    public /* synthetic */ zzlz(zzlv r22, zzly r32) {
        this.zza = zzlv.zzi(r22);
        this.zzb = null;
        this.zzc = zzlv.zzf(r22);
        this.zzd = null;
        this.zze = zzlv.zzh(r22);
        this.zzf = zzlv.zze(r22);
        this.zzg = null;
        this.zzh = null;
        this.zzi = null;
    }

    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzlz) == true) goto L8;
        return false;
    L8:
        zzlz r62 = (zzlz) r6;
        if (I.j(this.zza, r62.zza) == true) goto L11;
    L27:
        return false;
    L11:
        if (I.j(null, null) == false) goto L27;
        if (I.j(this.zzc, r62.zzc) == false) goto L27;
        if (I.j(null, null) == false) goto L27;
        if (I.j(this.zze, r62.zze) == false) goto L27;
        if (I.j(this.zzf, r62.zzf) == false) goto L27;
        if (I.j(null, null) == false) goto L27;
        if (I.j(null, null) == false) goto L27;
        if (I.j(null, null) == false) goto L27;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null});
    }

    public final zzlw zza() {
        return this.zzf;
    }

    public final zzlx zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zze;
    }

    public final String zzd() {
        return this.zza;
    }
}
