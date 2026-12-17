package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzto extends zznd implements zzoj {
    private static final zzto zzb = null;
    private static volatile zzoq zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private int zzh;
    private String zzi;
    private String zzj;
    private String zzk;

    static {
        zzto r02 = new zzto();
        zzb = r02;
        zznd.zzI(zzto.class, r02);
    }

    private zzto() {
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
        this.zzi = "";
        this.zzj = "";
        this.zzk = "";
    }

    public static /* synthetic */ void zzM(zzto r02, String r12) {
        r12.getClass();
        r02.zzi = r12;
    }

    public static /* synthetic */ void zzN(zzto r02, String r12) {
        r12.getClass();
        r02.zze = r12;
    }

    public static /* synthetic */ void zzO(zzto r02, int r12) {
        r02.zzh = r12 - 2;
    }

    public static zztn zzf() {
        return (zztn) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzto zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzto r02, String r12) {
        r02.zzk = r12;
    }

    public static /* synthetic */ void zzj(zzto r02, String r12) {
        r12.getClass();
        r02.zzj = r12;
    }

    public static /* synthetic */ void zzk(zzto r02, String r12) {
        r12.getClass();
        r02.zzf = r12;
    }

    public static /* synthetic */ void zzl(zzto r02, String r12) {
        r02.zzg = "18.6.1";
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzug r82 = null;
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
        monitor-enter(zzto.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzto.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zztn(r82);
    L30:
        return new zzto();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0000\u0001\b\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L34:
        return (byte) 1;
    }
}
