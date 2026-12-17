package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzrc extends zznd implements zzoj {
    private static final zzrc zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private Object zzg;
    private int zzh;
    private int zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private long zzn;
    private zzml zzo;
    private int zzp;
    private zzqq zzq;
    private zzro zzr;
    private String zzs;
    private zzpj zzt;
    private zzml zzu;
    private zzni zzv;
    private int zzw;

    static {
        zzrc r02 = new zzrc();
        zzb = r02;
        zznd.zzI(zzrc.class, r02);
    }

    private zzrc() {
        this.zzf = 0;
        this.zzj = "";
        this.zzk = "";
        this.zzl = "";
        this.zzm = "";
        this.zzs = "";
        this.zzv = zznd.zzy();
    }

    public static /* synthetic */ void zzO(zzrc r12, int r22) {
        zzni r23 = r12.zzv;
        if (r23.zzc() == true) goto L5;
        r12.zzv = zznd.zzz(r23);
    L5:
        r12.zzv.zzh(0);
    }

    public static /* synthetic */ void zzP(zzrc r02, String r12) {
        r12.getClass();
        r02.zzj = r12;
    }

    public static /* synthetic */ void zzQ(zzrc r02, long r12) {
        r02.zzn = r12;
    }

    public static /* synthetic */ void zzR(zzrc r02, zzqq r12) {
        r02.zzq = r12;
        r02.zze |= 2;
    }

    public static /* synthetic */ void zzS(zzrc r02, String r12) {
        r12.getClass();
        r02.zzk = r12;
    }

    public static /* synthetic */ void zzT(zzrc r02, zzro r12) {
        r12.getClass();
        r02.zzr = r12;
        r02.zze |= 4;
    }

    public static /* synthetic */ void zzU(zzrc r12, int r22) {
        r12.zze |= 32;
        r12.zzw = r22;
    }

    public static /* synthetic */ void zzV(zzrc r02, String r12) {
        r02.zzs = r12;
    }

    public static /* synthetic */ void zzW(zzrc r02, String r12) {
        r02.zzl = r12;
    }

    public static /* synthetic */ void zzaa(zzrc r02, int r12) {
        r02.zzh = r12 - 2;
    }

    public static /* synthetic */ void zzab(zzrc r12, int r22) {
        if (r22 == 1) goto L7;
        r12.zzi = r22 - 2;
        return;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void zzac(zzrc r02, int r12) {
        r02.zzp = r12 - 2;
    }

    public static zzra zzi() {
        return (zzra) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzrc zzj() {
        return zzb;
    }

    public static zzrc zzk() {
        return zzb;
    }

    public static zzrc zzl(byte[] r12) {
        return (zzrc) zznd.zzx(zzb, r12);
    }

    public final String zzM() {
        return this.zzk;
    }

    public final String zzN() {
        return this.zzl;
    }

    public final boolean zzX() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzY() {
        switch(this.zzh) {
            case 0: goto L45;
            case 1: goto L44;
            case 2: goto L43;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L40;
            case 6: goto L39;
            case 7: goto L38;
            case 8: goto L37;
            case 9: goto L36;
            case 10: goto L35;
            case 11: goto L34;
            case 12: goto L33;
            case 13: goto L32;
            case 14: goto L31;
            case 15: goto L30;
            case 16: goto L29;
            case 17: goto L28;
            case 18: goto L27;
            case 19: goto L26;
            case 20: goto L25;
            case 21: goto L24;
            case 22: goto L23;
            case 23: goto L22;
            case 24: goto L21;
            case 25: goto L20;
            case 26: goto L19;
            case 27: goto L18;
            case 28: goto L17;
            case 29: goto L16;
            case 30: goto L15;
            case 31: goto L14;
            case 32: goto L13;
            case 33: goto L12;
            case 34: goto L11;
            case 35: goto L10;
            case 36: goto L9;
            case 37: goto L8;
            case 38: goto L7;
            case 39: goto L6;
            case 40: goto L5;
            default: goto L4;
        };
    L4:
        int r02 = 0;
    L46:
        if (r02 != 0) goto L49;
        return 1;
    L49:
        return r02;
    L5:
        r02 = 42;
        goto L46
    L6:
        r02 = 41;
        goto L46
    L7:
        r02 = 40;
        goto L46
    L8:
        r02 = 39;
        goto L46
    L9:
        r02 = 38;
        goto L46
    L10:
        r02 = 37;
        goto L46
    L11:
        r02 = 36;
        goto L46
    L12:
        r02 = 35;
        goto L46
    L13:
        r02 = 34;
        goto L46
    L14:
        r02 = 33;
        goto L46
    L15:
        r02 = 32;
        goto L46
    L16:
        r02 = 31;
        goto L46
    L17:
        r02 = 30;
        goto L46
    L18:
        r02 = 29;
        goto L46
    L19:
        r02 = 28;
        goto L46
    L20:
        r02 = 27;
        goto L46
    L21:
        r02 = 26;
        goto L46
    L22:
        r02 = 25;
        goto L46
    L23:
        r02 = 24;
        goto L46
    L24:
        r02 = 23;
        goto L46
    L25:
        r02 = 22;
        goto L46
    L26:
        r02 = 21;
        goto L46
    L27:
        r02 = 20;
        goto L46
    L28:
        r02 = 19;
        goto L46
    L29:
        r02 = 18;
        goto L46
    L30:
        r02 = 17;
        goto L46
    L31:
        r02 = 16;
        goto L46
    L32:
        r02 = 15;
        goto L46
    L33:
        r02 = 14;
        goto L46
    L34:
        r02 = 13;
        goto L46
    L35:
        r02 = 12;
        goto L46
    L36:
        r02 = 11;
        goto L46
    L37:
        r02 = 10;
        goto L46
    L38:
        r02 = 9;
        goto L46
    L39:
        r02 = 8;
        goto L46
    L40:
        r02 = 7;
        goto L46
    L41:
        r02 = 6;
        goto L46
    L42:
        r02 = 5;
        goto L46
    L43:
        r02 = 4;
        goto L46
    L44:
        r02 = 3;
        goto L46
    L45:
        r02 = 2;
        goto L46
    }

    public final int zzZ() {
        int r02 = this.zzp;
        int r12 = 2;
        if (r02 == 0) goto L9;
        if (r02 == 1) goto L8;
        if (r02 == 2) goto L7;
        r12 = 0;
        goto L9
    L7:
        r12 = 4;
        goto L9
    L8:
        r12 = 3;
    L9:
        if (r12 != 0) goto L11;
        return 1;
    L11:
        return r12;
    }

    @Deprecated
    public final long zzf() {
        return this.zzn;
    }

    public final zzqq zzg() {
        zzqq r02 = this.zzq;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzqq.zzj();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zzrb r82 = null;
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
        monitor-enter(zzrc.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzrc.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zzra(r82);
    L30:
        return new zzrc();
    L32:
        return zznd.zzF(zzb, "\u0000\u0011\u0001\u0001\u0001\u0013\u0011\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003\u0003\u0004\f\u0005ဉ\u0001\u0006ဉ\u0002\u0007Ȉ\bȈ\tȈ\nဉ\u0000\u000bဉ\u0003\rဉ\u0004\u000eȈ\u000f<\u0000\u0011'\u0012င\u0005\u0013\f", new Object[]{"zzg", "zzf", "zze", "zzh", "zzk", "zzn", "zzp", "zzq", "zzr", "zzs", "zzl", "zzm", "zzo", "zzt", "zzu", "zzj", zzqg.class, "zzv", "zzw", "zzi"});
    L34:
        return (byte) 1;
    }
}
