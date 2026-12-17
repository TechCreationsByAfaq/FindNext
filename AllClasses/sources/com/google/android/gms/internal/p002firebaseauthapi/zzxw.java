package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxw extends zzalf<zzxw, zza> implements zzamo {
    private static final zzxw zzc = null;
    private static volatile zzamv<zzxw> zzd;
    private int zze;
    private String zzf;
    private zzxb zzg;

    public static final class zza extends zzalf.zzb<zzxw, zza> implements zzamo {
        public /* synthetic */ zza(zzya r12) {
            this();
        }

        public final zza zza(zzxb r22) {
            zzg();
            zzxw.zza((zzxw) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxw.zzc());
        }

        public final zza zza(String r22) {
            zzg();
            zzxw.zza((zzxw) this.zza, r22);
            return this;
        }
    }

    static {
        zzxw r02 = new zzxw();
        zzc = r02;
        zzalf.zza(zzxw.class, r02);
    }

    private zzxw() {
        this.zzf = "";
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxw zzc() {
        return zzc;
    }

    public static zzxw zzd() {
        return zzc;
    }

    public final zzxb zza() {
        zzxb r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzxb.zzc();
    }

    public final String zze() {
        return this.zzf;
    }

    public static zzxw zza(zzajv r12, zzaku r22) {
        return (zzxw) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzya r33 = null;
        switch(zzxy.zza[r22 - 1]) {
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        throw null;
    L7:
        zzamv<zzxw> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxw.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxw.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzxw();
    }

    public static /* synthetic */ void zza(zzxw r02, zzxb r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zzxw r02, String r12) {
        r12.getClass();
        r02.zzf = r12;
    }
}
