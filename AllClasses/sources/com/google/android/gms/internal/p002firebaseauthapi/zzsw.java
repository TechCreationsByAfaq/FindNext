package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzsw extends zzalf<zzsw, zza> implements zzamo {
    private static final zzsw zzc = null;
    private static volatile zzamv<zzsw> zzd;
    private int zze;
    private int zzf;
    private zzajv zzg;
    private zztc zzh;

    public static final class zza extends zzalf.zzb<zzsw, zza> implements zzamo {
        public /* synthetic */ zza(zzta r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzsw.zza((zzsw) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzsw.zzc());
        }

        public final zza zza(zztc r22) {
            zzg();
            zzsw.zza((zzsw) this.zza, r22);
            return this;
        }
    }

    static {
        zzsw r02 = new zzsw();
        zzc = r02;
        zzalf.zza(zzsw.class, r02);
    }

    private zzsw() {
        this.zzg = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzsw zzc() {
        return zzc;
    }

    public static zzamv<zzsw> zzf() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zztc zzd() {
        zztc r02 = this.zzh;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztc.zzd();
    }

    public final zzajv zze() {
        return this.zzg;
    }

    public static zzsw zza(zzajv r12, zzaku r22) {
        return (zzsw) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzta r33 = null;
        switch(zzsy.zza[r22 - 1]) {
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
        zzamv<zzsw> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzsw.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzsw.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L26:
        return new zza(r33);
    L28:
        return new zzsw();
    }

    public static /* synthetic */ void zza(zzsw r02, zzajv r12) {
        r12.getClass();
        r02.zzg = r12;
    }

    public static /* synthetic */ void zza(zzsw r02, zztc r12) {
        r12.getClass();
        r02.zzh = r12;
        r02.zze |= 1;
    }
}
