package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzuy extends zzalf<zzuy, zza> implements zzamo {
    private static final zzuy zzc = null;
    private static volatile zzamv<zzuy> zzd;

    public static final class zza extends zzalf.zzb<zzuy, zza> implements zzamo {
        public /* synthetic */ zza(zzvc r12) {
            this();
        }

        private zza() {
            super(zzuy.zza());
        }
    }

    static {
        zzuy r02 = new zzuy();
        zzc = r02;
        zzalf.zza(zzuy.class, r02);
    }

    private zzuy() {
    }

    public static /* bridge */ /* synthetic */ zzuy zza() {
        return zzc;
    }

    public static zzuy zzb() {
        return zzc;
    }

    public static zzuy zza(zzajv r12, zzaku r22) {
        return (zzuy) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zzvc r23 = null;
        switch(zzva.zza[r12 - 1]) {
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
        zzamv<zzuy> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zzuy.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzuy.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0000", null);
    L26:
        return new zza(r23);
    L28:
        return new zzuy();
    }
}
