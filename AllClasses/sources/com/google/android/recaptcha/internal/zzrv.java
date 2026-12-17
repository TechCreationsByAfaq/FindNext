package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzrv extends zznd implements zzoj {
    private static final zzrv zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private zzrt zzf;
    private zzrt zzg;

    static {
        zzrv r02 = new zzrv();
        zzb = r02;
        zznd.zzI(zzrv.class, r02);
    }

    private zzrv() {
    }

    public static /* bridge */ /* synthetic */ zzrv zzi() {
        return zzb;
    }

    public static zzrv zzj(byte[] r12) {
        return (zzrv) zznd.zzx(zzb, r12);
    }

    public final zzrt zzf() {
        zzrt r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzrt.zzg();
    }

    public final zzrt zzg() {
        zzrt r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzrt.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r32, Object r42, Object r52) {
        int r33 = r32 - 1;
        if (r33 == 0) goto L36;
        if (r33 == 2) goto L34;
        if (r33 == 3) goto L32;
        zzrw r53 = null;
        if (r33 == 4) goto L30;
        if (r33 == 5) goto L28;
        if (r33 == 6) goto L13;
        return null;
    L13:
        zzoq r34 = zzd;
        if (r34 == null) goto L16;
    L26:
        return r34;
    L16:
        monitor-enter(zzrv.class);
        r34 = zzd;     // Catch: Throwable -> L20
        if (r34 != null) goto L22;
        r34 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r34;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zzrv.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zzru(r53);
    L32:
        return new zzrv();
    L34:
        return zznd.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L36:
        return (byte) 1;
    }
}
