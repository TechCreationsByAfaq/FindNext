package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzto extends zzalf<zzto, zza> implements zzamo {
    private static final zzto zzc = null;
    private static volatile zzamv<zzto> zzd;
    private int zze;
    private zztr zzf;
    private int zzg;

    public static final class zza extends zzalf.zzb<zzto, zza> implements zzamo {
        public /* synthetic */ zza(zzts r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzto.zza((zzto) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzto.zzc());
        }

        public final zza zza(zztr r22) {
            zzg();
            zzto.zza((zzto) this.zza, r22);
            return this;
        }
    }

    static {
        zzto r02 = new zzto();
        zzc = r02;
        zzalf.zza(zzto.class, r02);
    }

    private zzto() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzto zzc() {
        return zzc;
    }

    public static zzto zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zzg;
    }

    public final zztr zze() {
        zztr r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zztr.zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzts r33 = null;
        switch(zztq.zza[r22 - 1]) {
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
        zzamv<zzto> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzto.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzto.class);     // Catch: Throwable -> L14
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
        return new zzto();
    }

    public static /* synthetic */ void zza(zzto r02, int r12) {
        r02.zzg = r12;
    }

    public static /* synthetic */ void zza(zzto r02, zztr r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }
}
