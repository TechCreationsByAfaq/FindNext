package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzug extends zzalf<zzug, zza> implements zzamo {
    private static final zzug zzc = null;
    private static volatile zzamv<zzug> zzd;
    private int zze;
    private int zzf;

    public static final class zza extends zzalf.zzb<zzug, zza> implements zzamo {
        public /* synthetic */ zza(zzuk r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzug.zza((zzug) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzug.zzd());
        }
    }

    static {
        zzug r02 = new zzug();
        zzc = r02;
        zzalf.zza(zzug.class, r02);
    }

    private zzug() {
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzug zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    public final int zzb() {
        return this.zzf;
    }

    public static zzug zza(zzajv r12, zzaku r22) {
        return (zzug) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzuk r33 = null;
        switch(zzui.zza[r22 - 1]) {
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
        zzamv<zzug> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzug.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzug.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzug();
    }

    public static /* synthetic */ void zza(zzug r02, int r12) {
        r02.zze = r12;
    }
}
