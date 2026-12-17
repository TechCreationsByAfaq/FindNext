package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsx extends zznd implements zzoj {
    private static final zzsx zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private zzni zzh;
    private int zzi;
    private int zzj;

    static {
        zzsx r02 = new zzsx();
        zzb = r02;
        zznd.zzI(zzsx.class, r02);
    }

    private zzsx() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = zznd.zzy();
    }

    public static zzsv zzf() {
        return (zzsv) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsx zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzsx r12, String r22) {
        r22.getClass();
        r12.zze |= 2;
        r12.zzg = r22;
    }

    public static /* synthetic */ void zzj(zzsx r12, String r22) {
        r22.getClass();
        r12.zze |= 1;
        r12.zzf = r22;
    }

    public static /* synthetic */ void zzk(zzsx r02, int r12) {
        r02.zzi = 2;
        r02.zze |= 4;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzta r82 = null;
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
        monitor-enter(zzsx.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzsx.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzsv(r82);
    L30:
        return new zzsx();
    L32:
        return zznd.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003'\u0004᠌\u0002\u0005င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzsw.zza, "zzj"});
    L34:
        return (byte) 1;
    }
}
