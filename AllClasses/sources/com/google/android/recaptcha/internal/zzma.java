package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzma extends zzna implements zzoj {
    private static final zzma zzd = null;
    private static volatile zzoq zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private byte zzm;

    static {
        zzma r02 = new zzma();
        zzd = r02;
        zznd.zzI(zzma.class, r02);
    }

    private zzma() {
        this.zzm = 2;
    }

    public static /* bridge */ /* synthetic */ zzma zzf() {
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
        this.zzm = r92;
        return null;
    L14:
        zzoq r73 = zze;
        if (r73 == null) goto L17;
    L27:
        return r73;
    L17:
        monitor-enter(zzma.class);
        r73 = zze;     // Catch: Throwable -> L21
        if (r73 != null) goto L23;
        r73 = new zzmy(zzd);     // Catch: Throwable -> L21
        zze = r73;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzma.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzd;
    L31:
        return new zzlt(r42);
    L33:
        return new zzma();
    L35:
        return new zzou(zzd, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005", new Object[]{"zzf", "zzg", zzlv.zza, "zzh", zzlu.zza, "zzi", zzly.zza, "zzj", zzlz.zza, "zzk", zzlx.zza, "zzl", zzlw.zza});
    L37:
        return Byte.valueOf(this.zzm);
    }
}
