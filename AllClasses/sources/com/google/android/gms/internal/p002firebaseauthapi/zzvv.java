package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class zzvv extends zzalf<zzvv, zza> implements zzamo {
    private static final zzvv zzc = null;
    private static volatile zzamv<zzvv> zzd;
    private int zze;
    private zzajv zzf;
    private zzxk zzg;

    public static final class zza extends zzalf.zzb<zzvv, zza> implements zzamo {
        public /* synthetic */ zza(zzvz r12) {
            this();
        }

        public final zza zza() {
            zzg();
            zzvv.zza((zzvv) this.zza);
            return this;
        }

        private zza() {
            super(zzvv.zzb());
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzvv.zza((zzvv) this.zza, r22);
            return this;
        }

        public final zza zza(zzxk r22) {
            zzg();
            zzvv.zza((zzvv) this.zza, r22);
            return this;
        }
    }

    static {
        zzvv r02 = new zzvv();
        zzc = r02;
        zzalf.zza(zzvv.class, r02);
    }

    private zzvv() {
        this.zzf = zzajv.zza;
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvv zzb() {
        return zzc;
    }

    public final zzajv zzc() {
        return this.zzf;
    }

    public static zzvv zza(InputStream r12, zzaku r22) {
        return (zzvv) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvz r33 = null;
        switch(zzvx.zza[r22 - 1]) {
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
        zzamv<zzvv> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvv.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvv.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzvv();
    }

    public static /* synthetic */ void zza(zzvv r12) {
        r12.zzg = null;
        r12.zze &= -2;
    }

    public static /* synthetic */ void zza(zzvv r02, zzajv r12) {
        r12.getClass();
        r02.zzf = r12;
    }

    public static /* synthetic */ void zza(zzvv r02, zzxk r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
