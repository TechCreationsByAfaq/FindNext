package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzyr extends zzalf<zzyr, zza> implements zzamo {
    private static final zzyr zzc = null;
    private static volatile zzamv<zzyr> zzd;
    private int zze;

    public static final class zza extends zzalf.zzb<zzyr, zza> implements zzamo {
        public /* synthetic */ zza(zzys r12) {
            this();
        }

        private zza() {
            super(zzyr.zzb());
        }
    }

    static {
        zzyr r02 = new zzyr();
        zzc = r02;
        zzalf.zza(zzyr.class, r02);
    }

    private zzyr() {
    }

    public static /* bridge */ /* synthetic */ zzyr zzb() {
        return zzc;
    }

    public static zzyr zzc() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    public static zzyr zza(zzajv r12, zzaku r22) {
        return (zzyr) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zzys r23 = null;
        switch(zzyq.zza[r12 - 1]) {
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
        zzamv<zzyr> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zzyr.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzyr.class);     // Catch: Throwable -> L14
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
        return new zzyr();
    }
}
