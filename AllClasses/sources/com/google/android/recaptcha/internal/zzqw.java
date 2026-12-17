package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqw extends zznd implements zzoj {
    private static final zzqw zzb = null;
    private static volatile zzoq zzd;
    private String zze;
    private String zzf;

    static {
        zzqw r02 = new zzqw();
        zzb = r02;
        zznd.zzI(zzqw.class, r02);
    }

    private zzqw() {
        this.zze = "";
        this.zzf = "";
    }

    public static /* bridge */ /* synthetic */ zzqw zzf() {
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r22, Object r32, Object r42) {
        int r23 = r22 - 1;
        if (r23 == 0) goto L37;
        if (r23 == 2) goto L35;
        if (r23 == 3) goto L33;
        zzqv r43 = null;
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
        monitor-enter(zzqw.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzqw.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzqu(r43);
    L33:
        return new zzqw();
    L35:
        return zznd.zzF(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zze", "zzf"});
    L37:
        return (byte) 1;
    }
}
