package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzgz {
    private static final zzgz zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    static {
        zza = new zzgz(0, new int[0], new Object[0], false);
    }

    private zzgz(int r12, int[] r22, Object[] r32, boolean r42) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        this.zze = r42;
    }

    public static zzgz zza() {
        return zza;
    }

    public static zzgz zzb(zzgz r6, zzgz r7) {
        int r02 = r6.zzb + r7.zzb;
        int[] r12 = Arrays.copyOf(r6.zzc, r02);
        System.arraycopy(r7.zzc, 0, r12, r6.zzb, r7.zzb);
        Object[] r22 = Arrays.copyOf(r6.zzd, r02);
        System.arraycopy(r7.zzd, 0, r22, r6.zzb, r7.zzb);
        return new zzgz(r02, r12, r22, true);
    }

    public static zzgz zzc() {
        return new zzgz(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzgz) == true) goto L11;
        return false;
    L11:
        zzgz r92 = (zzgz) r9;
        int r22 = this.zzb;
        if (r22 != r92.zzb) goto L25;
        int[] r32 = this.zzc;
        int[] r42 = r92.zzc;
        int r52 = 0;
    L14:
        if (r52 >= r22) goto L19;
        if (r32[r52] != r42[r52]) goto L25;
        r52 = r52 + 1;
        goto L14
    L19:
        Object[] r23 = this.zzd;
        Object[] r93 = r92.zzd;
        int r33 = this.zzb;
        int r43 = 0;
    L20:
        if (r43 >= r33) goto L24;
        if (r23[r43].equals(r93[r43]) == false) goto L25;
        r43 = r43 + 1;
        goto L20
    L24:
        return true;
    L25:
        return false;
    }

    public final int hashCode() {
        int r02 = this.zzb;
        int r12 = (r02 + 527) * 31;
        int[] r22 = this.zzc;
        int r32 = 17;
        int r42 = 0;
        int r6 = 17;
        int r52 = 0;
    L3:
        if (r52 >= r02) goto L5;
        r6 = (r6 * 31) + r22[r52];
        r52 = r52 + 1;
        goto L3
    L5:
        int r13 = (r12 + r6) * 31;
        Object[] r03 = this.zzd;
        int r23 = this.zzb;
    L6:
        if (r42 >= r23) goto L9;
        r32 = (r32 * 31) + r03[r42].hashCode();
        r42 = r42 + 1;
        goto L6
    L9:
        return r13 + r32;
    }

    public final void zzd() {
        this.zze = false;
    }

    public final void zze(StringBuilder r42, int r52) {
        int r02 = 0;
    L4:
        if (r02 >= this.zzb) goto L6;
        zzfy.zzb(r42, r52, String.valueOf(this.zzc[r02] >>> 3), this.zzd[r02]);
        r02 = r02 + 1;
        goto L4
    }

    public final void zzf(int r42, Object r52) {
        if (this.zze == false) goto L14;
        int r02 = this.zzb;
        int[] r12 = this.zzc;
        if (r02 == r12.length) goto L7;
    L11:
        int[] r03 = this.zzc;
        int r13 = this.zzb;
        r03[r13] = r42;
        this.zzd[r13] = r52;
        this.zzb = r13 + 1;
        return;
    L7:
        if (r02 >= 4) goto L9;
        int r22 = 8;
    L10:
        int r04 = r02 + r22;
        this.zzc = Arrays.copyOf(r12, r04);
        this.zzd = Arrays.copyOf(this.zzd, r04);
        goto L11
    L9:
        r22 = r02 >> 1;
        goto L10
    L14:
        throw new UnsupportedOperationException();
    }

    private zzgz() {
        this(0, new int[8], new Object[8], true);
    }
}
