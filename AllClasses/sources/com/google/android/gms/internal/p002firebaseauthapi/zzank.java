package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzank implements Comparable, Map.Entry {
    private final Comparable zza;
    private Object zzb;
    private final /* synthetic */ zzang zzc;

    public zzank(zzang r22, Map.Entry r32) {
        this(r22, (Comparable) r32.getKey(), r32.getValue());
    }

    private static boolean zza(Object r02, Object r12) {
        if (r02 != null) goto L9;
        if (r12 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r02.equals(r12);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object r22) {
        return ((Comparable) getKey()).compareTo((Comparable) ((zzank) r22).getKey());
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
        if (zza(this.zza, r53.getKey()) == true) goto L11;
    L13:
        return false;
    L11:
        if (zza(this.zzb, r53.getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zza;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable r02 = this.zza;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        Object r22 = this.zzb;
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
        zzang.zzd(this.zzc);
        Object r02 = this.zzb;
        this.zzb = r22;
        return r02;
    }

    public final String toString() {
        return r.r(String.valueOf(this.zza), "=", String.valueOf(this.zzb));
    }

    public zzank(zzang r12, Comparable r22, Object r32) {
        Objects.requireNonNull(r12);
        this.zzc = r12;
        this.zza = r22;
        this.zzb = r32;
    }
}
