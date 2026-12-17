package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
abstract class zzhk {
    public zzhk() {
    }

    public abstract int zza(int r12, byte[] r22, int r32, int r42);

    public final boolean zzb(byte[] r22, int r32, int r42) {
        if (zza(0, r22, r32, r42) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
