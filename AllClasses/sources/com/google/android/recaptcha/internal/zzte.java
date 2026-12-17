package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzte extends zznd implements zzoj {
    private static final zzte zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zztc zzj;
    private int zzk;
    private zztl zzl;

    static {
        zzte r02 = new zzte();
        zzb = r02;
        zznd.zzI(zzte.class, r02);
    }

    private zzte() {
    }

    public static /* synthetic */ void zzM(zzte r12, int r22) {
        if (r22 == 1) goto L7;
        r12.zzh = r22 - 2;
        return;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void zzN(zzte r12, int r22) {
        if (r22 == 1) goto L7;
        r12.zzf = r22 - 2;
        return;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static zztd zzf() {
        return (zztd) zzb.zzq();
    }

    public static /* bridge */ /* synthetic */ zzte zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzte r02, int r12) {
        r02.zzg = r12;
    }

    public static /* synthetic */ void zzj(zzte r02, int r12) {
        r02.zzk = r12;
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r7, Object r8, Object r9) {
        int r72 = r7 - 1;
        if (r72 == 0) goto L34;
        if (r72 == 2) goto L32;
        if (r72 == 3) goto L30;
        zztj r82 = null;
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
        monitor-enter(zzte.class);
        r73 = zzd;     // Catch: Throwable -> L18
        if (r73 != null) goto L20;
        r73 = new zzmy(zzb);     // Catch: Throwable -> L18
        zzd = r73;     // Catch: Throwable -> L18
    L20:
        monitor-exit(zzte.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L26:
        return zzb;
    L28:
        return new zztd(r82);
    L30:
        return new zzte();
    L32:
        return zznd.zzF(zzb, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003\f\u0004\f\u0005ဉ\u0000\u0006\u000b\u0007ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
    L34:
        return (byte) 1;
    }

    public final int zzk() {
        switch(this.zzh) {
            case 0: goto L60;
            case 1: goto L59;
            case 2: goto L58;
            case 3: goto L57;
            case 4: goto L56;
            case 5: goto L55;
            case 6: goto L54;
            case 7: goto L53;
            case 8: goto L52;
            case 9: goto L51;
            case 10: goto L50;
            case 11: goto L49;
            case 12: goto L48;
            case 13: goto L47;
            case 14: goto L46;
            case 15: goto L45;
            case 16: goto L44;
            case 17: goto L43;
            case 18: goto L42;
            case 19: goto L41;
            case 20: goto L40;
            case 21: goto L39;
            case 22: goto L38;
            case 23: goto L37;
            case 24: goto L36;
            case 25: goto L35;
            case 26: goto L34;
            case 27: goto L33;
            case 28: goto L32;
            case 29: goto L31;
            case 30: goto L30;
            case 31: goto L29;
            case 32: goto L28;
            case 33: goto L27;
            case 34: goto L26;
            case 35: goto L25;
            case 36: goto L24;
            case 37: goto L23;
            case 38: goto L22;
            case 39: goto L21;
            case 40: goto L20;
            case 41: goto L19;
            case 42: goto L18;
            case 43: goto L17;
            case 44: goto L16;
            case 45: goto L15;
            case 46: goto L14;
            case 47: goto L13;
            case 48: goto L12;
            case 49: goto L11;
            case 50: goto L10;
            case 51: goto L9;
            case 52: goto L8;
            case 53: goto L7;
            case 54: goto L6;
            case 55: goto L5;
            default: goto L4;
        };
    L4:
        int r02 = 0;
    L61:
        if (r02 != 0) goto L64;
        return 1;
    L64:
        return r02;
    L5:
        r02 = 57;
        goto L61
    L6:
        r02 = 56;
        goto L61
    L7:
        r02 = 55;
        goto L61
    L8:
        r02 = 54;
        goto L61
    L9:
        r02 = 53;
        goto L61
    L10:
        r02 = 52;
        goto L61
    L11:
        r02 = 51;
        goto L61
    L12:
        r02 = 50;
        goto L61
    L13:
        r02 = 49;
        goto L61
    L14:
        r02 = 48;
        goto L61
    L15:
        r02 = 47;
        goto L61
    L16:
        r02 = 46;
        goto L61
    L17:
        r02 = 45;
        goto L61
    L18:
        r02 = 44;
        goto L61
    L19:
        r02 = 43;
        goto L61
    L20:
        r02 = 42;
        goto L61
    L21:
        r02 = 41;
        goto L61
    L22:
        r02 = 40;
        goto L61
    L23:
        r02 = 39;
        goto L61
    L24:
        r02 = 38;
        goto L61
    L25:
        r02 = 37;
        goto L61
    L26:
        r02 = 36;
        goto L61
    L27:
        r02 = 35;
        goto L61
    L28:
        r02 = 34;
        goto L61
    L29:
        r02 = 33;
        goto L61
    L30:
        r02 = 32;
        goto L61
    L31:
        r02 = 31;
        goto L61
    L32:
        r02 = 30;
        goto L61
    L33:
        r02 = 29;
        goto L61
    L34:
        r02 = 28;
        goto L61
    L35:
        r02 = 27;
        goto L61
    L36:
        r02 = 26;
        goto L61
    L37:
        r02 = 25;
        goto L61
    L38:
        r02 = 24;
        goto L61
    L39:
        r02 = 23;
        goto L61
    L40:
        r02 = 22;
        goto L61
    L41:
        r02 = 21;
        goto L61
    L42:
        r02 = 20;
        goto L61
    L43:
        r02 = 19;
        goto L61
    L44:
        r02 = 18;
        goto L61
    L45:
        r02 = 17;
        goto L61
    L46:
        r02 = 16;
        goto L61
    L47:
        r02 = 15;
        goto L61
    L48:
        r02 = 14;
        goto L61
    L49:
        r02 = 13;
        goto L61
    L50:
        r02 = 12;
        goto L61
    L51:
        r02 = 11;
        goto L61
    L52:
        r02 = 10;
        goto L61
    L53:
        r02 = 9;
        goto L61
    L54:
        r02 = 8;
        goto L61
    L55:
        r02 = 7;
        goto L61
    L56:
        r02 = 6;
        goto L61
    L57:
        r02 = 5;
        goto L61
    L58:
        r02 = 4;
        goto L61
    L59:
        r02 = 3;
        goto L61
    L60:
        r02 = 2;
        goto L61
    }

    public final int zzl() {
        switch(this.zzf) {
            case 0: goto L18;
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L4;
        };
    L4:
        int r02 = 0;
    L19:
        if (r02 != 0) goto L22;
        return 1;
    L22:
        return r02;
    L5:
        r02 = 15;
        goto L19
    L6:
        r02 = 14;
        goto L19
    L7:
        r02 = 13;
        goto L19
    L8:
        r02 = 12;
        goto L19
    L9:
        r02 = 11;
        goto L19
    L10:
        r02 = 10;
        goto L19
    L11:
        r02 = 9;
        goto L19
    L12:
        r02 = 8;
        goto L19
    L13:
        r02 = 7;
        goto L19
    L14:
        r02 = 6;
        goto L19
    L15:
        r02 = 5;
        goto L19
    L16:
        r02 = 4;
        goto L19
    L17:
        r02 = 3;
        goto L19
    L18:
        r02 = 2;
        goto L19
    }
}
