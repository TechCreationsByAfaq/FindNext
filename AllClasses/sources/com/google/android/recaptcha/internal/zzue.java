package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzue extends zznd implements zzoj {
    private static final zzue zzb = null;
    private static volatile zzoq zzd;
    private int zze;
    private Object zzf;

    static {
        zzue r02 = new zzue();
        zzb = r02;
        zznd.zzI(zzue.class, r02);
    }

    private zzue() {
        this.zze = 0;
    }

    public static /* bridge */ /* synthetic */ zzue zzN() {
        return zzb;
    }

    public final zzle zzM() {
        if (this.zze != 3) goto L7;
        return (zzle) this.zzf;
    L7:
        return zzle.zzb;
    }

    public final String zzO() {
        if (this.zze == 4) goto L5;
        return "";
    L5:
        return (String) this.zzf;
    }

    public final String zzP() {
        if (this.zze == 12) goto L5;
        return "";
    L5:
        return (String) this.zzf;
    }

    public final boolean zzQ() {
        if (this.zze == 2) goto L5;
        return false;
    L5:
        return ((Boolean) this.zzf).booleanValue();
    }

    public final boolean zzR() {
        if (this.zze != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final int zzS() {
        switch(this.zze) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L12;
            case 13: goto L10;
            case 14: goto L8;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return 15;
    L8:
        return 14;
    L10:
        return 13;
    L12:
        return 12;
    L14:
        return 11;
    L16:
        return 10;
    L18:
        return 9;
    L20:
        return 8;
    L22:
        return 7;
    L24:
        return 6;
    L26:
        return 5;
    L28:
        return 4;
    L30:
        return 3;
    L32:
        return 2;
    L34:
        return 1;
    L36:
        return 16;
    }

    public final double zzf() {
        if (this.zze == 11) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.zzf).doubleValue();
    }

    public final float zzg() {
        if (this.zze == 10) goto L5;
        return 0.0f;
    L5:
        return ((Float) this.zzf).floatValue();
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int r22, Object r32, Object r42) {
        int r23 = r22 - 1;
        if (r23 == 0) goto L37;
        if (r23 == 2) goto L35;
        if (r23 == 3) goto L33;
        zzug r43 = null;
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
        monitor-enter(zzue.class);
        r24 = zzd;     // Catch: Throwable -> L21
        if (r24 != null) goto L23;
        r24 = new zzmy(zzb);     // Catch: Throwable -> L21
        zzd = r24;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzue.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        return zzb;
    L31:
        return new zzud(r43);
    L33:
        return new zzue();
    L35:
        return zznd.zzF(zzb, "\u0000\u000f\u0001\u0000\u0001\u000f\u000f\u0000\u0000\u0000\u0001>\u0000\u0002:\u0000\u0003=\u0000\u0004Ȼ\u0000\u0005B\u0000\u0006B\u0000\u0007>\u0000\bC\u0000\t6\u0000\n4\u0000\u000b3\u0000\fȻ\u0000\r:\u0000\u000e?\u0000\u000f?\u0000", new Object[]{"zzf", "zze"});
    L37:
        return (byte) 1;
    }

    public final int zzi() {
        if (this.zze == 1) goto L5;
        return 0;
    L5:
        return ((Integer) this.zzf).intValue();
    }

    public final int zzj() {
        if (this.zze == 5) goto L5;
        return 0;
    L5:
        return ((Integer) this.zzf).intValue();
    }

    public final int zzk() {
        if (this.zze == 6) goto L5;
        return 0;
    L5:
        return ((Integer) this.zzf).intValue();
    }

    public final long zzl() {
        if (this.zze == 8) goto L5;
        return 0;
    L5:
        return ((Long) this.zzf).longValue();
    }
}
