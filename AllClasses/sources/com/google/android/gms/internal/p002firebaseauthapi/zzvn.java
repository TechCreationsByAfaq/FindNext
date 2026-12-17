package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzvn extends zzalf<zzvn, zza> implements zzamo {
    private static final zzvn zzc = null;
    private static volatile zzamv<zzvn> zzd;
    private int zze;
    private int zzf;
    private zzvq zzg;
    private zzajv zzh;

    public static final class zza extends zzalf.zzb<zzvn, zza> implements zzamo {
        public /* synthetic */ zza(zzvo r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzvn.zza((zzvn) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzvn.zzc());
        }

        public final zza zza(zzvq r22) {
            zzg();
            zzvn.zza((zzvn) this.zza, r22);
            return this;
        }

        public final zza zza(int r22) {
            zzg();
            zzvn.zza((zzvn) this.zza, 0);
            return this;
        }
    }

    static {
        zzvn r02 = new zzvn();
        zzc = r02;
        zzalf.zza(zzvn.class, r02);
    }

    private zzvn() {
        this.zzh = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvn zzc() {
        return zzc;
    }

    public static zzamv<zzvn> zzf() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzvq zzd() {
        zzvq r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvq.zze();
    }

    public final zzajv zze() {
        return this.zzh;
    }

    public static zzvn zza(zzajv r12, zzaku r22) {
        return (zzvn) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvo r33 = null;
        switch(zzvm.zza[r22 - 1]) {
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
        zzamv<zzvn> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvn.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvn.class);     // Catch: Throwable -> L14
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
        return new zzvn();
    }

    public static /* synthetic */ void zza(zzvn r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    public static /* synthetic */ void zza(zzvn r02, zzvq r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zzvn r02, int r12) {
        r02.zzf = 0;
    }
}
