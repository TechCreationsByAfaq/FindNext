package com.google.android.gms.internal.fido;

import java.util.Comparator;
import java.util.SortedSet;

/* loaded from: classes.dex */
final class zzca {
    public static boolean zza(Comparator r12, Iterable r22) {
        r12.getClass();
        r22.getClass();
        if ((r22 instanceof SortedSet) == false) goto L8;
        Comparator r23 = ((SortedSet) r22).comparator();
        if (r23 != null) goto L11;
        r23 = zzbp.zza;
    L11:
        return r12.equals(r23);
    L8:
        if ((r22 instanceof zzbz) == false) goto L12;
        r23 = ((zzbz) r22).comparator();
        goto L11
    L12:
        return false;
    }
}
