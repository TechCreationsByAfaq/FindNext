package com.google.android.gms.internal.fido;

import java.io.Serializable;

/* loaded from: classes.dex */
final class zzbv extends zzbr implements Serializable {
    static final zzbv zza = null;

    static {
        zza = new zzbv();
    }

    private zzbv() {
    }

    @Override // com.google.android.gms.internal.fido.zzbr, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r12, Object r22) {
        Comparable r13 = (Comparable) r12;
        Comparable r23 = (Comparable) r22;
        r13.getClass();
        if (r13 != r23) goto L7;
        return 0;
    L7:
        return r23.compareTo(r13);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.android.gms.internal.fido.zzbr
    public final zzbr zza() {
        return zzbp.zza;
    }
}
