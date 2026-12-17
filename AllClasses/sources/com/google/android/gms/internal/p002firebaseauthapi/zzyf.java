package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzyf extends zzalf<zzyf, zza> implements zzamo {
    private static final zzyf zzc = null;
    private static volatile zzamv<zzyf> zzd;
    private int zze;
    private int zzf;
    private zzyl zzg;
    private zzajv zzh;

    public static final class zza extends zzalf.zzb<zzyf, zza> implements zzamo {
        public /* synthetic */ zza(zzyg r12) {
            this();
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzyf.zza((zzyf) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzyf.zzc());
        }

        public final zza zza(zzyl r22) {
            zzg();
            zzyf.zza((zzyf) this.zza, r22);
            return this;
        }
    }

    static {
        zzyf r02 = new zzyf();
        zzc = r02;
        zzalf.zza(zzyf.class, r02);
    }

    private zzyf() {
        this.zzh = zzajv.zza;
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzyf zzc() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzyl zzd() {
        zzyl r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzyl.zzd();
    }

    public final zzajv zze() {
        return this.zzh;
    }

    public static zzyf zza(zzajv r12, zzaku r22) {
        return (zzyf) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzyg r33 = null;
        switch(zzye.zza[r22 - 1]) {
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
        zzamv<zzyf> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzyf.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzyf.class);     // Catch: Throwable -> L14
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
        return new zzyf();
    }

    public static /* synthetic */ void zza(zzyf r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }

    public static /* synthetic */ void zza(zzyf r02, zzyl r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }
}
