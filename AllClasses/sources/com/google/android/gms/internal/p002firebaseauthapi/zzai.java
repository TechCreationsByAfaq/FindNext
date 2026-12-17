package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public class zzai<E> {
    public zzai() {
    }

    public static int zza(int r12, int r22) {
        if (r22 < 0) goto L12;
        if (r22 > r12) goto L5;
        return r12;
    L5:
        int r13 = (r12 + (r12 >> 1)) + 1;
        if (r13 >= r22) goto L8;
        r13 = Integer.highestOneBit(r22 - 1) << 1;
    L8:
        if (r13 >= 0) goto L13;
        return f.API_PRIORITY_OTHER;
    L13:
        return r13;
    L12:
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }
}
