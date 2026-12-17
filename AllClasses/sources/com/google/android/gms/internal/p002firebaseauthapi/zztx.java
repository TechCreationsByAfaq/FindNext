package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztx extends zzalf<zztx, zza> implements zzamo {
    private static final zztx zzc = null;
    private static volatile zzamv<zztx> zzd;
    private int zze;
    private zzua zzf;
    private int zzg;

    public static final class zza extends zzalf.zzb<zztx, zza> implements zzamo {
        public /* synthetic */ zza(zzub r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zztx.zza((zztx) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztx.zzc());
        }

        public final zza zza(zzua r22) {
            zzg();
            zztx.zza((zztx) this.zza, r22);
            return this;
        }
    }

    static {
        zztx r02 = new zztx();
        zzc = r02;
        zzalf.zza(zztx.class, r02);
    }

    private zztx() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztx zzc() {
        return zzc;
    }

    public final int zza() {
        return this.zzg;
    }

    public final zzua zzd() {
        zzua r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzua.zzd();
    }

    public static zztx zza(zzajv r12, zzaku r22) {
        return (zztx) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzub r33 = null;
        switch(zztz.zza[r22 - 1]) {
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
        zzamv<zztx> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zztx.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztx.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zztx();
    }

    public static /* synthetic */ void zza(zztx r02, int r12) {
        r02.zzg = r12;
    }

    public static /* synthetic */ void zza(zztx r02, zzua r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }
}
