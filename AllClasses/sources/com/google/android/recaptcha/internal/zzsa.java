package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsa extends zznd implements zzoj {
    private static final zzsa zzb = null;
    private static volatile zzoq zzd;
    private zzle zze;

    static {
        zzsa r02 = new zzsa();
        zzb = r02;
        zznd.zzI(zzsa.class, r02);
    }

    private zzsa() {
        this.zze = zzle.zzb;
    }

    public static /* bridge */ /* synthetic */ zzsa zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r12, Object r22, Object r32) {
        int r13 = r12 - 1;
        if (r13 == 0) goto L38;
        if (r13 == 2) goto L36;
        if (r13 == 3) goto L34;
        zzsn r33 = null;
        if (r13 == 4) goto L32;
        if (r13 == 5) goto L30;
        if (r13 == 6) goto L15;
        return null;
    L15:
        zzoq r14 = zzd;
        if (r14 == null) goto L18;
    L28:
        return r14;
    L18:
        monitor-enter(zzsa.class);
        r14 = zzd;     // Catch: Throwable -> L22
        if (r14 != null) goto L24;
        r14 = new zzmy(zzb);     // Catch: Throwable -> L22
        zzd = r14;     // Catch: Throwable -> L22
    L24:
        monitor-exit(zzsa.class);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L30:
        return zzb;
    L32:
        return new zzrz(r33);
    L34:
        return new zzsa();
    L36:
        return zznd.zzF(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"zze"});
    L38:
        return (byte) 1;
    }
}
