package com.google.android.recaptcha.internal;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzjq {
    public static boolean zza(Collection r22, Iterator r32) {
        r32.getClass();
        boolean r02 = false;
    L4:
        if (r32.hasNext() == false) goto L6;
        r02 = r02 | r22.add(r32.next());
        goto L4
    L6:
        return r02;
    }
}
