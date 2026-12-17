package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqt extends zznd implements zzoj {
    private static final zzqt zzb = null;
    private static volatile zzoq zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    static {
        zzqt r02 = new zzqt();
        zzb = r02;
        zznd.zzI(zzqt.class, r02);
    }

    private zzqt() {
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    public static /* bridge */ /* synthetic */ zzqt zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r6, Object r7, Object r8) {
        int r62 = r6 - 1;
        if (r62 == 0) goto L34;
        if (r62 == 2) goto L32;
        if (r62 == 3) goto L30;
        zzqs r72 = null;
        if (r62 == 4) goto L28;
        if (r62 == 5) goto L26;
        if (r62 == 6) goto L11;
        return null;
    L11:
        zzoq r63 = zzd;
        if (r63 == null) goto L14;
    L24:
        return r63;
    L14:
        monitor-enter(zzqt.class);
        r63 = zzd;     // Catch: Throwable -> L18
        if (r63 != null) goto L20;
        r63 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r63;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzqt.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzqr(r72);
    L30:
        return new zzqt();
    L32:
        return zznd.zzF(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L34:
        return (byte) 1;
    }
}
