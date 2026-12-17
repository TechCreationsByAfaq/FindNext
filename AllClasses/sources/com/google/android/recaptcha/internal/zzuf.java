package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class zzuf extends zznd implements zzoj {
    private static final zzuf zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private int zzf;
    private zznk zzg;

    static {
        zzuf r02 = new zzuf();
        zzb = r02;
        zznd.zzI(zzuf.class, r02);
        zzls r22 = zzls.zzg();
        zzpw r03 = zzpw.zzi;
        zznd.zzs(r22, "", null, null, 490775251, r03, String.class);
        zznd.zzs(zzls.zzg(), "", null, null, 490775252, r03, String.class);
    }

    private zzuf() {
        this.zzg = zznd.zzB();
    }

    public static /* bridge */ /* synthetic */ zzuf zzi() {
        return zzb;
    }

    public final int zzf() {
        return this.zze;
    }

    public final int zzg() {
        return this.zzf;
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
        monitor-enter(zzuf.class);
        r44 = zzd;     // Catch: Throwable -> L20
        if (r44 != null) goto L22;
        r44 = new zzmy(zzb);     // Catch: Throwable -> L20
        zzd = r44;     // Catch: Throwable -> L20
    L22:
        monitor-exit(zzuf.class);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L28:
        return zzb;
    L30:
        return new zzuc(r53);
    L32:
        return new zzuf();
    L34:
        return zznd.zzF(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002\u000b\u0003\u001b", new Object[]{"zze", "zzf", "zzg", zzue.class});
    L36:
        return (byte) 1;
    }

    public final List zzj() {
        return this.zzg;
    }

    public final int zzk() {
        switch(this.zze) {
            case 0: goto L46;
            case 1: goto L45;
            case 2: goto L44;
            case 3: goto L43;
            case 4: goto L42;
            case 5: goto L41;
            case 6: goto L40;
            case 7: goto L39;
            case 8: goto L38;
            case 9: goto L37;
            case 10: goto L36;
            case 11: goto L35;
            case 12: goto L34;
            case 13: goto L33;
            case 14: goto L32;
            case 15: goto L31;
            case 16: goto L30;
            case 17: goto L29;
            case 18: goto L28;
            case 19: goto L27;
            case 20: goto L26;
            case 21: goto L25;
            case 22: goto L24;
            case 23: goto L23;
            case 24: goto L22;
            case 25: goto L21;
            case 26: goto L20;
            case 27: goto L19;
            case 28: goto L18;
            case 29: goto L17;
            case 30: goto L16;
            case 31: goto L15;
            case 32: goto L14;
            case 33: goto L13;
            case 34: goto L12;
            case 35: goto L11;
            case 36: goto L10;
            case 37: goto L9;
            case 38: goto L8;
            case 39: goto L7;
            case 40: goto L6;
            case 41: goto L5;
            default: goto L4;
        };
    L4:
        int r02 = 0;
    L47:
        if (r02 != 0) goto L50;
        return 1;
    L50:
        return r02;
    L5:
        r02 = 43;
        goto L47
    L6:
        r02 = 42;
        goto L47
    L7:
        r02 = 41;
        goto L47
    L8:
        r02 = 40;
        goto L47
    L9:
        r02 = 39;
        goto L47
    L10:
        r02 = 38;
        goto L47
    L11:
        r02 = 37;
        goto L47
    L12:
        r02 = 36;
        goto L47
    L13:
        r02 = 35;
        goto L47
    L14:
        r02 = 34;
        goto L47
    L15:
        r02 = 33;
        goto L47
    L16:
        r02 = 32;
        goto L47
    L17:
        r02 = 31;
        goto L47
    L18:
        r02 = 30;
        goto L47
    L19:
        r02 = 29;
        goto L47
    L20:
        r02 = 28;
        goto L47
    L21:
        r02 = 27;
        goto L47
    L22:
        r02 = 26;
        goto L47
    L23:
        r02 = 25;
        goto L47
    L24:
        r02 = 24;
        goto L47
    L25:
        r02 = 23;
        goto L47
    L26:
        r02 = 22;
        goto L47
    L27:
        r02 = 21;
        goto L47
    L28:
        r02 = 20;
        goto L47
    L29:
        r02 = 19;
        goto L47
    L30:
        r02 = 18;
        goto L47
    L31:
        r02 = 17;
        goto L47
    L32:
        r02 = 16;
        goto L47
    L33:
        r02 = 15;
        goto L47
    L34:
        r02 = 14;
        goto L47
    L35:
        r02 = 13;
        goto L47
    L36:
        r02 = 12;
        goto L47
    L37:
        r02 = 11;
        goto L47
    L38:
        r02 = 10;
        goto L47
    L39:
        r02 = 9;
        goto L47
    L40:
        r02 = 8;
        goto L47
    L41:
        r02 = 7;
        goto L47
    L42:
        r02 = 6;
        goto L47
    L43:
        r02 = 5;
        goto L47
    L44:
        r02 = 4;
        goto L47
    L45:
        r02 = 3;
        goto L47
    L46:
        r02 = 2;
        goto L47
    }
}
