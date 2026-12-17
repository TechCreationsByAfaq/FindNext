package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzz {
    public static int zza(Set r32) {
        Iterator r33 = r32.iterator();
        int r12 = 0;
    L4:
        if (r33.hasNext() == false) goto L10;
        Object r22 = r33.next();
        if (r22 == null) goto L8;
        int r23 = r22.hashCode();
    L9:
        r12 = r12 + r23;
        goto L4
    L8:
        r23 = 0;
        goto L9
    L10:
        return r12;
    }
}
