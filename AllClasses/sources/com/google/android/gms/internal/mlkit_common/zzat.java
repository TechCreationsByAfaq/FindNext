package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzat {
    Object[] zza;
    int zzb;
    zzas zzc;

    public zzat() {
        this.zza = new Object[8];
        this.zzb = 0;
    }

    public final zzat zza(Object r42, Object r52) {
        int r02 = this.zzb + 1;
        Object[] r12 = this.zza;
        int r22 = r12.length;
        int r03 = r02 + r02;
        if (r03 <= r22) goto L5;
        this.zza = Arrays.copyOf(r12, zzam.zza(r22, r03));
    L5:
        zzai.zza(r42, r52);
        Object[] r04 = this.zza;
        int r13 = this.zzb;
        int r23 = r13 + r13;
        r04[r23] = r42;
        r04[r23 + 1] = r52;
        this.zzb = r13 + 1;
        return this;
    }

    public final zzau zzb() {
        zzas r02 = this.zzc;
        if (r02 != null) goto L10;
        zzbc r03 = zzbc.zzg(this.zzb, this.zza, this);
        zzas r12 = this.zzc;
        if (r12 != null) goto L8;
        return r03;
    L8:
        throw r12.zza();
    L10:
        throw r02.zza();
    }
}
