package com.google.android.gms.internal.common;

import com.google.android.gms.common.api.f;
import java.util.Arrays;

/* loaded from: classes.dex */
class zzaa extends zzab {
    Object[] zza;
    int zzb;
    boolean zzc;

    public zzaa(int r12) {
        this.zza = new Object[4];
        this.zzb = 0;
    }

    public final zzaa zza(Object r52) {
        r52.getClass();
        int r02 = this.zza.length;
        int r12 = this.zzb;
        int r22 = r12 + 1;
        if (r22 < 0) goto L18;
        if (r22 > r02) goto L6;
        int r32 = r02;
    L11:
        if (r32 <= r02) goto L13;
    L14:
        this.zza = Arrays.copyOf(this.zza, r32);
        this.zzc = false;
    L15:
        Object[] r03 = this.zza;
        int r13 = this.zzb;
        this.zzb = r13 + 1;
        r03[r13] = r52;
        return this;
    L13:
        if (this.zzc == false) goto L15;
    L6:
        r32 = ((r02 >> 1) + r02) + 1;
        if (r32 >= r22) goto L9;
        int r14 = Integer.highestOneBit(r12);
        r32 = r14 + r14;
    L9:
        if (r32 >= 0) goto L11;
        r32 = f.API_PRIORITY_OTHER;
        goto L11
    L18:
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }
}
