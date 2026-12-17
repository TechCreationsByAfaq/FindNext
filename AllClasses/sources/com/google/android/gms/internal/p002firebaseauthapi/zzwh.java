package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzwh extends zzalf<zzwh, zza> implements zzamo {
    private static final zzwh zzc = null;
    private static volatile zzamv<zzwh> zzd;
    private int zze;
    private int zzf;

    public static final class zza extends zzalf.zzb<zzwh, zza> implements zzamo {
        public /* synthetic */ zza(zzwi r12) {
            this();
        }

        public final zza zza(zzvy r22) {
            zzg();
            zzwh.zza((zzwh) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzwh.zzd());
        }

        public final zza zza(int r22) {
            zzg();
            zzwh.zza((zzwh) this.zza, r22);
            return this;
        }
    }

    static {
        zzwh r02 = new zzwh();
        zzc = r02;
        zzalf.zza(zzwh.class, r02);
    }

    private zzwh() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzwh zzd() {
        return zzc;
    }

    public static zzwh zze() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzvy zzb() {
        zzvy r02 = zzvy.zza(this.zze);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvy.zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzwi r33 = null;
        switch(zzwg.zza[r22 - 1]) {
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
        zzamv<zzwh> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzwh.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzwh.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzwh();
    }

    public static /* synthetic */ void zza(zzwh r02, zzvy r12) {
        r02.zze = r12.zza();
    }

    public static /* synthetic */ void zza(zzwh r02, int r12) {
        r02.zzf = r12;
    }
}
