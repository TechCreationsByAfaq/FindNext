package com.google.android.recaptcha.internal;

import S0.r;
import java.util.Map;

/* loaded from: classes.dex */
final class zzpa implements Map.Entry, Comparable {
    final /* synthetic */ zzpe zza;
    private final Comparable zzb;
    private Object zzc;

    public zzpa(zzpe r12, Comparable r22, Object r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    private static final boolean zzb(Object r02, Object r12) {
        if (r02 != null) goto L8;
        if (r12 == null) goto L5;
        return false;
    L5:
        return true;
    L8:
        return r02.equals(r12);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r22) {
        Comparable r23 = ((zzpa) r22).zzb;
        return this.zzb.compareTo(r23);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof Map.Entry) == true) goto L8;
        return false;
    L8:
        Map.Entry r53 = (Map.Entry) r52;
        if (zzb(this.zzb, r53.getKey()) == true) goto L11;
    L13:
        return false;
    L11:
        if (zzb(this.zzc, r53.getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzc;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable r02 = this.zzb;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        Object r22 = this.zzc;
        if (r22 == null) goto L11;
        r12 = r22.hashCode();
    L11:
        return r03 ^ r12;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r22) {
        zzpe.zzi(this.zza);
        Object r02 = this.zzc;
        this.zzc = r22;
        return r02;
    }

    public final String toString() {
        return r.r(String.valueOf(this.zzb), "=", String.valueOf(this.zzc));
    }

    public final Comparable zza() {
        return this.zzb;
    }
}
