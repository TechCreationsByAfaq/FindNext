package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzpx {
    private final Class<?> zza;
    private final Class<?> zzb;

    public /* synthetic */ zzpx(Class r12, Class r22, zzqa r32) {
        this(r12, r22);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzpx) == true) goto L5;
        return false;
    L5:
        zzpx r43 = (zzpx) r42;
        if (r43.zza.equals(this.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (r43.zzb.equals(this.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return r.r(this.zza.getSimpleName(), " with primitive type: ", this.zzb.getSimpleName());
    }

    private zzpx(Class<?> r12, Class<?> r22) {
        this.zza = r12;
        this.zzb = r22;
    }
}
