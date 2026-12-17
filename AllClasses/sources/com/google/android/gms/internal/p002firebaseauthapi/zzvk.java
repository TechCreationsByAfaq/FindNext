package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzvk extends zzalf<zzvk, zza> implements zzamo {
    private static final zzvk zzc = null;
    private static volatile zzamv<zzvk> zzd;
    private int zze;
    private zzvt zzf;
    private zzve zzg;
    private int zzh;

    public static final class zza extends zzalf.zzb<zzvk, zza> implements zzamo {
        public /* synthetic */ zza(zzvl r12) {
            this();
        }

        public final zza zza(zzve r22) {
            zzg();
            zzvk.zza((zzvk) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzvk.zzd());
        }

        public final zza zza(zzvb r22) {
            zzg();
            zzvk.zza((zzvk) this.zza, r22);
            return this;
        }

        public final zza zza(zzvt r22) {
            zzg();
            zzvk.zza((zzvk) this.zza, r22);
            return this;
        }
    }

    static {
        zzvk r02 = new zzvk();
        zzc = r02;
        zzalf.zza(zzvk.class, r02);
    }

    private zzvk() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvk zzd() {
        return zzc;
    }

    public static zzvk zze() {
        return zzc;
    }

    public final zzvb zza() {
        zzvb r02 = zzvb.zza(this.zzh);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvb.zzd;
    }

    public final zzve zzb() {
        zzve r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzve.zzc();
    }

    public final zzvt zzf() {
        zzvt r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvt.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvl r33 = null;
        switch(zzvj.zza[r22 - 1]) {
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
        zzamv<zzvk> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvk.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvk.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L26:
        return new zza(r33);
    L28:
        return new zzvk();
    }

    public static /* synthetic */ void zza(zzvk r02, zzve r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 2;
    }

    public static /* synthetic */ void zza(zzvk r02, zzvb r12) {
        r02.zzh = r12.zza();
    }

    public static /* synthetic */ void zza(zzvk r02, zzvt r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }
}
