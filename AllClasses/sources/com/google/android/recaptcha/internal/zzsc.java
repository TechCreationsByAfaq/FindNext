package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class zzsc extends zznd implements zzoj {
    private static final zzsc zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private zznj zzl;
    private zzle zzm;
    private String zzn;
    private zzse zzo;
    private zzsa zzp;

    static {
        zzsc r02 = new zzsc();
        zzb = r02;
        zznd.zzI(zzsc.class, r02);
    }

    private zzsc() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zzk = "";
        this.zzl = zznd.zzA();
        this.zzm = zzle.zzb;
        this.zzn = "";
    }

    public static /* bridge */ /* synthetic */ zzsc zzg() {
        return zzb;
    }

    public static zzsc zzi() {
        return zzb;
    }

    public final String zzM() {
        return this.zzh;
    }

    public final String zzN() {
        return this.zzj;
    }

    public final String zzO() {
        return this.zzk;
    }

    public final List zzP() {
        return this.zzl;
    }

    public final boolean zzQ() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzR() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzS() {
        if ((this.zze & 256) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzT() {
        if ((this.zze & 64) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzle zzf() {
        return this.zzm;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzsn r82 = null;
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
        monitor-enter(zzsc.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzsc.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzsb(r82);
    L30:
        return new zzsc();
    L32:
        return zznd.zzF(zzb, "\u0000\u000b\u0000\u0001\u0001\f\u000b\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007%\bည\u0006\tለ\u0007\u000bဉ\b\fဉ\t", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
    L34:
        return (byte) 1;
    }

    public final zzse zzj() {
        zzse r02 = this.zzo;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzse.zzk();
    }

    public final String zzk() {
        return this.zzg;
    }

    public final String zzl() {
        return this.zzi;
    }
}
