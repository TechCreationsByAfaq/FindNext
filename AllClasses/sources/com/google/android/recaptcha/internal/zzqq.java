package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqq extends zznd implements zzoj {
    private static final zzqq zzb = null;
    private static volatile zzoq zzd;
    private String zze;
    private String zzf;
    private int zzg;
    private String zzh;
    private String zzi;
    private int zzj;
    private int zzk;

    static {
        zzqq r02 = new zzqq();
        zzb = r02;
        zznd.zzI(zzqq.class, r02);
    }

    private zzqq() {
        this.zze = "";
        this.zzf = "";
        this.zzh = "";
        this.zzi = "";
    }

    public static /* synthetic */ void zzM(zzqq r02, String r12) {
        r02.zzi = r12;
    }

    public static /* synthetic */ void zzN(zzqq r02, int r12) {
        r02.zzk = r12;
    }

    public static /* synthetic */ void zzO(zzqq r02, String r12) {
        r12.getClass();
        r02.zze = r12;
    }

    public static zzqo zzg() {
        return (zzqo) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzqq zzi() {
        return zzb;
    }

    public static zzqq zzj() {
        return zzb;
    }

    public static /* synthetic */ void zzl(zzqq r02, int r12) {
        r02.zzg = r12;
    }

    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzqp r82 = null;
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
        monitor-enter(zzqq.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzqq.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzqo(r82);
    L30:
        return new zzqq();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004\u0004\u0005Ȉ\u0006Ȉ\u0007\u0004", new Object[]{"zze", "zzg", "zzi", "zzj", "zzf", "zzh", "zzk"});
    L34:
        return (byte) 1;
    }

    public final String zzk() {
        return this.zze;
    }
}
