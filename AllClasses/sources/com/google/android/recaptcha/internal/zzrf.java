package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class zzrf extends zznd implements zzoj {
    private static final zzrf zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private zznk zzf;
    private zznk zzg;
    private zzqn zzh;

    static {
        zzrf r02 = new zzrf();
        zzb = r02;
        zznd.zzI(zzrf.class, r02);
    }

    private zzrf() {
        this.zzf = zznd.zzB();
        this.zzg = zznd.zzB();
    }

    public static /* synthetic */ void zzM(zzrf r22, zzrc r32) {
        r32.getClass();
        zznk r02 = r22.zzf;
        if (r02.zzc() == true) goto L5;
        r22.zzf = zznd.zzC(r02);
    L5:
        r22.zzf.add(r32);
    }

    public static /* synthetic */ void zzN(zzrf r22, zzrr r32) {
        r32.getClass();
        zznk r02 = r22.zzg;
        if (r02.zzc() == true) goto L5;
        r22.zzg = zznd.zzC(r02);
    L5:
        r22.zzg.add(r32);
    }

    public static zzrd zzi() {
        return (zzrd) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzrf zzj() {
        return zzb;
    }

    public static zzrf zzk(byte[] r12) {
        return (zzrf) zznd.zzx(zzb, r12);
    }

    public final int zzf() {
        return this.zzf.size();
    }

    public final int zzg() {
        return this.zzg.size();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r6, Object r7, Object r8) {
        int r62 = r6 - 1;
        if (r62 == 0) goto L34;
        if (r62 == 2) goto L32;
        if (r62 == 3) goto L30;
        zzre r72 = null;
        if (r62 == 4) goto L28;
        if (r62 == 5) goto L26;
        if (r62 == 6) goto L11;
        return null;
    L11:
        zzoq r63 = zzd;
        if (r63 == null) goto L14;
    L24:
        return r63;
    L14:
        monitor-enter(zzrf.class);
        r63 = zzd;     // Catch: Throwable -> L18
        if (r63 != null) goto L20;
        r63 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r63;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzrf.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzrd(r72);
    L30:
        return new zzrf();
    L32:
        return zznd.zzF(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zze", "zzf", zzrc.class, "zzg", zzrr.class, "zzh"});
    L34:
        return (byte) 1;
    }

    public final List zzl() {
        return this.zzf;
    }
}
