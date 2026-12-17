package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzmf extends zznd implements zzoj {
    private static final zzmf zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private boolean zzg;
    private byte zzh;

    static {
        zzmf r02 = new zzmf();
        zzb = r02;
        zznd.zzI(zzmf.class, r02);
    }

    private zzmf() {
        this.zzh = 2;
        this.zzf = "";
    }

    public static /* bridge */ /* synthetic */ zzmf zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r42, Object r52, Object r6) {
        byte r62 = 1;
        int r43 = r42 - 1;
        if (r43 == 0) goto L39;
        if (r43 == 2) goto L37;
        if (r43 == 3) goto L35;
        zzmh r22 = null;
        if (r43 == 4) goto L33;
        if (r43 == 5) goto L31;
        if (r43 == 6) goto L16;
        if (r52 != null) goto L14;
        r62 = 0;
    L14:
        this.zzh = r62;
        return null;
    L16:
        zzoq r44 = zzd;
        if (r44 == null) goto L19;
    L29:
        return r44;
    L19:
        monitor-enter(zzmf.class);
        r44 = zzd;     // Catch: Throwable -> L23
        if (r44 != null) goto L25;
        r44 = new zzmy(zzb);     // Catch: Throwable -> L23
        zzd = r44;     // Catch: Throwable -> L23
    L25:
        monitor-exit(zzmf.class);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L31:
        return zzb;
    L33:
        return new zzme(r22);
    L35:
        return new zzmf();
    L37:
        return new zzou(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L39:
        return Byte.valueOf(this.zzh);
    }
}
