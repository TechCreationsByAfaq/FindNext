package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzmg extends zznd implements zzoj {
    private static final zzmg zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private zznk zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private double zzj;
    private zzle zzk;
    private String zzl;
    private byte zzm;

    static {
        zzmg r02 = new zzmg();
        zzb = r02;
        zznd.zzI(zzmg.class, r02);
    }

    private zzmg() {
        this.zzm = 2;
        this.zzf = zzot.zze();
        this.zzg = "";
        this.zzk = zzle.zzb;
        this.zzl = "";
    }

    public static /* bridge */ /* synthetic */ zzmg zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        byte r92 = 1;
        int r72 = r7 - 1;
        if (r72 == 0) goto L37;
        if (r72 == 2) goto L35;
        if (r72 == 3) goto L33;
        zzmh r42 = null;
        if (r72 == 4) goto L31;
        if (r72 == 5) goto L29;
        if (r72 == 6) goto L14;
        if (r8 != null) goto L12;
        r92 = 0;
    L12:
        this.zzm = r92;
        return null;
    L14:
        zzoq r73 = zzd;
        if (r73 == null) goto L17;
    L27:
        return r73;
    L17:
        monitor-enter(zzmg.class);
        r73 = zzd;     // Catch: Throwable -> L21
        if (r73 != null) goto L23;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r73;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzmg.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzmd(r42);
    L33:
        return new zzmg();
    L35:
        return new zzou(zzb, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"zze", "zzf", zzmf.class, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
    L37:
        return Byte.valueOf(this.zzm);
    }
}
