package com.google.android.gms.internal.fido;

/* loaded from: classes.dex */
public final class zzcl {
    public static byte[] zza(byte[]... r7) {
        int r12 = 0;
        int r22 = 0;
    L3:
        int r32 = r7.length;
        if (r12 >= r32) goto L6;
        r22 = r22 + r7[r12].length;
        r12 = r12 + 1;
        goto L3
    L6:
        byte[] r13 = new byte[r22];
        int r23 = 0;
        int r42 = 0;
    L7:
        if (r23 >= r32) goto L9;
        byte[] r52 = r7[r23];
        int r6 = r52.length;
        System.arraycopy(r52, 0, r13, r42, r6);
        r42 = r42 + r6;
        r23 = r23 + 1;
        goto L7
    L9:
        return r13;
    }
}
