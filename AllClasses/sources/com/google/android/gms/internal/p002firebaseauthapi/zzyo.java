package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzyo extends zzalf<zzyo, zza> implements zzamo {
    private static final zzyo zzc = null;
    private static volatile zzamv<zzyo> zzd;
    private int zze;
    private zzajv zzf;

    public static final class zza extends zzalf.zzb<zzyo, zza> implements zzamo {
        public /* synthetic */ zza(zzyp r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzyo.zza((zzyo) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzyo.zzc());
        }
    }

    static {
        zzyo r02 = new zzyo();
        zzc = r02;
        zzalf.zza(zzyo.class, r02);
    }

    private zzyo() {
        this.zzf = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzyo zzc() {
        return zzc;
    }

    public static zzamv<zzyo> zze() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zze;
    }

    public final zzajv zzd() {
        return this.zzf;
    }

    public static zzyo zza(zzajv r12, zzaku r22) {
        return (zzyo) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzyp r33 = null;
        switch(zzyn.zza[r22 - 1]) {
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
        zzamv<zzyo> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzyo.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzyo.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzyo();
    }

    public static /* synthetic */ void zza(zzyo r02, zzajv r12) {
        r12.getClass();
        r02.zzf = r12;
    }
}
