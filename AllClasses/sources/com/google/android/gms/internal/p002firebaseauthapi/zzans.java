package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzans extends zzalf<zzans, zza> implements zzamo {
    private static final zzans zzc = null;
    private static volatile zzamv<zzans> zzd;
    private long zze;
    private int zzf;

    public static final class zza extends zzalf.zzb<zzans, zza> implements zzamo {
        public /* synthetic */ zza(zzant r12) {
            this();
        }

        public final zza zza(int r22) {
            if (this.zza.zzw() == true) goto L5;
            zzh();
        L5:
            zzans.zza((zzans) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzans.zzd());
        }

        public final zza zza(long r22) {
            if (this.zza.zzw() == true) goto L5;
            zzh();
        L5:
            zzans.zza((zzans) this.zza, r22);
            return this;
        }
    }

    static {
        zzans r02 = new zzans();
        zzc = r02;
        zzalf.zza(zzans.class, r02);
    }

    private zzans() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzans zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final long zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzant r33 = null;
        switch(zzanr.zza[r22 - 1]) {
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
        zzamv<zzans> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzans.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzans.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzans();
    }

    public static /* synthetic */ void zza(zzans r02, int r12) {
        r02.zzf = r12;
    }

    public static /* synthetic */ void zza(zzans r02, long r12) {
        r02.zze = r12;
    }
}
