package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsi extends zznd implements zzoj {
    private static final zzsi zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private zzsm zzk;
    private zzsg zzl;
    private zzsk zzm;
    private zzry zzn;

    static {
        zzsi r02 = new zzsi();
        zzb = r02;
        zznd.zzI(zzsi.class, r02);
    }

    private zzsi() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    public static /* synthetic */ void zzN(zzsi r12, String r22) {
        r22.getClass();
        r12.zze |= 1;
        r12.zzf = r22;
    }

    public static /* synthetic */ void zzO(zzsi r02, zzsg r12) {
        r12.getClass();
        r02.zzl = r12;
        r02.zze |= 64;
    }

    public static /* synthetic */ void zzP(zzsi r02, zzsm r12) {
        r12.getClass();
        r02.zzk = r12;
        r02.zze |= 32;
    }

    public static /* synthetic */ void zzQ(zzsi r02, zzsk r12) {
        r12.getClass();
        r02.zzm = r12;
        r02.zze |= 128;
    }

    public static zzsh zzf() {
        return (zzsh) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsi zzg() {
        return zzb;
    }

    public static zzsi zzi(byte[] r12) {
        return (zzsi) zznd.zzx(zzb, r12);
    }

    @Deprecated
    public final String zzM() {
        return this.zzh;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzsn r82 = null;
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
        monitor-enter(zzsi.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzsi.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzsh(r82);
    L30:
        return new zzsi();
    L32:
        return zznd.zzF(zzb, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
    L34:
        return (byte) 1;
    }

    @Deprecated
    public final String zzj() {
        return this.zzi;
    }

    public final String zzk() {
        return this.zzf;
    }

    @Deprecated
    public final String zzl() {
        return this.zzg;
    }
}
