package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzsz extends zzalf<zzsz, zza> implements zzamo {
    private static final zzsz zzc = null;
    private static volatile zzamv<zzsz> zzd;
    private int zze;
    private int zzf;
    private zztc zzg;

    public static final class zza extends zzalf.zzb<zzsz, zza> implements zzamo {
        public /* synthetic */ zza(zztd r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzsz.zza((zzsz) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzsz.zzc());
        }

        public final zza zza(zztc r22) {
            zzg();
            zzsz.zza((zzsz) this.zza, r22);
            return this;
        }
    }

    static {
        zzsz r02 = new zzsz();
        zzc = r02;
        zzalf.zza(zzsz.class, r02);
    }

    private zzsz() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzsz zzc() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zztc zzd() {
        zztc r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztc.zzd();
    }

    public static zzsz zza(zzajv r12, zzaku r22) {
        return (zzsz) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zztd r33 = null;
        switch(zztb.zza[r22 - 1]) {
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
        zzamv<zzsz> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzsz.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzsz.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzsz();
    }

    public static /* synthetic */ void zza(zzsz r02, int r12) {
        r02.zzf = r12;
    }

    public static /* synthetic */ void zza(zzsz r02, zztc r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
