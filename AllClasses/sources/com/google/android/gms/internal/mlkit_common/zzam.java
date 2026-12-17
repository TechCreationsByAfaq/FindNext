package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public class zzam {
    public zzam() {
    }

    public static int zza(int r12, int r22) {
        if (r22 < 0) goto L10;
        int r13 = (r12 + (r12 >> 1)) + 1;
        if (r13 >= r22) goto L6;
        int r14 = Integer.highestOneBit(r22 - 1);
        r13 = r14 + r14;
    L6:
        if (r13 >= 0) goto L11;
        return f.API_PRIORITY_OTHER;
    L11:
        return r13;
    L10:
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }
}
