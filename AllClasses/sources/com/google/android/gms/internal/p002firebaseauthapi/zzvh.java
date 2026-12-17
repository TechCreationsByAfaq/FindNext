package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzvh extends zzalf<zzvh, zza> implements zzamo {
    private static final zzvh zzc = null;
    private static volatile zzamv<zzvh> zzd;
    private int zze;
    private zzvk zzf;

    public static final class zza extends zzalf.zzb<zzvh, zza> implements zzamo {
        public /* synthetic */ zza(zzvi r12) {
            this();
        }

        public final zza zza(zzvk r22) {
            zzg();
            zzvh.zza((zzvh) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzvh.zzb());
        }
    }

    static {
        zzvh r02 = new zzvh();
        zzc = r02;
        zzalf.zza(zzvh.class, r02);
    }

    private zzvh() {
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvh zzb() {
        return zzc;
    }

    public final zzvk zzc() {
        zzvk r02 = this.zzf;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvk.zze();
    }

    public static zzvh zza(zzajv r12, zzaku r22) {
        return (zzvh) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvi r33 = null;
        switch(zzvg.zza[r22 - 1]) {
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
        zzamv<zzvh> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvh.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvh.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
    L26:
        return new zza(r33);
    L28:
        return new zzvh();
    }

    public static /* synthetic */ void zza(zzvh r02, zzvk r12) {
        r12.getClass();
        r02.zzf = r12;
        r02.zze |= 1;
    }
}
