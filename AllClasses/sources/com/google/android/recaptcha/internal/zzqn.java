package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqn extends zznd implements zzoj {
    private static final zzqn zzb = null;
    private static volatile zzoq zzd;
    private zzle zze;
    private String zzf;
    private zzle zzg;
    private String zzh;
    private String zzi;
    private zzle zzj;
    private String zzk;
    private zzle zzl;

    static {
        zzqn r02 = new zzqn();
        zzb = r02;
        zznd.zzI(zzqn.class, r02);
    }

    private zzqn() {
        zzle r02 = zzle.zzb;
        this.zze = r02;
        this.zzf = "";
        this.zzg = r02;
        this.zzh = "";
        this.zzi = "";
        this.zzj = r02;
        this.zzk = "";
        this.zzl = r02;
    }

    public static /* bridge */ /* synthetic */ zzqn zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzqm r82 = null;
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
        monitor-enter(zzqn.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzqn.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzql(r82);
    L30:
        return new zzqn();
    L32:
        return zznd.zzF(zzb, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006\n\u0007Ȉ\b\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
    L34:
        return (byte) 1;
    }
}
