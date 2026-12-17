package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzls extends zzna implements zzoj {
    private static final zzls zzd = null;
    private static volatile zzoq zze;
    private int zzf;
    private boolean zzg;
    private zzma zzh;
    private boolean zzi;
    private zzmc zzj;
    private zznk zzk;
    private byte zzl;

    static {
        zzls r02 = new zzls();
        zzd = r02;
        zznd.zzI(zzls.class, r02);
    }

    private zzls() {
        this.zzl = 2;
        this.zzk = zzot.zze();
    }

    public static /* bridge */ /* synthetic */ zzls zzf() {
        return zzd;
    }

    public static zzls zzg() {
        return zzd;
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
        this.zzl = r92;
        return null;
    L14:
        zzoq r73 = zze;
        if (r73 == null) goto L17;
    L27:
        return r73;
    L17:
        monitor-enter(zzls.class);
        r73 = zze;     // Catch: Throwable -> L21
        if (r73 != null) goto L23;
        r73 = new zzmy(zzd);     // Catch: Throwable -> L21
        zze = r73;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzls.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzd;
    L31:
        return new zzlr(r42);
    L33:
        return new zzls();
    L35:
        return new zzou(zzd, "\u0001\u0005\u0000\u0001\u0001ϧ\u0005\u0000\u0001\u0002\u0001ဇ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဉ\u0003ϧЛ", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzmg.class});
    L37:
        return Byte.valueOf(this.zzl);
    }
}
