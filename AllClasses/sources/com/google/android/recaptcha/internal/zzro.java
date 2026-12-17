package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzro extends zznd implements zzoj {
    private static final zzro zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private zzqt zzg;
    private zzqk zzh;
    private zzqw zzi;
    private String zzj;
    private String zzk;

    static {
        zzro r02 = new zzro();
        zzb = r02;
        zznd.zzI(zzro.class, r02);
    }

    private zzro() {
        this.zzf = "";
        this.zzj = "";
        this.zzk = "";
    }

    public static zzrm zzf() {
        return (zzrm) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzro zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzro r02, zzqk r12) {
        r12.getClass();
        r02.zzh = r12;
        r02.zze |= 2;
    }

    public static /* synthetic */ void zzj(zzro r02, String r12) {
        r12.getClass();
        r02.zzk = r12;
    }

    public static /* synthetic */ void zzk(zzro r02, String r12) {
        r12.getClass();
        r02.zzj = r12;
    }

    public static /* synthetic */ void zzl(zzro r02, String r12) {
        r12.getClass();
        r02.zzf = r12;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzrn r82 = null;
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
        monitor-enter(zzro.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzro.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzrm(r82);
    L30:
        return new zzro();
    L32:
        return zznd.zzF(zzb, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L34:
        return (byte) 1;
    }
}
