package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzmc extends zznd implements zzoj {
    private static final zzmc zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh;
    private int zzi;

    static {
        zzmc r02 = new zzmc();
        zzb = r02;
        zznd.zzI(zzmc.class, r02);
    }

    private zzmc() {
        this.zzh = "";
    }

    public static /* bridge */ /* synthetic */ zzmc zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L31;
        if (r72 == 3) goto L30;
        zzmh r82 = null;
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
        monitor-enter(zzmc.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzmc.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzmb(r82);
    L30:
        return new zzmc();
    L31:
        zznh r83 = zzlp.zza;
        return new zzou(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004᠌\u0003", new Object[]{"zze", "zzf", r83, "zzg", r83, "zzh", "zzi", r83});
    L34:
        return (byte) 1;
    }
}
