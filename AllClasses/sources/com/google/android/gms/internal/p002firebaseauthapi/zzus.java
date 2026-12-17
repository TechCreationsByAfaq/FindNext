package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzus extends zzalf<zzus, zza> implements zzamo {
    private static final zzus zzc = null;
    private static volatile zzamv<zzus> zzd;
    private int zze;
    private int zzf;

    public static final class zza extends zzalf.zzb<zzus, zza> implements zzamo {
        public /* synthetic */ zza(zzuw r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzus.zza((zzus) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzus.zzd());
        }
    }

    static {
        zzus r02 = new zzus();
        zzc = r02;
        zzalf.zza(zzus.class, r02);
    }

    private zzus() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzus zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    public final int zzb() {
        return this.zzf;
    }

    public static zzus zza(zzajv r12, zzaku r22) {
        return (zzus) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzuw r33 = null;
        switch(zzuu.zza[r22 - 1]) {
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
        zzamv<zzus> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzus.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzus.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzus();
    }

    public static /* synthetic */ void zza(zzus r02, int r12) {
        r02.zze = r12;
    }
}
