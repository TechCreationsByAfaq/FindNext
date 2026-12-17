package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzsk extends zznd implements zzoj {
    private static final zzsk zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;

    static {
        zzsk r02 = new zzsk();
        zzb = r02;
        zznd.zzI(zzsk.class, r02);
    }

    private zzsk() {
        this.zzf = "";
        this.zzg = "";
    }

    public static zzsj zzf() {
        return (zzsj) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzsk zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzsk r12, String r22) {
        r22.getClass();
        r12.zze |= 2;
        r12.zzg = r22;
    }

    public static /* synthetic */ void zzj(zzsk r12, String r22) {
        r22.getClass();
        r12.zze |= 1;
        r12.zzf = r22;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r32, Object r42, Object r52) {
        int r33 = r32 - 1;
        if (r33 == 0) goto L36;
        if (r33 == 2) goto L34;
        if (r33 == 3) goto L32;
        zzsn r53 = null;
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
        monitor-enter(zzsk.class);
        r34 = zzd;     // Catch: Throwable -> L20
        if (r34 != null) goto L22;
        r34 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r34;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zzsk.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zzsj(r53);
    L32:
        return new zzsk();
    L34:
        return zznd.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L36:
        return (byte) 1;
    }
}
