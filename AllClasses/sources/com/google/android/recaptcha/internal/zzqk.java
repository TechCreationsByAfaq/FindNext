package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzqk extends zznd implements zzoj {
    private static final zzqk zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private zzni zzk;

    static {
        zzqk r02 = new zzqk();
        zzb = r02;
        zznd.zzI(zzqk.class, r02);
    }

    private zzqk() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zzk = zznd.zzy();
    }

    public static /* synthetic */ void zzM(zzqk r02, String r12) {
        r12.getClass();
        r02.zzf = r12;
    }

    public static /* synthetic */ void zzN(zzqk r02, String r12) {
        r12.getClass();
        r02.zzi = r12;
    }

    public static /* synthetic */ void zzO(zzqk r02, String r12) {
        r02.zzg = "18.6.1";
    }

    public static zzqh zzf() {
        return (zzqh) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzqk zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzqk r22, Iterable r32) {
        zzni r02 = r22.zzk;
        if (r02.zzc() == true) goto L5;
        r22.zzk = zznd.zzz(r02);
    L5:
        Iterator r33 = r32.iterator();
    L7:
        if (r33.hasNext() == false) goto L9;
        zzqi r03 = (zzqi) r33.next();
        r22.zzk.zzh(r03.zza());
        goto L7
    }

    public static /* synthetic */ void zzj(zzqk r02, int r12) {
        r02.zze = r12;
    }

    public static /* synthetic */ void zzk(zzqk r02, String r12) {
        r12.getClass();
        r02.zzj = r12;
    }

    public static /* synthetic */ void zzl(zzqk r02, String r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzqj r82 = null;
        if (r72 == 4) goto L28;
        if (r72 == 5) goto L26;
        if (r72 == 6) goto L11;
        return null;
    L11:
        zzoq r73 = zzd;
        if (r73 == null) goto L14;
    L24:
        return r73;
    L14:
        monitor-enter(zzqk.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzqk.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzqh(r82);
    L30:
        return new zzqk();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007,", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L34:
        return (byte) 1;
    }
}
