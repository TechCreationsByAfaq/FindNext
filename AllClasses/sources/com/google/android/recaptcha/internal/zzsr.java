package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class zzsr extends zznd implements zzoj {
    private static final zzsr zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private long zzg;
    private int zzh;
    private zznk zzi;
    private zzle zzj;
    private String zzk;
    private String zzl;

    static {
        zzsr r02 = new zzsr();
        zzb = r02;
        zznd.zzI(zzsr.class, r02);
    }

    private zzsr() {
        this.zzf = "";
        this.zzi = zznd.zzB();
        this.zzj = zzle.zzb;
        this.zzk = "";
        this.zzl = "";
    }

    public static /* bridge */ /* synthetic */ zzsr zzg() {
        return zzb;
    }

    public static zzsr zzi() {
        return zzb;
    }

    public final zzle zzf() {
        return this.zzj;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzsu r82 = null;
        if (r72 == 4) goto L28;
        if (r72 == 5) goto L26;
        if (r72 == 6) goto L11;
        return null;
    L11:
        zzoq r73 = zzd;
        if (r73 == null) goto L14;
    L24:
        return r73;
    L14:
        monitor-enter(zzsr.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzsr.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzsq(r82);
    L30:
        return new zzsr();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0004ဌ\u0002\u0005\u001b\u0006ည\u0003\u0007ለ\u0004\bለ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzst.class, "zzj", "zzk", "zzl"});
    L34:
        return (byte) 1;
    }

    public final String zzj() {
        return this.zzf;
    }

    public final List zzk() {
        return this.zzi;
    }
}
