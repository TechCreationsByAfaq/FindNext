package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztl extends zzalf<zztl, zza> implements zzamo {
    private static final zztl zzc = null;
    private static volatile zzamv<zztl> zzd;
    private int zze;
    private int zzf;
    private zztr zzg;
    private zzajv zzh;

    public static final class zza extends zzalf.zzb<zztl, zza> implements zzamo {
        public /* synthetic */ zza(zztp r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zztl.zza((zztl) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztl.zzc());
        }

        public final zza zza(zztr r22) {
            zzg();
            zztl.zza((zztl) this.zza, r22);
            return this;
        }
    }

    static {
        zztl r02 = new zztl();
        zzc = r02;
        zzalf.zza(zztl.class, r02);
    }

    private zztl() {
        this.zzh = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztl zzc() {
        return zzc;
    }

    public static zztl zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zztr zze() {
        zztr r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztr.zzd();
    }

    public final zzajv zzf() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zztp r33 = null;
        switch(zztn.zza[r22 - 1]) {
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
        zzamv<zztl> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zztl.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztl.class);     // Catch: Throwable -> L14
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
        return new zztl();
    }

    public static /* synthetic */ void zza(zztl r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    public static /* synthetic */ void zza(zztl r02, zztr r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
