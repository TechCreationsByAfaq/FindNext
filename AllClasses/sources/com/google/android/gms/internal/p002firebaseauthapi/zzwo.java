package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzwo extends zzalf<zzwo, zza> implements zzamo {
    private static final zzwo zzc = null;
    private static volatile zzamv<zzwo> zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public static final class zza extends zzalf.zzb<zzwo, zza> implements zzamo {
        public /* synthetic */ zza(zzws r12) {
            this();
        }

        public final zza zza(zzwk r22) {
            zzg();
            zzwo.zza((zzwo) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzwo.zze());
        }

        public final zza zza(zzwj r22) {
            zzg();
            zzwo.zza((zzwo) this.zza, r22);
            return this;
        }

        public final zza zza(zzwm r22) {
            zzg();
            zzwo.zza((zzwo) this.zza, r22);
            return this;
        }
    }

    static {
        zzwo r02 = new zzwo();
        zzc = r02;
        zzalf.zza(zzwo.class, r02);
    }

    private zzwo() {
    }

    public static zza zzd() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzwo zze() {
        return zzc;
    }

    public static zzwo zzf() {
        return zzc;
    }

    public final zzwk zza() {
        zzwk r02 = zzwk.zza(this.zzg);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwk.zzd;
    }

    public final zzwj zzb() {
        zzwj r02 = zzwj.zza(this.zzf);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwj.zzd;
    }

    public final zzwm zzc() {
        zzwm r02 = zzwm.zza(this.zze);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwm.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzws r33 = null;
        switch(zzwq.zza[r22 - 1]) {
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
        zzamv<zzwo> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzwo.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzwo.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzwo();
    }

    public static /* synthetic */ void zza(zzwo r02, zzwk r12) {
        r02.zzg = r12.zza();
    }

    public static /* synthetic */ void zza(zzwo r02, zzwj r12) {
        r02.zzf = r12.zza();
    }

    public static /* synthetic */ void zza(zzwo r02, zzwm r12) {
        r02.zze = r12.zza();
    }
}
