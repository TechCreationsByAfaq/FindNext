package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxt extends zzalf<zzxt, zza> implements zzamo {
    private static final zzxt zzc = null;
    private static volatile zzamv<zzxt> zzd;
    private int zze;
    private int zzf;
    private zzxw zzg;

    public static final class zza extends zzalf.zzb<zzxt, zza> implements zzamo {
        public /* synthetic */ zza(zzxx r12) {
            this();
        }

        public final zza zza(zzxw r22) {
            zzg();
            zzxt.zza((zzxt) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxt.zzc());
        }
    }

    static {
        zzxt r02 = new zzxt();
        zzc = r02;
        zzalf.zza(zzxt.class, r02);
    }

    private zzxt() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxt zzc() {
        return zzc;
    }

    public static zzamv<zzxt> zze() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxw zzd() {
        zzxw r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzxw.zzd();
    }

    public static zzxt zza(zzajv r12, zzaku r22) {
        return (zzxt) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxx r33 = null;
        switch(zzxv.zza[r22 - 1]) {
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
        zzamv<zzxt> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxt.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxt.class);     // Catch: Throwable -> L14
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
        return new zzxt();
    }

    public static /* synthetic */ void zza(zzxt r02, zzxw r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
