package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.common.api.f;
import java.util.Arrays;

/* loaded from: classes.dex */
class zzj extends zzk {
    Object[] zza;
    int zzb;
    boolean zzc;

    public zzj(int r12) {
        this.zza = new Object[4];
        this.zzb = 0;
    }

    private final void zzb(int r52) {
        Object[] r02 = this.zza;
        int r12 = r02.length;
        if (r12 >= r52) goto L12;
        int r13 = (r12 + (r12 >> 1)) + 1;
        if (r13 >= r52) goto L7;
        int r53 = Integer.highestOneBit(r52 - 1);
        r13 = r53 + r53;
    L7:
        if (r13 >= 0) goto L9;
        r13 = f.API_PRIORITY_OTHER;
    L9:
        this.zza = Arrays.copyOf(r02, r13);
        this.zzc = false;
        return;
    L12:
        if (this.zzc == false) goto L15;
        this.zza = (Object[]) r02.clone();
        this.zzc = false;
        return;
    }

    public final zzj zza(Object r42) {
        r42.getClass();
        zzb(this.zzb + 1);
        Object[] r02 = this.zza;
        int r12 = this.zzb;
        this.zzb = r12 + 1;
        r02[r12] = r42;
        return this;
    }
}
