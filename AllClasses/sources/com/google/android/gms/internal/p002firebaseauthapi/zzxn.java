package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxn extends zzalf<zzxn, zza> implements zzamo {
    private static final zzxn zzc = null;
    private static volatile zzamv<zzxn> zzd;
    private int zze;
    private int zzf;
    private zzxq zzg;

    public static final class zza extends zzalf.zzb<zzxn, zza> implements zzamo {
        public /* synthetic */ zza(zzxr r12) {
            this();
        }

        public final zza zza(zzxq r22) {
            zzg();
            zzxn.zza((zzxn) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxn.zzc());
        }
    }

    static {
        zzxn r02 = new zzxn();
        zzc = r02;
        zzalf.zza(zzxn.class, r02);
    }

    private zzxn() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxn zzc() {
        return zzc;
    }

    public static zzamv<zzxn> zze() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxq zzd() {
        zzxq r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzxq.zzc();
    }

    public static zzxn zza(zzajv r12, zzaku r22) {
        return (zzxn) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxr r33 = null;
        switch(zzxp.zza[r22 - 1]) {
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
        zzamv<zzxn> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxn.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxn.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzxn();
    }

    public static /* synthetic */ void zza(zzxn r02, zzxq r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
