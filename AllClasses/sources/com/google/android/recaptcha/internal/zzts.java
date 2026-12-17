package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzts extends zznd implements zzoj {
    private static final zzts zzb = null;
    private static volatile zzoq zzd;
    private int zze;

    static {
        zzts r02 = new zzts();
        zzb = r02;
        zznd.zzI(zzts.class, r02);
    }

    private zzts() {
    }

    public static /* bridge */ /* synthetic */ zzts zzf() {
        return zzb;
    }

    public static zzts zzg(byte[] r12) {
        return (zzts) zznd.zzx(zzb, r12);
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r12, Object r22, Object r32) {
        int r13 = r12 - 1;
        if (r13 == 0) goto L38;
        if (r13 == 2) goto L36;
        if (r13 == 3) goto L34;
        zzug r33 = null;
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
        monitor-enter(zzts.class);
        r14 = zzd;     // Catch: Throwable -> L22
        if (r14 != null) goto L24;
        r14 = new zzmy(zzb);     // Catch: Throwable -> L22
        zzd = r14;     // Catch: Throwable -> L22
    L24:
        monitor-exit(zzts.class);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L30:
        return zzb;
    L32:
        return new zztr(r33);
    L34:
        return new zzts();
    L36:
        return zznd.zzF(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zze"});
    L38:
        return (byte) 1;
    }

    public final zztv zzi() {
        zztv r02 = zztv.zzb(this.zze);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztv.zzk;
    }
}
