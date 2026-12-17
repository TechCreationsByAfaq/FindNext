package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class zzxh extends zzalf<zzxh, zza> implements zzamo {
    private static final zzxh zzc = null;
    private static volatile zzamv<zzxh> zzd;
    private int zze;
    private zzalm<zzb> zzf;

    public static final class zza extends zzalf.zzb<zzxh, zza> implements zzamo {
        public /* synthetic */ zza(zzxl r12) {
            this();
        }

        public final zza zza(zzb r22) {
            zzg();
            zzxh.zza((zzxh) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxh.zzd());
        }

        public final zza zza(int r22) {
            zzg();
            zzxh.zza((zzxh) this.zza, r22);
            return this;
        }
    }

    public static final class zzb extends zzalf<zzb, zza> implements zzamo {
        private static final zzb zzc = null;
        private static volatile zzamv<zzb> zzd;
        private int zze;
        private zzwx zzf;
        private int zzg;
        private int zzh;
        private int zzi;

        public static final class zza extends zzalf.zzb<zzb, zza> implements zzamo {
            public /* synthetic */ zza(zzxl r12) {
                this();
            }

            public final zza zza(zzwx.zza r22) {
                zzg();
                zzb.zza((zzb) this.zza, (zzwx) ((zzalf) r22.zze()));
                return this;
            }

            private zza() {
                super(zzb.zze());
            }

            public final zza zza(zzwx r22) {
                zzg();
                zzb.zza((zzb) this.zza, r22);
                return this;
            }

            public final zza zza(int r22) {
                zzg();
                zzb.zza((zzb) this.zza, r22);
                return this;
            }

            public final zza zza(zzxz r22) {
                zzg();
                zzb.zza((zzb) this.zza, r22);
                return this;
            }

            public final zza zza(zzxc r22) {
                zzg();
                zzb.zza((zzb) this.zza, r22);
                return this;
            }
        }

        static {
            zzb r02 = new zzb();
            zzc = r02;
            zzalf.zza(zzb.class, r02);
        }

        private zzb() {
        }

        public static zza zzd() {
            return (zza) zzc.zzm();
        }

        public static /* bridge */ /* synthetic */ zzb zze() {
            return zzc;
        }

        public final int zza() {
            return this.zzh;
        }

        public final zzwx zzb() {
            zzwx r02 = this.zzf;
            if (r02 == null) goto L5;
            return r02;
        L5:
            return zzwx.zzd();
        }

        public final zzxc zzc() {
            zzxc r02 = zzxc.zza(this.zzg);
            if (r02 == null) goto L5;
            return r02;
        L5:
            return zzxc.zze;
        }

        public final zzxz zzf() {
            zzxz r02 = zzxz.zza(this.zzi);
            if (r02 == null) goto L5;
            return r02;
        L5:
            return zzxz.zzf;
        }

        public final boolean zzg() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
        public final Object zza(int r22, Object r32, Object r42) {
            zzxl r33 = null;
            switch(zzxj.zza[r22 - 1]) {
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
            zzamv<zzb> r23 = zzd;
            if (r23 == null) goto L10;
        L20:
            return r23;
        L10:
            monitor-enter(zzb.class);
            r23 = zzd;     // Catch: Throwable -> L14
            if (r23 != null) goto L16;
            r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
            zzd = r23;     // Catch: Throwable -> L14
        L16:
            monitor-exit(zzb.class);     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            throw th;
        L6:
            return (byte) 1;
        L22:
            return zzc;
        L24:
            return zzalf.zza(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        L26:
            return new zza(r33);
        L28:
            return new zzb();
        }

        public static /* synthetic */ void zza(zzb r02, zzwx r12) {
            r12.getClass();
            r02.zzf = r12;
            r02.zze |= 1;
        }

        public static /* synthetic */ void zza(zzb r02, int r12) {
            r02.zzh = r12;
        }

        public static /* synthetic */ void zza(zzb r02, zzxz r12) {
            r02.zzi = r12.zza();
        }

        public static /* synthetic */ void zza(zzb r02, zzxc r12) {
            r02.zzg = r12.zza();
        }
    }

    static {
        zzxh r02 = new zzxh();
        zzc = r02;
        zzalf.zza(zzxh.class, r02);
    }

    private zzxh() {
        this.zzf = zzalf.zzp();
    }

    public static zza zzc() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxh zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zzf.size();
    }

    public final int zzb() {
        return this.zze;
    }

    public final List<zzb> zze() {
        return this.zzf;
    }

    public final zzb zza(int r22) {
        return this.zzf.get(r22);
    }

    public static zzxh zza(InputStream r12, zzaku r22) {
        return (zzxh) zzalf.zza(zzc, r12, r22);
    }

    public static zzxh zza(byte[] r12, zzaku r22) {
        return (zzxh) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxl r33 = null;
        switch(zzxj.zza[r22 - 1]) {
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
        zzamv<zzxh> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxh.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxh.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", zzb.class});
    L26:
        return new zza(r33);
    L28:
        return new zzxh();
    }

    public static /* synthetic */ void zza(zzxh r22, zzb r32) {
        r32.getClass();
        zzalm<zzb> r02 = r22.zzf;
        if (r02.zzc() == true) goto L5;
        r22.zzf = zzalf.zza(r02);
    L5:
        r22.zzf.add(r32);
    }

    public static /* synthetic */ void zza(zzxh r02, int r12) {
        r02.zze = r12;
    }
}
