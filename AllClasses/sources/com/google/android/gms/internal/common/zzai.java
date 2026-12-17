package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
public final class zzai {
    public static Object[] zza(Object[] r22, int r32) {
        int r02 = 0;
    L3:
        if (r02 >= r32) goto L9;
        if (r22[r02] == null) goto L7;
        r02 = r02 + 1;
        goto L3
    L7:
        StringBuilder r12 = new StringBuilder(String.valueOf(r02).length() + 9);
        r12.append("at index ");
        r12.append(r02);
        throw new NullPointerException(r12.toString());
    L9:
        return r22;
    }
}
