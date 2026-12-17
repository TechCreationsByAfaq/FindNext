package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzmd {
    private final zzlz zza;
    private final zzmb zzb;
    private final zzmb zzc;
    private final Boolean zzd;

    public /* synthetic */ zzmd(zzma r12, zzmc r22) {
        this.zza = zzma.zza(r12);
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof zzmd) == true) goto L9;
        return false;
    L9:
        if (I.j(this.zza, ((zzmd) r42).zza) == true) goto L11;
    L17:
        return false;
    L11:
        if (I.j(null, null) == false) goto L17;
        if (I.j(null, null) == false) goto L17;
        if (I.j(null, null) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, null, null, null});
    }

    public final zzlz zza() {
        return this.zza;
    }
}
