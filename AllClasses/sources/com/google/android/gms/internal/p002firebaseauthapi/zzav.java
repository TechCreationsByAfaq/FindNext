package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzav {
    public static int zza(Set<?> r32) {
        Iterator<?> r33 = r32.iterator();
        int r12 = 0;
    L4:
        if (r33.hasNext() == false) goto L10;
        Object r22 = r33.next();
        if (r22 == null) goto L8;
        int r23 = r22.hashCode();
    L9:
        r12 = ~(~(r12 + r23));
        goto L4
    L8:
        r23 = 0;
        goto L9
    L10:
        return r12;
    }

    public static boolean zza(Set<?> r42, Object r52) {
        if (r42 != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof Set) == false) goto L13;
        Set r53 = (Set) r52;
        if (r42.size() != r53.size()) goto L13;
        if (r42.containsAll(r53) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
