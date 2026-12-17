package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzi {
    public static void zza(Object r22, Object r32) {
        if (r22 == null) goto L8;
        if (r32 == null) goto L5;
        return;
    L5:
        String r23 = r22.toString();
        StringBuilder r02 = new StringBuilder(r23.length() + 26);
        r02.append("null value in entry: ");
        r02.append(r23);
        r02.append("=null");
        throw new NullPointerException(r02.toString());
    L8:
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(r32)));
    }
}
