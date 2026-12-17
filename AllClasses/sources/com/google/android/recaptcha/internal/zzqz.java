package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqz extends zznd implements zzoj {
    private static final zzqz zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private int zzg;
    private String zzh;
    private int zzi;
    private String zzj;
    private int zzk;

    static {
        zzqz r02 = new zzqz();
        zzb = r02;
        zznd.zzI(zzqz.class, r02);
    }

    private zzqz() {
        this.zzf = "";
        this.zzh = "";
        this.zzj = "";
    }

    public static /* bridge */ /* synthetic */ zzqz zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzqy r82 = null;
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
        monitor-enter(zzqz.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzqz.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzqx(r82);
    L30:
        return new zzqz();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005\u0004\u0006Ȉ\u0007\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L34:
        return (byte) 1;
    }
}
