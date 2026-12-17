package com.google.android.gms.internal.common;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzad extends zzaa {
    public zzad() {
        super(4);
    }

    public final zzad zzb(Object r12) {
        zza(r12);
        return this;
    }

    public final zzad zzc(Iterator r22) {
    L3:
        if (r22.hasNext() == false) goto L5;
        zza(r22.next());
        goto L3
    L5:
        return this;
    }

    public final zzah zzd() {
        this.zzc = true;
        return zzah.zzq(this.zza, this.zzb);
    }

    public zzad(int r12) {
        super(4);
    }
}
