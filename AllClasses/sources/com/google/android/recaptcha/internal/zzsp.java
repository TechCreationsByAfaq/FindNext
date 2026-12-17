package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsp extends zznd implements zzoj {
    private static final zzsp zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private zzsi zzm;

    static {
        zzsp r02 = new zzsp();
        zzb = r02;
        zznd.zzI(zzsp.class, r02);
    }

    private zzsp() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zzk = "";
        this.zzl = "";
    }

    public static /* synthetic */ void zzM(zzsp r12, String r22) {
        r22.getClass();
        r12.zze |= 4;
        r12.zzh = r22;
    }

    public static zzso zzf() {
        return (zzso) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsp zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzsp r12, String r22) {
        r22.getClass();
        r12.zze |= 8;
        r12.zzi = r22;
    }

    public static /* synthetic */ void zzj(zzsp r12, String r22) {
        r22.getClass();
        r12.zze |= 2;
        r12.zzg = r22;
    }

    public static /* synthetic */ void zzk(zzsp r12, String r22) {
        r22.getClass();
        r12.zze |= 1;
        r12.zzf = r22;
    }

    public static /* synthetic */ void zzl(zzsp r02, zzsi r12) {
        r12.getClass();
        r02.zzm = r12;
        r02.zze |= 128;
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
        monitor-enter(zzsp.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzsp.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzso(r82);
    L30:
        return new zzsp();
    L32:
        return zznd.zzF(zzb, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bဉ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
    L34:
        return (byte) 1;
    }
}
