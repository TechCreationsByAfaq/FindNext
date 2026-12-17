package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zztx extends zznd implements zzoj {
    private static final zztx zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private Object zzf;

    static {
        zztx r02 = new zztx();
        zzb = r02;
        zznd.zzI(zztx.class, r02);
    }

    private zztx() {
        this.zze = 0;
    }

    public static /* synthetic */ void zzM(zztx r02, zzrr r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze = 2;
    }

    public static zztw zzi() {
        return (zztw) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zztx zzj() {
        return zzb;
    }

    public static zztx zzk(byte[] r12) {
        return (zztx) zznd.zzx(zzb, r12);
    }

    public static /* synthetic */ void zzl(zztx r02, zzrc r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze = 1;
    }

    public final int zzN() {
        int r02 = this.zze;
        if (r02 == 0) goto L11;
        int r12 = 1;
        if (r02 == 1) goto L10;
        r12 = 2;
        if (r02 == 2) goto L10;
        return 0;
    L10:
        return r12;
    L11:
        return 3;
    }

    public final zzrc zzf() {
        if (this.zze != 1) goto L7;
        return (zzrc) this.zzf;
    L7:
        return zzrc.zzk();
    }

    public final zzrr zzg() {
        if (this.zze != 2) goto L7;
        return (zzrr) this.zzf;
    L7:
        return zzrr.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r42, Object r52, Object r6) {
        int r43 = r42 - 1;
        if (r43 == 0) goto L36;
        if (r43 == 2) goto L34;
        if (r43 == 3) goto L32;
        zzug r53 = null;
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
        monitor-enter(zztx.class);
        r44 = zzd;     // Catch: Throwable -> L20
        if (r44 != null) goto L22;
        r44 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r44;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zztx.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zztw(r53);
    L32:
        return new zztx();
    L34:
        return zznd.zzF(zzb, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzf", "zze", zzrc.class, zzrr.class});
    L36:
        return (byte) 1;
    }
}
