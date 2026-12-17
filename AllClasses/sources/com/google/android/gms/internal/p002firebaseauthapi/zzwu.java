package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzwu extends zzalf<zzwu, zza> implements zzamo {
    private static final zzwu zzc = null;
    private static volatile zzamv<zzwu> zzd;
    private int zze;
    private int zzf;
    private zzwo zzg;
    private zzajv zzh;

    public static final class zza extends zzalf.zzb<zzwu, zza> implements zzamo {
        public /* synthetic */ zza(zzwy r12) {
            this();
        }

        public final zza zza(zzwo r22) {
            zzg();
            zzwu.zza((zzwu) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzwu.zzd());
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzwu.zza((zzwu) this.zza, r22);
            return this;
        }

        public final zza zza(int r22) {
            zzg();
            zzwu.zza((zzwu) this.zza, 0);
            return this;
        }
    }

    static {
        zzwu r02 = new zzwu();
        zzc = r02;
        zzalf.zza(zzwu.class, r02);
    }

    private zzwu() {
        this.zzh = zzajv.zza;
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzwu zzd() {
        return zzc;
    }

    public static zzwu zze() {
        return zzc;
    }

    public static zzamv<zzwu> zzg() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzwo zzb() {
        zzwo r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzwo.zzf();
    }

    public final zzajv zzf() {
        return this.zzh;
    }

    public static zzwu zza(zzajv r12, zzaku r22) {
        return (zzwu) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzwy r33 = null;
        switch(zzww.zza[r22 - 1]) {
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
        zzamv<zzwu> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzwu.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzwu.class);     // Catch: Throwable -> L14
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
        return new zzwu();
    }

    public static /* synthetic */ void zza(zzwu r02, zzwo r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zzwu r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    public static /* synthetic */ void zza(zzwu r02, int r12) {
        r02.zzf = 0;
    }
}
