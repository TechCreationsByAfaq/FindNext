package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzry extends zznd implements zzoj {
    private static final zzry zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;

    static {
        zzry r02 = new zzry();
        zzb = r02;
        zznd.zzI(zzry.class, r02);
    }

    private zzry() {
        this.zzf = "";
    }

    public static /* bridge */ /* synthetic */ zzry zzf() {
        return zzb;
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
        monitor-enter(zzry.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzry.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzrx(r43);
    L33:
        return new zzry();
    L35:
        return zznd.zzF(zzb, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zze", "zzf"});
    L37:
        return (byte) 1;
    }
}
