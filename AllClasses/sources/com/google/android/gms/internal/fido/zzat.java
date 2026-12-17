package com.google.android.gms.internal.fido;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes.dex */
final class zzat extends zzbr implements Serializable {
    final Comparator zza;

    public zzat(Comparator r12) {
        r12.getClass();
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.fido.zzbr, java.util.Comparator
    public final int compare(Object r22, Object r32) {
        return this.zza.compare(r22, r32);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof zzat) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((zzat) r22).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }
}
