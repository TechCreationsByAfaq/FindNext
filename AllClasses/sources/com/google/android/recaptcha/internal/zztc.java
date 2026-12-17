package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zztc extends zznd implements zzoj {
    private static final zztc zzb = null;
    private static volatile zzoq zzd;
    private String zze;
    private String zzf;
    private String zzg;

    static {
        zztc r02 = new zztc();
        zzb = r02;
        zznd.zzI(zztc.class, r02);
    }

    private zztc() {
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
    }

    public static /* bridge */ /* synthetic */ zztc zzf() {
        return zzb;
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
        monitor-enter(zztc.class);
        r34 = zzd;     // Catch: Throwable -> L20
        if (r34 != null) goto L22;
        r34 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r34;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zztc.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zztb(r53);
    L32:
        return new zztc();
    L34:
        return zznd.zzF(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zze", "zzf", "zzg"});
    L36:
        return (byte) 1;
    }
}
