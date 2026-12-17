package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzanx {
    private static final zzanx zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzanx(0, new int[0], new Object[0], false);
    }

    private zzanx() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzanx zzc() {
        return zza;
    }

    public static zzanx zzd() {
        return new zzanx();
    }

    private final void zzf() {
        if (this.zzf == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzanx) == true) goto L11;
        return false;
    L11:
        zzanx r92 = (zzanx) r9;
        int r22 = this.zzb;
        if (r22 != r92.zzb) goto L26;
        int[] r32 = this.zzc;
        int[] r42 = r92.zzc;
        int r52 = 0;
    L14:
        if (r52 >= r22) goto L19;
        if (r32[r52] != r42[r52]) goto L26;
        r52 = r52 + 1;
        goto L14
    L19:
        Object[] r23 = this.zzd;
        Object[] r93 = r92.zzd;
        int r33 = this.zzb;
        int r43 = 0;
    L20:
        if (r43 >= r33) goto L25;
        if (r23[r43].equals(r93[r43]) == false) goto L26;
        r43 = r43 + 1;
        goto L20
    L25:
        return true;
    L26:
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

    public final int zza() {
        int r02 = this.zze;
        if (r02 == (-1)) goto L5;
        return r02;
    L5:
        int r03 = 0;
        int r12 = 0;
    L7:
        if (r03 >= this.zzb) goto L27;
        int r22 = this.zzc[r03];
        int r32 = r22 >>> 3;
        int r23 = r22 & 7;
        if (r23 != 0) goto L11;
        int r24 = zzakn.zze(r32, ((Long) this.zzd[r03]).longValue());
    L19:
        r12 = r24 + r12;
    L26:
        r03 = r03 + 1;
        goto L7
    L11:
        if (r23 != 1) goto L13;
        r24 = zzakn.zza(r32, ((Long) this.zzd[r03]).longValue());
        goto L19
    L13:
        if (r23 != 2) goto L15;
        r24 = zzakn.zza(r32, (zzajv) this.zzd[r03]);
        goto L19
    L15:
        if (r23 != 3) goto L17;
        r12 = (((zzanx) this.zzd[r03]).zza() + (zzakn.zzh(r32) << 1)) + r12;
        goto L26
    L17:
        if (r23 != 5) goto L21;
        r24 = zzakn.zzb(r32, ((Integer) this.zzd[r03]).intValue());
        goto L19
    L21:
        throw new IllegalStateException(zzall.zza());
    L27:
        this.zze = r12;
        return r12;
    }

    public final int zzb() {
        int r02 = this.zze;
        if (r02 == (-1)) goto L5;
        return r02;
    L5:
        int r03 = 0;
        int r12 = 0;
    L7:
        if (r03 >= this.zzb) goto L9;
        r12 = r12 + zzakn.zzb(this.zzc[r03] >>> 3, (zzajv) this.zzd[r03]);
        r03 = r03 + 1;
        goto L7
    L9:
        this.zze = r12;
        return r12;
    }

    public final void zze() {
        if (this.zzf == false) goto L6;
        this.zzf = false;
        return;
    }

    private zzanx(int r22, int[] r32, Object[] r42, boolean r52) {
        this.zze = -1;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zzf = r52;
    }

    public final void zzb(zzaol r42) {
        if (this.zzb != 0) goto L6;
        return;
    L6:
        if (r42.zza() != 1) goto L12;
        int r02 = 0;
    L9:
        if (r02 >= this.zzb) goto L11;
        zza(this.zzc[r02], this.zzd[r02], r42);
        r02 = r02 + 1;
        goto L9
    L11:
        return;
    L12:
        int r03 = this.zzb - 1;
    L13:
        if (r03 < 0) goto L15;
        zza(this.zzc[r03], this.zzd[r03], r42);
        r03 = r03 - 1;
        goto L13
    }

    public final zzanx zza(zzanx r7) {
        if (r7.equals(zza) == false) goto L5;
        return this;
    L5:
        zzf();
        int r02 = this.zzb + r7.zzb;
        zza(r02);
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzb, r7.zzb);
        System.arraycopy(r7.zzd, 0, this.zzd, this.zzb, r7.zzb);
        this.zzb = r02;
        return this;
    }

    public static zzanx zza(zzanx r6, zzanx r7) {
        int r02 = r6.zzb + r7.zzb;
        int[] r12 = Arrays.copyOf(r6.zzc, r02);
        System.arraycopy(r7.zzc, 0, r12, r6.zzb, r7.zzb);
        Object[] r22 = Arrays.copyOf(r6.zzd, r02);
        System.arraycopy(r7.zzd, 0, r22, r6.zzb, r7.zzb);
        return new zzanx(r02, r12, r22, true);
    }

    private final void zza(int r42) {
        int[] r02 = this.zzc;
        if (r42 <= r02.length) goto L13;
        int r12 = this.zzb;
        int r22 = (r12 / 2) + r12;
        if (r22 < r42) goto L9;
        r42 = r22;
    L9:
        if (r42 >= 8) goto L11;
        r42 = 8;
    L11:
        this.zzc = Arrays.copyOf(r02, r42);
        this.zzd = Arrays.copyOf(this.zzd, r42);
        return;
    }

    public final void zza(StringBuilder r42, int r52) {
        int r02 = 0;
    L4:
        if (r02 >= this.zzb) goto L6;
        zzamn.zza(r42, r52, String.valueOf(this.zzc[r02] >>> 3), this.zzd[r02]);
        r02 = r02 + 1;
        goto L4
    }

    public final void zza(int r32, Object r42) {
        zzf();
        zza(this.zzb + 1);
        int[] r02 = this.zzc;
        int r12 = this.zzb;
        r02[r12] = r32;
        this.zzd[r12] = r42;
        this.zzb = r12 + 1;
    }

    public final void zza(zzaol r42) {
        if (r42.zza() != 2) goto L8;
        int r02 = this.zzb - 1;
    L5:
        if (r02 < 0) goto L7;
        r42.zza(this.zzc[r02] >>> 3, this.zzd[r02]);
        r02 = r02 - 1;
        goto L5
    L7:
        return;
    L8:
        int r03 = 0;
    L10:
        if (r03 >= this.zzb) goto L12;
        r42.zza(this.zzc[r03] >>> 3, this.zzd[r03]);
        r03 = r03 + 1;
        goto L10
    }

    private static void zza(int r32, Object r42, zzaol r52) {
        int r02 = r32 >>> 3;
        int r33 = r32 & 7;
        if (r33 != 0) goto L5;
        r52.zzb(r02, ((Long) r42).longValue());
        return;
    L5:
        if (r33 != 1) goto L7;
        r52.zza(r02, ((Long) r42).longValue());
        return;
    L7:
        if (r33 != 2) goto L9;
        r52.zza(r02, (zzajv) r42);
        return;
    L9:
        if (r33 == 3) goto L17;
        if (r33 != 5) goto L15;
        r52.zzb(r02, ((Integer) r42).intValue());
        return;
    L15:
        throw new RuntimeException(zzall.zza());
    L17:
        if (r52.zza() != 1) goto L20;
        r52.zzb(r02);
        ((zzanx) r42).zzb(r52);
        r52.zza(r02);
        return;
    L20:
        r52.zza(r02);
        ((zzanx) r42).zzb(r52);
        r52.zzb(r02);
    }
}
