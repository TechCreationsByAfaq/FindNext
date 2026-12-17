package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public abstract class zzjv {
    private static final char[] zza = null;
    public static final /* synthetic */ int zzb = 0;

    static {
        zza = "0123456789abcdef".toCharArray();
    }

    public zzjv() {
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzjv) == false) goto L10;
        zzjv r43 = (zzjv) r42;
        if (zzb() != r43.zzb()) goto L10;
        if (zzc(r43) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        if (zzb() >= 32) goto L5;
        byte[] r02 = zze();
        int r12 = r02[0] & 255;
        int r22 = 1;
    L8:
        if (r22 >= r02.length) goto L10;
        r12 = r12 | ((r02[r22] & 255) << (r22 * 8));
        r22 = r22 + 1;
        goto L8
    L10:
        return r12;
    L5:
        return zza();
    }

    public final String toString() {
        byte[] r02 = zze();
        int r12 = r02.length;
        StringBuilder r22 = new StringBuilder(r12 + r12);
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L6;
        byte r42 = r02[r32];
        char[] r6 = zza;
        r22.append(r6[(r42 >> 4) & 15]);
        r22.append(r6[r42 & 15]);
        r32 = r32 + 1;
        goto L3
    L6:
        return r22.toString();
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract boolean zzc(zzjv r12);

    public abstract byte[] zzd();

    public byte[] zze() {
        throw null;
    }
}
