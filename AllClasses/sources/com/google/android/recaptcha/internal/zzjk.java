package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class zzjk implements Iterable {
    public zzjk() {
    }

    public final String toString() {
        Iterator r02 = iterator();
        StringBuilder r12 = new StringBuilder("[");
        boolean r22 = true;
    L4:
        if (r02.hasNext() == false) goto L8;
        if (r22 == true) goto L7;
        r12.append(", ");
    L7:
        r12.append(r02.next());
        r22 = false;
        goto L4
    L8:
        r12.append(']');
        return r12.toString();
    }
}
