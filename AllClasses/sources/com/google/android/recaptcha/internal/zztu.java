package com.google.android.recaptcha.internal;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class zztu extends zznd implements zzoj {
    private static final zztu zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zztu r02 = new zztu();
        zzb = r02;
        zznd.zzI(zztu.class, r02);
    }

    private zztu() {
    }

    public static /* bridge */ /* synthetic */ zztu zzf() {
        return zzb;
    }

    public static zztu zzg(InputStream r12) {
        return (zztu) zznd.zzw(zzb, r12);
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r32, Object r42, Object r52) {
        int r33 = r32 - 1;
        if (r33 == 0) goto L36;
        if (r33 == 2) goto L34;
        if (r33 == 3) goto L32;
        zzug r53 = null;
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
        monitor-enter(zztu.class);
        r34 = zzd;     // Catch: Throwable -> L20
        if (r34 != null) goto L22;
        r34 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r34;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zztu.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zztt(r53);
    L32:
        return new zztu();
    L34:
        return zznd.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L36:
        return (byte) 1;
    }

    public final zztv zzi() {
        zztv r02 = zztv.zzb(this.zzg);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztv.zzk;
    }
}
