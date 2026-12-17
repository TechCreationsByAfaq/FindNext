package com.google.android.gms.internal.mlkit_code_scanner;

import com.google.android.gms.common.api.f;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzm extends zzj {
    public zzm() {
        super(4);
    }

    public final zzm zza(Object r7) {
        r7.getClass();
        int r02 = this.zzb;
        int r12 = r02 + 1;
        Object[] r22 = this.zza;
        int r32 = r22.length;
        if (r32 >= r12) goto L11;
        int r33 = (r32 + (r32 >> 1)) + 1;
        if (r33 >= r12) goto L7;
        int r03 = Integer.highestOneBit(r02);
        r33 = r03 + r03;
    L7:
        if (r33 >= 0) goto L9;
        r33 = f.API_PRIORITY_OTHER;
    L9:
        this.zza = Arrays.copyOf(r22, r33);
        this.zzc = false;
    L13:
        Object[] r04 = this.zza;
        int r13 = this.zzb;
        this.zzb = r13 + 1;
        r04[r13] = r7;
        return this;
    L11:
        if (this.zzc == false) goto L13;
        this.zza = (Object[]) r22.clone();
        this.zzc = false;
        goto L13
    }

    public final zzp zzb() {
        this.zzc = true;
        return zzp.zzg(this.zza, this.zzb);
    }
}
