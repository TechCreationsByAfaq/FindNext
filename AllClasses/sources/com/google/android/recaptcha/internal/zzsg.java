package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsg extends zznd implements zzoj {
    private static final zzsg zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;

    static {
        zzsg r02 = new zzsg();
        zzb = r02;
        zznd.zzI(zzsg.class, r02);
    }

    private zzsg() {
        this.zzf = "";
    }

    public static zzsf zzf() {
        return (zzsf) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsg zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzsg r12, String r22) {
        r12.zze |= 1;
        r12.zzf = r22;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r22, Object r32, Object r42) {
        int r23 = r22 - 1;
        if (r23 == 0) goto L37;
        if (r23 == 2) goto L35;
        if (r23 == 3) goto L33;
        zzsn r43 = null;
        if (r23 == 4) goto L31;
        if (r23 == 5) goto L29;
        if (r23 == 6) goto L14;
        return null;
    L14:
        zzoq r24 = zzd;
        if (r24 == null) goto L17;
    L27:
        return r24;
    L17:
        monitor-enter(zzsg.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzsg.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzsf(r43);
    L33:
        return new zzsg();
    L35:
        return zznd.zzF(zzb, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zze", "zzf"});
    L37:
        return (byte) 1;
    }
}
