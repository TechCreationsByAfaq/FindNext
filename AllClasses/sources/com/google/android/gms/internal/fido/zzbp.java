package com.google.android.gms.internal.fido;

import java.io.Serializable;

/* loaded from: classes.dex */
final class zzbp extends zzbr implements Serializable {
    static final zzbp zza = null;

    static {
        zza = new zzbp();
    }

    private zzbp() {
    }

    @Override // com.google.android.gms.internal.fido.zzbr, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r12, Object r22) {
        Comparable r13 = (Comparable) r12;
        Comparable r23 = (Comparable) r22;
        r13.getClass();
        r23.getClass();
        return r13.compareTo(r23);
    }

    public final String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.android.gms.internal.fido.zzbr
    public final zzbr zza() {
        return zzbv.zza;
    }
}
