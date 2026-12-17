package com.google.android.gms.internal.fido;

import java.util.Comparator;

/* loaded from: classes.dex */
enum zzcm extends Enum implements Comparator {
    public static final zzcm zza = null;
    private static final /* synthetic */ zzcm[] zzb = null;

    static {
        zzcm r02 = new zzcm("INSTANCE", 0);
        zza = r02;
        zzb = new zzcm[]{r02};
    }

    zzcm(String r12, int r22) {
    }

    public static zzcm[] values() {
        return (zzcm[]) zzb.clone();
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r52, Object r6) {
        byte[] r53 = (byte[]) r52;
        byte[] r62 = (byte[]) r6;
        int r02 = Math.min(r53.length, r62.length);
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L9;
        byte r22 = r53[r12];
        int r23 = (r22 & 255) - (r62[r12] & 255);
        if (r23 != 0) goto L12;
        r12 = r12 + 1;
        goto L3
    L12:
        return r23;
    L9:
        return r53.length - r62.length;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
