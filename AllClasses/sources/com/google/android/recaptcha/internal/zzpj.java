package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzpj extends zznd implements zzoj {
    private static final zzpj zzb = null;
    private static volatile zzoq zzd;
    private long zze;
    private int zzf;

    static {
        zzpj r02 = new zzpj();
        zzb = r02;
        zznd.zzI(zzpj.class, r02);
    }

    private zzpj() {
    }

    public static zzph zzi() {
        return (zzph) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzpj zzj() {
        return zzb;
    }

    public static /* synthetic */ void zzk(zzpj r02, int r12) {
        r02.zzf = r12;
    }

    public static /* synthetic */ void zzl(zzpj r02, long r12) {
        r02.zze = r12;
    }

    public final int zzf() {
        return this.zzf;
    }

    public final long zzg() {
        return this.zze;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r22, Object r32, Object r42) {
        int r23 = r22 - 1;
        if (r23 == 0) goto L37;
        if (r23 == 2) goto L35;
        if (r23 == 3) goto L33;
        zzpi r43 = null;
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
        monitor-enter(zzpj.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzpj.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzph(r43);
    L33:
        return new zzpj();
    L35:
        return new zzou(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zze", "zzf"});
    L37:
        return (byte) 1;
    }
}
