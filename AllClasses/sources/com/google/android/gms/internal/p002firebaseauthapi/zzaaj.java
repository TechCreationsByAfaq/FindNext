package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzaaj {
    private final byte[] zza;

    private zzaaj(byte[] r22, int r32, int r42) {
        byte[] r33 = new byte[r42];
        this.zza = r33;
        System.arraycopy(r22, 0, r33, 0, r42);
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof zzaaj) == true) goto L7;
        return false;
    L7:
        return Arrays.equals(((zzaaj) r22).zza, this.zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        return f.s("Bytes(", zzzx.zza(this.zza), ")");
    }

    public final int zza() {
        return this.zza.length;
    }

    public final byte[] zzb() {
        byte[] r02 = this.zza;
        byte[] r12 = new byte[r02.length];
        System.arraycopy(r02, 0, r12, 0, r02.length);
        return r12;
    }

    public static zzaaj zza(byte[] r22) {
        if (r22 == null) goto L6;
        return zza(r22, 0, r22.length);
    L6:
        throw new NullPointerException("data must be non-null");
    }

    public static zzaaj zza(byte[] r12, int r22, int r32) {
        if (r12 == null) goto L9;
        if (r32 <= r12.length) goto L7;
        r32 = r12.length;
    L7:
        return new zzaaj(r12, 0, r32);
    L9:
        throw new NullPointerException("data must be non-null");
    }
}
