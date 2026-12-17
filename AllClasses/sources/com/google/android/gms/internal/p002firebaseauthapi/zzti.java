package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzti extends zzalf<zzti, zza> implements zzamo {
    private static final zzti zzc = null;
    private static volatile zzamv<zzti> zzd;
    private int zze;
    private zzto zzf;
    private zzwe zzg;

    public static final class zza extends zzalf.zzb<zzti, zza> implements zzamo {
        public /* synthetic */ zza(zztm r12) {
            this();
        }

        public final zza zza(zzto r22) {
            zzg();
            zzti.zza((zzti) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzti.zzb());
        }

        public final zza zza(zzwe r22) {
            zzg();
            zzti.zza((zzti) this.zza, r22);
            return this;
        }
    }

    static {
        zzti r02 = new zzti();
        zzc = r02;
        zzalf.zza(zzti.class, r02);
    }

    private zzti() {
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzti zzb() {
        return zzc;
    }

    public final zzto zzc() {
        zzto r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzto.zzd();
    }

    public final zzwe zzd() {
        zzwe r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwe.zze();
    }

    public static zzti zza(zzajv r12, zzaku r22) {
        return (zzti) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zztm r33 = null;
        switch(zztk.zza[r22 - 1]) {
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
        zzamv<zzti> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzti.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzti.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzti();
    }

    public static /* synthetic */ void zza(zzti r02, zzto r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zzti r02, zzwe r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 2;
    }
}
