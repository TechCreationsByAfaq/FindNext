package com.google.android.recaptcha.internal;

import S0.r;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzpm {
    private static final zzpm zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzpm(0, new int[0], new Object[0], false);
    }

    private zzpm(int r22, int[] r32, Object[] r42, boolean r52) {
        this.zze = -1;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zzf = r52;
    }

    public static zzpm zzc() {
        return zza;
    }

    public static zzpm zze(zzpm r6, zzpm r7) {
        int r02 = r6.zzb + r7.zzb;
        int[] r12 = Arrays.copyOf(r6.zzc, r02);
        System.arraycopy(r7.zzc, 0, r12, r6.zzb, r7.zzb);
        Object[] r22 = Arrays.copyOf(r6.zzd, r02);
        System.arraycopy(r7.zzd, 0, r22, r6.zzb, r7.zzb);
        return new zzpm(r02, r12, r22, true);
    }

    public static zzpm zzf() {
        return new zzpm(0, new int[8], new Object[8], true);
    }

    private final void zzm(int r42) {
        int[] r02 = this.zzc;
        if (r42 <= r02.length) goto L12;
        int r12 = this.zzb;
        int r22 = (r12 / 2) + r12;
        if (r22 < r42) goto L8;
        r42 = r22;
    L8:
        if (r42 >= 8) goto L10;
        r42 = 8;
    L10:
        this.zzc = Arrays.copyOf(r02, r42);
        this.zzd = Arrays.copyOf(this.zzd, r42);
        return;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzpm) == true) goto L11;
        return false;
    L11:
        zzpm r92 = (zzpm) r9;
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
        int r12 = r02 + 527;
        int[] r22 = this.zzc;
        int r32 = 0;
        int r42 = 17;
        int r52 = 0;
        int r6 = 17;
    L3:
        if (r52 >= r02) goto L5;
        r6 = (r6 * 31) + r22[r52];
        r52 = r52 + 1;
        goto L3
    L5:
        int r13 = ((r12 * 31) + r6) * 31;
        Object[] r03 = this.zzd;
        int r23 = this.zzb;
    L6:
        if (r32 >= r23) goto L9;
        r42 = (r42 * 31) + r03[r32].hashCode();
        r32 = r32 + 1;
        goto L6
    L9:
        return r13 + r42;
    }

    public final int zza() {
        int r02 = this.zze;
        if (r02 != (-1)) goto L29;
        int r03 = 0;
        int r12 = 0;
    L6:
        if (r03 >= this.zzb) goto L27;
        int r22 = this.zzc[r03];
        int r32 = r22 >>> 3;
        int r23 = r22 & 7;
        if (r23 != 0) goto L10;
        int r24 = r32 << 3;
        long r33 = ((Long) this.zzd[r03]).longValue();
        int r25 = zzln.zzA(r24);
        int r34 = zzln.zzB(r33);
    L22:
        r12 = (r34 + r25) + r12;
    L26:
        r03 = r03 + 1;
        goto L6
    L10:
        if (r23 != 1) goto L12;
        ((Long) this.zzd[r03]).getClass();
        int r26 = zzln.zzA(r32 << 3) + 8;
    L18:
        r12 = r26 + r12;
        goto L26
    L12:
        if (r23 != 2) goto L14;
        int r27 = r32 << 3;
        zzle r35 = (zzle) this.zzd[r03];
        int r28 = zzln.zzA(r27);
        int r36 = r35.zzd();
        r12 = ((zzln.zzA(r36) + r36) + r28) + r12;
        goto L26
    L14:
        if (r23 != 3) goto L16;
        int r29 = zzln.zzA(r32 << 3);
        r25 = r29 + r29;
        r34 = ((zzpm) this.zzd[r03]).zza();
        goto L22
    L16:
        if (r23 != 5) goto L20;
        ((Integer) this.zzd[r03]).getClass();
        r26 = zzln.zzA(r32 << 3) + 4;
        goto L18
    L20:
        throw new IllegalStateException(new zznm("Protocol message tag had invalid wire type."));
    L27:
        this.zze = r12;
        return r12;
    L29:
        return r02;
    }

    public final int zzb() {
        int r02 = this.zze;
        if (r02 != (-1)) goto L10;
        int r03 = 0;
        int r12 = 0;
    L6:
        if (r03 >= this.zzb) goto L8;
        int r22 = this.zzc[r03] >>> 3;
        zzle r32 = (zzle) this.zzd[r03];
        int r42 = zzln.zzA(8);
        int r23 = zzln.zzA(r22) + zzln.zzA(16);
        int r52 = zzln.zzA(24);
        int r33 = r32.zzd();
        r12 = r12 + (((r42 + r42) + r23) + r.j(r33, r33, r52));
        r03 = r03 + 1;
        goto L6
    L8:
        this.zze = r12;
        return r12;
    L10:
        return r02;
    }

    public final zzpm zzd(zzpm r7) {
        if (r7.equals(zza) == false) goto L5;
        return this;
    L5:
        zzg();
        int r02 = this.zzb + r7.zzb;
        zzm(r02);
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzb, r7.zzb);
        System.arraycopy(r7.zzd, 0, this.zzd, this.zzb, r7.zzb);
        this.zzb = r02;
        return this;
    }

    public final void zzg() {
        if (this.zzf == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void zzh() {
        if (this.zzf == false) goto L6;
        this.zzf = false;
        return;
    }

    public final void zzi(StringBuilder r42, int r52) {
        int r02 = 0;
    L4:
        if (r02 >= this.zzb) goto L6;
        zzok.zzb(r42, r52, String.valueOf(this.zzc[r02] >>> 3), this.zzd[r02]);
        r02 = r02 + 1;
        goto L4
    }

    public final void zzj(int r32, Object r42) {
        zzg();
        zzm(this.zzb + 1);
        int[] r02 = this.zzc;
        int r12 = this.zzb;
        r02[r12] = r32;
        this.zzd[r12] = r42;
        this.zzb = r12 + 1;
    }

    public final void zzk(zzpy r42) {
        int r02 = 0;
    L4:
        if (r02 >= this.zzb) goto L6;
        r42.zzw(this.zzc[r02] >>> 3, this.zzd[r02]);
        r02 = r02 + 1;
        goto L4
    }

    public final void zzl(zzpy r7) {
        if (this.zzb == 0) goto L24;
        int r02 = 0;
    L6:
        if (r02 >= this.zzb) goto L32;
        int r12 = this.zzc[r02];
        Object r22 = this.zzd[r02];
        int r32 = r12 & 7;
        int r13 = r12 >>> 3;
        if (r32 != 0) goto L10;
        r7.zzt(r13, ((Long) r22).longValue());
    L23:
        r02 = r02 + 1;
        goto L6
    L10:
        if (r32 != 1) goto L12;
        r7.zzm(r13, ((Long) r22).longValue());
        goto L23
    L12:
        if (r32 == 2) goto L20;
        if (r32 != 3) goto L15;
        r7.zzF(r13);
        ((zzpm) r22).zzl(r7);
        r7.zzh(r13);
        goto L23
    L15:
        if (r32 != 5) goto L18;
        r7.zzk(r13, ((Integer) r22).intValue());
        goto L23
    L18:
        throw new RuntimeException(new zznm("Protocol message tag had invalid wire type."));
    L20:
        r7.zzd(r13, (zzle) r22);
        goto L23
    L32:
        return;
    }

    private zzpm() {
        this(0, new int[8], new Object[8], true);
    }
}
