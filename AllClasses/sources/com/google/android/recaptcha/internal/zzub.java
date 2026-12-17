package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class zzub extends zznd implements zzoj {
    private static final zzub zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private zzni zzg;
    private zznj zzh;
    private zztl zzi;

    static {
        zzub r02 = new zzub();
        zzb = r02;
        zznd.zzI(zzub.class, r02);
    }

    private zzub() {
        this.zzf = "";
        this.zzg = zznd.zzy();
        this.zzh = zznd.zzA();
    }

    public static /* bridge */ /* synthetic */ zzub zzg() {
        return zzb;
    }

    public static zzub zzi(byte[] r12) {
        return (zzub) zznd.zzx(zzb, r12);
    }

    public final zztl zzf() {
        zztl r02 = this.zzi;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztl.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r52, Object r6, Object r7) {
        int r53 = r52 - 1;
        if (r53 == 0) goto L35;
        if (r53 == 2) goto L33;
        if (r53 == 3) goto L31;
        zzug r62 = null;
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
        monitor-enter(zzub.class);
        r54 = zzd;     // Catch: Throwable -> L19
        if (r54 != null) goto L21;
        r54 = new zzmy(zzb);     // Catch: Throwable -> L19
        zzd = r54;     // Catch: Throwable -> L19
    L21:
        monitor-exit(zzub.class);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L27:
        return zzb;
    L29:
        return new zzua(r62);
    L31:
        return new zzub();
    L33:
        return zznd.zzF(zzb, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ȉ\u0002'\u0003%\u0004ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L35:
        return (byte) 1;
    }

    public final String zzj() {
        return this.zzf;
    }

    public final List zzk() {
        return this.zzh;
    }
}
