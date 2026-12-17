package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzao extends zzal {
    public zzao() {
        super(4);
    }

    public final zzao zzb(Object r52) {
        r52.getClass();
        int r02 = this.zzb + 1;
        Object[] r12 = this.zza;
        int r22 = r12.length;
        if (r22 >= r02) goto L6;
        this.zza = Arrays.copyOf(r12, zzam.zza(r22, r02));
        this.zzc = false;
    L8:
        Object[] r03 = this.zza;
        int r13 = this.zzb;
        this.zzb = r13 + 1;
        r03[r13] = r52;
        return this;
    L6:
        if (this.zzc == false) goto L8;
        this.zza = (Object[]) r12.clone();
        this.zzc = false;
        goto L8
    }

    public final zzar zzc() {
        this.zzc = true;
        return zzar.zzg(this.zza, this.zzb);
    }
}
