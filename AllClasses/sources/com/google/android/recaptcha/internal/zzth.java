package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzth extends zznd implements zzoj {
    private static final zzth zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private Object zzf;

    static {
        zzth r02 = new zzth();
        zzb = r02;
        zznd.zzI(zzth.class, r02);
    }

    private zzth() {
        this.zze = 0;
    }

    public static /* synthetic */ void zzM(zzth r12, float r22) {
        r12.zze = 9;
        r12.zzf = Float.valueOf(r22);
    }

    public static /* synthetic */ void zzN(zzth r12, int r22) {
        r12.zze = 4;
        r12.zzf = Integer.valueOf(r22);
    }

    public static /* synthetic */ void zzO(zzth r12, int r22) {
        r12.zze = 5;
        r12.zzf = Integer.valueOf(r22);
    }

    public static /* synthetic */ void zzP(zzth r12, long r22) {
        r12.zze = 7;
        r12.zzf = Long.valueOf(r22);
    }

    public static /* synthetic */ void zzQ(zzth r12, String r22) {
        r22.getClass();
        r12.zze = 11;
        r12.zzf = r22;
    }

    public static zztg zzf() {
        return (zztg) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzth zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzth r12, boolean r22) {
        r12.zze = 1;
        r12.zzf = Boolean.valueOf(r22);
    }

    public static /* synthetic */ void zzj(zzth r12, zzle r22) {
        r12.zze = 2;
        r12.zzf = r22;
    }

    public static /* synthetic */ void zzk(zzth r12, String r22) {
        r22.getClass();
        r12.zze = 3;
        r12.zzf = r22;
    }

    public static /* synthetic */ void zzl(zzth r12, double r22) {
        r12.zze = 10;
        r12.zzf = Double.valueOf(r22);
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r22, Object r32, Object r42) {
        int r23 = r22 - 1;
        if (r23 == 0) goto L37;
        if (r23 == 2) goto L35;
        if (r23 == 3) goto L33;
        zztj r43 = null;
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
        monitor-enter(zzth.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzth.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zztg(r43);
    L33:
        return new zzth();
    L35:
        return zznd.zzF(zzb, "\u0000\u000b\u0001\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001:\u0000\u0002=\u0000\u0003Ȼ\u0000\u0004B\u0000\u0005B\u0000\u0006>\u0000\u0007C\u0000\b6\u0000\t4\u0000\n3\u0000\u000bȻ\u0000", new Object[]{"zzf", "zze"});
    L37:
        return (byte) 1;
    }
}
