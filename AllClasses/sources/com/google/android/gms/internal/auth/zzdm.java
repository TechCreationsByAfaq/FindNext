package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzdm implements Serializable, zzdj {
    final Object zza;

    public zzdm(Object r12) {
        this.zza = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof zzdm) == false) goto L12;
        Object r02 = this.zza;
        Object r33 = ((zzdm) r32).zza;
        if (r02 != r33) goto L7;
        return true;
    L7:
        if (r02.equals(r33) == true) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.zza + ")";
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        return this.zza;
    }
}
