package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzrl extends zznd implements zzoj {
    private static final zzrl zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private zzml zzf;
    private zzpj zzg;
    private zzml zzh;
    private zzpj zzi;

    static {
        zzrl r02 = new zzrl();
        zzb = r02;
        zznd.zzI(zzrl.class, r02);
    }

    private zzrl() {
    }

    public static zzrj zzf() {
        return (zzrj) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzrl zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzrl r02, zzpj r12) {
        r12.getClass();
        r02.zzi = r12;
        r02.zze |= 8;
    }

    public static /* synthetic */ void zzj(zzrl r02, zzml r12) {
        r12.getClass();
        r02.zzh = r12;
        r02.zze |= 4;
    }

    public static /* synthetic */ void zzk(zzrl r02, zzpj r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 2;
    }

    public static /* synthetic */ void zzl(zzrl r02, zzml r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r52, Object r6, Object r7) {
        int r53 = r52 - 1;
        if (r53 == 0) goto L35;
        if (r53 == 2) goto L33;
        if (r53 == 3) goto L31;
        zzrk r62 = null;
        if (r53 == 4) goto L29;
        if (r53 == 5) goto L27;
        if (r53 == 6) goto L12;
        return null;
    L12:
        zzoq r54 = zzd;
        if (r54 == null) goto L15;
    L25:
        return r54;
    L15:
        monitor-enter(zzrl.class);
        r54 = zzd;     // Catch: Throwable -> L19
        if (r54 != null) goto L21;
        r54 = new zzmy(zzb);     // Catch: Throwable -> L19
        zzd = r54;     // Catch: Throwable -> L19
    L21:
        monitor-exit(zzrl.class);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L27:
        return zzb;
    L29:
        return new zzrj(r62);
    L31:
        return new zzrl();
    L33:
        return zznd.zzF(zzb, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L35:
        return (byte) 1;
    }
}
