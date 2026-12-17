package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzwe extends zzalf<zzwe, zza> implements zzamo {
    private static final zzwe zzc = null;
    private static volatile zzamv<zzwe> zzd;
    private int zze;
    private zzwh zzf;
    private int zzg;
    private int zzh;

    public static final class zza extends zzalf.zzb<zzwe, zza> implements zzamo {
        public /* synthetic */ zza(zzwf r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzwe.zza((zzwe) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzwe.zzd());
        }

        public final zza zza(zzwh r22) {
            zzg();
            zzwe.zza((zzwe) this.zza, r22);
            return this;
        }
    }

    static {
        zzwe r02 = new zzwe();
        zzc = r02;
        zzalf.zza(zzwe.class, r02);
    }

    private zzwe() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzwe zzd() {
        return zzc;
    }

    public static zzwe zze() {
        return zzc;
    }

    public final int zza() {
        return this.zzg;
    }

    public final int zzb() {
        return this.zzh;
    }

    public final zzwh zzf() {
        zzwh r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwh.zze();
    }

    public static zzwe zza(zzajv r12, zzaku r22) {
        return (zzwe) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzwf r33 = null;
        switch(zzwd.zza[r22 - 1]) {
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
        zzamv<zzwe> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzwe.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzwe.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L26:
        return new zza(r33);
    L28:
        return new zzwe();
    }

    public static /* synthetic */ void zza(zzwe r02, int r12) {
        r02.zzg = r12;
    }

    public static /* synthetic */ void zza(zzwe r02, zzwh r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }
}
