package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzrr extends zznd implements zzoj {
    private static final zzrr zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh;
    private String zzi;
    private zzml zzj;
    private zzpj zzk;
    private int zzl;
    private zzqz zzm;
    private zznk zzn;

    static {
        zzrr r02 = new zzrr();
        zzb = r02;
        zznd.zzI(zzrr.class, r02);
    }

    private zzrr() {
        this.zzh = "";
        this.zzi = "";
        this.zzn = zznd.zzB();
    }

    public static /* bridge */ /* synthetic */ zzrr zzf() {
        return zzb;
    }

    public static zzrr zzg() {
        return zzb;
    }

    public static zzrr zzi(byte[] r12) {
        return (zzrr) zznd.zzx(zzb, r12);
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzrq r82 = null;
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
        monitor-enter(zzrr.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzrr.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzrp(r82);
    L30:
        return new zzrr();
    L32:
        return zznd.zzF(zzb, "\u0000\t\u0000\u0001\u0001\u000b\t\u0000\u0001\u0000\u0001\u0004\u0003ဉ\u0000\u0004ဉ\u0001\u0005\f\u0007\u001b\b\f\tȈ\nȈ\u000bဉ\u0002", new Object[]{"zze", "zzf", "zzj", "zzk", "zzl", "zzn", zzri.class, "zzg", "zzh", "zzi", "zzm"});
    L34:
        return (byte) 1;
    }
}
