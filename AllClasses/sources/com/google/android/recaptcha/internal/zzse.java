package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzse extends zznd implements zzoj {
    private static final zzse zzb = null;
    private static volatile zzoq zzd;
    private zzle zze;
    private String zzf;
    private long zzg;
    private zzle zzh;
    private String zzi;
    private String zzj;

    static {
        zzse r02 = new zzse();
        zzb = r02;
        zznd.zzI(zzse.class, r02);
    }

    private zzse() {
        zzle r02 = zzle.zzb;
        this.zze = r02;
        this.zzf = "";
        this.zzh = r02;
        this.zzi = "";
        this.zzj = "";
    }

    public static /* bridge */ /* synthetic */ zzse zzj() {
        return zzb;
    }

    public static zzse zzk() {
        return zzb;
    }

    public final long zzf() {
        return this.zzg;
    }

    public final zzle zzg() {
        return this.zzh;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r6, Object r7, Object r8) {
        int r62 = r6 - 1;
        if (r62 == 0) goto L34;
        if (r62 == 2) goto L32;
        if (r62 == 3) goto L30;
        zzsn r72 = null;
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
        monitor-enter(zzse.class);
        r63 = zzd;     // Catch: Throwable -> L18
        if (r63 != null) goto L20;
        r63 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r63;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzse.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzsd(r72);
    L30:
        return new zzse();
    L32:
        return zznd.zzF(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\u0002\u0004\n\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L34:
        return (byte) 1;
    }

    public final zzle zzi() {
        return this.zze;
    }

    public final String zzl() {
        return this.zzf;
    }
}
