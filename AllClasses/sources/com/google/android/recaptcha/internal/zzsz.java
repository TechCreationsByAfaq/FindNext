package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsz extends zznd implements zzoj {
    private static final zzsz zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private zznk zzg;

    static {
        zzsz r02 = new zzsz();
        zzb = r02;
        zznd.zzI(zzsz.class, r02);
    }

    private zzsz() {
        this.zzf = "";
        this.zzg = zznd.zzB();
    }

    public static zzsy zzf() {
        return (zzsy) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsz zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzsz r02, Iterable r12) {
        r02.zzl();
        zzko.zzc(r12, r02.zzg);
    }

    public static /* synthetic */ void zzj(zzsz r02, zzsx r12) {
        r12.getClass();
        r02.zzl();
        r02.zzg.add(r12);
    }

    public static /* synthetic */ void zzk(zzsz r12, String r22) {
        r22.getClass();
        r12.zze |= 1;
        r12.zzf = r22;
    }

    private final void zzl() {
        zznk r02 = this.zzg;
        if (r02.zzc() == true) goto L6;
        this.zzg = zznd.zzC(r02);
        return;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r42, Object r52, Object r6) {
        int r43 = r42 - 1;
        if (r43 == 0) goto L36;
        if (r43 == 2) goto L34;
        if (r43 == 3) goto L32;
        zzta r53 = null;
        if (r43 == 4) goto L30;
        if (r43 == 5) goto L28;
        if (r43 == 6) goto L13;
        return null;
    L13:
        zzoq r44 = zzd;
        if (r44 == null) goto L16;
    L26:
        return r44;
    L16:
        monitor-enter(zzsz.class);
        r44 = zzd;     // Catch: Throwable -> L20
        if (r44 != null) goto L22;
        r44 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r44;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zzsz.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zzsy(r53);
    L32:
        return new zzsz();
    L34:
        return zznd.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zze", "zzg", zzsx.class, "zzf"});
    L36:
        return (byte) 1;
    }
}
