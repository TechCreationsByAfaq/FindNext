package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztf extends zzalf<zztf, zza> implements zzamo {
    private static final zztf zzc = null;
    private static volatile zzamv<zztf> zzd;
    private int zze;
    private int zzf;
    private zztl zzg;
    private zzwb zzh;

    public static final class zza extends zzalf.zzb<zztf, zza> implements zzamo {
        public /* synthetic */ zza(zztj r12) {
            this();
        }

        public final zza zza(zztl r22) {
            zzg();
            zztf.zza((zztf) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztf.zzc());
        }

        public final zza zza(zzwb r22) {
            zzg();
            zztf.zza((zztf) this.zza, r22);
            return this;
        }
    }

    static {
        zztf r02 = new zztf();
        zzc = r02;
        zzalf.zza(zztf.class, r02);
    }

    private zztf() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztf zzc() {
        return zzc;
    }

    public static zzamv<zztf> zzf() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zztl zzd() {
        zztl r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztl.zzd();
    }

    public final zzwb zze() {
        zzwb r02 = this.zzh;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwb.zzd();
    }

    public static zztf zza(zzajv r12, zzaku r22) {
        return (zztf) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zztj r33 = null;
        switch(zzth.zza[r22 - 1]) {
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
        zzamv<zztf> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zztf.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztf.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L26:
        return new zza(r33);
    L28:
        return new zztf();
    }

    public static /* synthetic */ void zza(zztf r02, zztl r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zztf r02, zzwb r12) {
        r12.getClass();
        r02.zzh = r12;
        r02.zze |= 2;
    }
}
