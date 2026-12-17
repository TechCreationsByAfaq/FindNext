package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxb extends zzalf<zzxb, zza> implements zzamo {
    private static final zzxb zzc = null;
    private static volatile zzamv<zzxb> zzd;
    private String zze;
    private zzajv zzf;
    private int zzg;

    public static final class zza extends zzalf.zzb<zzxb, zza> implements zzamo {
        public /* synthetic */ zza(zzxf r12) {
            this();
        }

        public final zza zza(zzxz r22) {
            zzg();
            zzxb.zza((zzxb) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxb.zzb());
        }

        public final zza zza(String r22) {
            zzg();
            zzxb.zza((zzxb) this.zza, r22);
            return this;
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzxb.zza((zzxb) this.zza, r22);
            return this;
        }
    }

    static {
        zzxb r02 = new zzxb();
        zzc = r02;
        zzalf.zza(zzxb.class, r02);
    }

    private zzxb() {
        this.zze = "";
        this.zzf = zzajv.zza;
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxb zzb() {
        return zzc;
    }

    public static zzxb zzc() {
        return zzc;
    }

    public final zzxz zzd() {
        zzxz r02 = zzxz.zza(this.zzg);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzxz.zzf;
    }

    public final zzajv zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    public static zza zza(zzxb r12) {
        return (zza) zzc.zzm().zza(r12);
    }

    public static zzxb zza(byte[] r12, zzaku r22) {
        return (zzxb) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxf r33 = null;
        switch(zzxd.zza[r22 - 1]) {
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
        zzamv<zzxb> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxb.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxb.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
    L26:
        return new zza(r33);
    L28:
        return new zzxb();
    }

    public static /* synthetic */ void zza(zzxb r02, zzxz r12) {
        r02.zzg = r12.zza();
    }

    public static /* synthetic */ void zza(zzxb r02, String r12) {
        r12.getClass();
        r02.zze = r12;
    }

    public static /* synthetic */ void zza(zzxb r02, zzajv r12) {
        r12.getClass();
        r02.zzf = r12;
    }
}
