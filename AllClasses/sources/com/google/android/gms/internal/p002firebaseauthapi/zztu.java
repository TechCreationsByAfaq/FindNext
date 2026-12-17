package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztu extends zzalf<zztu, zza> implements zzamo {
    private static final zztu zzc = null;
    private static volatile zzamv<zztu> zzd;
    private int zze;
    private int zzf;
    private zzua zzg;
    private zzajv zzh;

    public static final class zza extends zzalf.zzb<zztu, zza> implements zzamo {
        public /* synthetic */ zza(zzty r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zztu.zza((zztu) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztu.zzc());
        }

        public final zza zza(zzua r22) {
            zzg();
            zztu.zza((zztu) this.zza, r22);
            return this;
        }
    }

    static {
        zztu r02 = new zztu();
        zzc = r02;
        zzalf.zza(zztu.class, r02);
    }

    private zztu() {
        this.zzh = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztu zzc() {
        return zzc;
    }

    public static zzamv<zztu> zzf() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzua zzd() {
        zzua r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzua.zzd();
    }

    public final zzajv zze() {
        return this.zzh;
    }

    public static zztu zza(zzajv r12, zzaku r22) {
        return (zztu) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzty r33 = null;
        switch(zztw.zza[r22 - 1]) {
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
        zzamv<zztu> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zztu.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztu.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L26:
        return new zza(r33);
    L28:
        return new zztu();
    }

    public static /* synthetic */ void zza(zztu r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    public static /* synthetic */ void zza(zztu r02, zzua r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
