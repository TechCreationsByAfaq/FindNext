package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzyl extends zzalf<zzyl, zza> implements zzamo {
    private static final zzyl zzc = null;
    private static volatile zzamv<zzyl> zzd;
    private int zze;

    public static final class zza extends zzalf.zzb<zzyl, zza> implements zzamo {
        public /* synthetic */ zza(zzym r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zzyl.zza((zzyl) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzyl.zzc());
        }
    }

    static {
        zzyl r02 = new zzyl();
        zzc = r02;
        zzalf.zza(zzyl.class, r02);
    }

    private zzyl() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzyl zzc() {
        return zzc;
    }

    public static zzyl zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zzym r23 = null;
        switch(zzyk.zza[r12 - 1]) {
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
        zzamv<zzyl> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zzyl.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzyl.class);     // Catch: Throwable -> L14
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
        return new zzyl();
    }

    public static /* synthetic */ void zza(zzyl r02, int r12) {
        r02.zze = r12;
    }
}
