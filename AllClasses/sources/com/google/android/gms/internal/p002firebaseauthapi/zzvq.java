package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzvq extends zzalf<zzvq, zza> implements zzamo {
    private static final zzvq zzc = null;
    private static volatile zzamv<zzvq> zzd;
    private int zze;
    private int zzf;
    private zzvk zzg;
    private zzajv zzh;
    private zzajv zzi;

    public static final class zza extends zzalf.zzb<zzvq, zza> implements zzamo {
        public /* synthetic */ zza(zzvr r12) {
            this();
        }

        public final zza zza(zzvk r22) {
            zzg();
            zzvq.zza((zzvq) this.zza, r22);
            return this;
        }

        public final zza zzb(zzajv r22) {
            zzg();
            zzvq.zzb((zzvq) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzvq.zzd());
        }

        public final zza zza(int r22) {
            zzg();
            zzvq.zza((zzvq) this.zza, 0);
            return this;
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzvq.zza((zzvq) this.zza, r22);
            return this;
        }
    }

    static {
        zzvq r02 = new zzvq();
        zzc = r02;
        zzalf.zza(zzvq.class, r02);
    }

    private zzvq() {
        zzajv r02 = zzajv.zza;
        this.zzh = r02;
        this.zzi = r02;
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzvq zzd() {
        return zzc;
    }

    public static zzvq zze() {
        return zzc;
    }

    public static zzamv<zzvq> zzh() {
        return (zzamv) zzc.zza(zzalf.zze.zzg, null, null);
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzvk zzb() {
        zzvk r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzvk.zze();
    }

    public final zzajv zzf() {
        return this.zzh;
    }

    public final zzajv zzg() {
        return this.zzi;
    }

    public static zzvq zza(zzajv r12, zzaku r22) {
        return (zzvq) zzalf.zza(zzc, r12, r22);
    }

    public static /* synthetic */ void zzb(zzvq r02, zzajv r12) {
        r12.getClass();
        r02.zzi = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzvr r33 = null;
        switch(zzvp.zza[r22 - 1]) {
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
        zzamv<zzvq> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzvq.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzvq.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L26:
        return new zza(r33);
    L28:
        return new zzvq();
    }

    public static /* synthetic */ void zza(zzvq r02, zzvk r12) {
        r12.getClass();
        r02.zzg = r12;
        r02.zze |= 1;
    }

    public static /* synthetic */ void zza(zzvq r02, int r12) {
        r02.zzf = 0;
    }

    public static /* synthetic */ void zza(zzvq r02, zzajv r12) {
        r12.getClass();
        r02.zzh = r12;
    }
}
