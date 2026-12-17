package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class zzej {
    private final String zza;
    private final long zzb;
    private final int zzc;

    public zzej(String r12, long r22, int r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof zzej) == false) goto L12;
        zzej r53 = (zzej) r52;
        if (l.c(r53.zza, this.zza) == true) goto L7;
        return false;
    L7:
        if (r53.zzb == this.zzb) goto L9;
        return false;
    L9:
        if (r53.zzc != this.zzc) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    public final int zza() {
        return this.zzc;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zza;
    }
}
