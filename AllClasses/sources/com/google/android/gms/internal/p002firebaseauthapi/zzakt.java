package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzakt {
    private final Object zza;
    private final int zzb;

    public zzakt(Object r12, int r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzakt) == true) goto L5;
        return false;
    L5:
        zzakt r43 = (zzakt) r42;
        if (this.zza == r43.zza) goto L8;
    L11:
        return false;
    L8:
        if (this.zzb != r43.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
