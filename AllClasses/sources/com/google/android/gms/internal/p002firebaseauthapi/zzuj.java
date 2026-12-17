package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzuj extends zzalf<zzuj, zza> implements zzamo {
    private static final zzuj zzc = null;
    private static volatile zzamv<zzuj> zzd;
    private int zze;
    private zzajv zzf;

    public static final class zza extends zzalf.zzb<zzuj, zza> implements zzamo {
        public /* synthetic */ zza(zzun r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzuj.zza((zzuj) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzuj.zzc());
        }
    }

    static {
        zzuj r02 = new zzuj();
        zzc = r02;
        zzalf.zza(zzuj.class, r02);
    }

    private zzuj() {
        this.zzf = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzuj zzc() {
        return zzc;
    }

    public static zzamv<zzuj> zze() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zze;
    }

    public final zzajv zzd() {
        return this.zzf;
    }

    public static zzuj zza(zzajv r12, zzaku r22) {
        return (zzuj) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzun r33 = null;
        switch(zzul.zza[r22 - 1]) {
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
        zzamv<zzuj> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzuj.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzuj.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzuj();
    }

    public static /* synthetic */ void zza(zzuj r02, zzajv r12) {
        r12.getClass();
        r02.zzf = r12;
    }
}
