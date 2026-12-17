package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzvt extends zzalf<zzvt, zza> implements zzamo {
    private static final zzvt zzc = null;
    private static volatile zzamv<zzvt> zzd;
    private int zze;
    private int zzf;
    private zzajv zzg;

    public static final class zza extends zzalf.zzb<zzvt, zza> implements zzamo {
        public /* synthetic */ zza(zzvu r12) {
            this();
        }

        public final zza zza(zzvw r22) {
            zzg();
            zzvt.zza((zzvt) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzvt.zzb());
        }

        public final zza zza(zzvy r22) {
            zzg();
            zzvt.zza((zzvt) this.zza, r22);
            return this;
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzvt.zza((zzvt) this.zza, r22);
            return this;
        }
    }

    static {
        zzvt r02 = new zzvt();
        zzc = r02;
        zzalf.zza(zzvt.class, r02);
    }

    private zzvt() {
        this.zzg = zzajv.zza;
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvt zzb() {
        return zzc;
    }

    public static zzvt zzc() {
        return zzc;
    }

    public final zzvw zzd() {
        zzvw r02 = zzvw.zza(this.zze);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvw.zze;
    }

    public final zzvy zze() {
        zzvy r02 = zzvy.zza(this.zzf);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvy.zzf;
    }

    public final zzajv zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvu r33 = null;
        switch(zzvs.zza[r22 - 1]) {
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
        zzamv<zzvt> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvt.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvt.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzvt();
    }

    public static /* synthetic */ void zza(zzvt r02, zzvw r12) {
        r02.zze = r12.zza();
    }

    public static /* synthetic */ void zza(zzvt r02, zzvy r12) {
        r02.zzf = r12.zza();
    }

    public static /* synthetic */ void zza(zzvt r02, zzajv r12) {
        r12.getClass();
        r02.zzg = r12;
    }
}
