package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzti extends zznd implements zzoj {
    private static final zzti zzb = null;
    private static volatile zzoq zzd;
    private zznk zze;
    private int zzf;

    static {
        zzti r02 = new zzti();
        zzb = r02;
        zznd.zzI(zzti.class, r02);
    }

    private zzti() {
        this.zze = zznd.zzB();
    }

    public static zztf zzf() {
        return (zztf) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzti zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzti r02, Iterable r12) {
        r02.zzl();
        zzko.zzc(r12, r02.zze);
    }

    public static /* synthetic */ void zzj(zzti r02, zzth r12) {
        r12.getClass();
        r02.zzl();
        r02.zze.add(r12);
    }

    public static /* synthetic */ void zzk(zzti r02, int r12) {
        r02.zzf = r12;
    }

    private final void zzl() {
        zznk r02 = this.zze;
        if (r02.zzc() == true) goto L6;
        this.zze = zznd.zzC(r02);
        return;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r32, Object r42, Object r52) {
        int r33 = r32 - 1;
        if (r33 == 0) goto L36;
        if (r33 == 2) goto L34;
        if (r33 == 3) goto L32;
        zztj r53 = null;
        if (r33 == 4) goto L30;
        if (r33 == 5) goto L28;
        if (r33 == 6) goto L13;
        return null;
    L13:
        zzoq r34 = zzd;
        if (r34 == null) goto L16;
    L26:
        return r34;
    L16:
        monitor-enter(zzti.class);
        r34 = zzd;     // Catch: Throwable -> L20
        if (r34 != null) goto L22;
        r34 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r34;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zzti.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zztf(r53);
    L32:
        return new zzti();
    L34:
        return zznd.zzF(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u000b", new Object[]{"zze", zzth.class, "zzf"});
    L36:
        return (byte) 1;
    }
}
