package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Map;

/* loaded from: classes.dex */
public final class zzok {
    public static final zzok zza = null;
    private final Map<String, String> zzb;

    static {
        zza = new zzoj().zza();
    }

    public /* synthetic */ zzok(Map r12, zzom r22) {
        this(r12);
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof zzok) == true) goto L7;
        return false;
    L7:
        return this.zzb.equals(((zzok) r22).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final boolean zza() {
        return this.zzb.isEmpty();
    }

    private zzok(Map<String, String> r12) {
        this.zzb = r12;
    }
}
