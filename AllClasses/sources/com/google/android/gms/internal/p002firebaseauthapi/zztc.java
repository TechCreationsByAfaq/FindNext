package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztc extends zzalf<zztc, zza> implements zzamo {
    private static final zztc zzc = null;
    private static volatile zzamv<zztc> zzd;
    private int zze;

    public static final class zza extends zzalf.zzb<zztc, zza> implements zzamo {
        public /* synthetic */ zza(zztg r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zztc.zza((zztc) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztc.zzc());
        }
    }

    static {
        zztc r02 = new zztc();
        zzc = r02;
        zzalf.zza(zztc.class, r02);
    }

    private zztc() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztc zzc() {
        return zzc;
    }

    public static zztc zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zztg r23 = null;
        switch(zzte.zza[r12 - 1]) {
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
        zzamv<zztc> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zztc.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztc.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
    L26:
        return new zza(r23);
    L28:
        return new zztc();
    }

    public static /* synthetic */ void zza(zztc r02, int r12) {
        r02.zze = r12;
    }
}
