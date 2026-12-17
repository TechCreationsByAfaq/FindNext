package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxk extends zzalf<zzxk, zza> implements zzamo {
    private static final zzxk zzc = null;
    private static volatile zzamv<zzxk> zzd;
    private int zze;
    private zzalm<zzb> zzf;

    public static final class zza extends zzalf.zzb<zzxk, zza> implements zzamo {
        public /* synthetic */ zza(zzxo r12) {
            this();
        }

        public final zza zza(zzb r22) {
            zzg();
            zzxk.zza((zzxk) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxk.zzb());
        }

        public final zza zza(int r22) {
            zzg();
            zzxk.zza((zzxk) this.zza, r22);
            return this;
        }
    }

    public static final class zzb extends zzalf<zzb, zza> implements zzamo {
        private static final zzb zzc = null;
        private static volatile zzamv<zzb> zzd;
        private String zze;
        private int zzf;
        private int zzg;
        private int zzh;

        public static final class zza extends zzalf.zzb<zzb, zza> implements zzamo {
            public /* synthetic */ zza(zzxo r12) {
                this();
            }

            public final zza zza(int r22) {
                zzg();
                zzb.zza((zzb) this.zza, r22);
                return this;
            }

            private zza() {
                super(zzb.zzb());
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

            public final zza zza(String r22) {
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
            this.zze = "";
        }

        public static zza zza() {
            return (zza) zzc.zzm();
        }

        public static /* bridge */ /* synthetic */ zzb zzb() {
            return zzc;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
        public final Object zza(int r22, Object r32, Object r42) {
            zzxo r33 = null;
            switch(zzxm.zza[r22 - 1]) {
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
            return zzalf.zza(zzc, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
        L26:
            return new zza(r33);
        L28:
            return new zzb();
        }

        public static /* synthetic */ void zza(zzb r02, int r12) {
            r02.zzg = r12;
        }

        public static /* synthetic */ void zza(zzb r02, zzxz r12) {
            r02.zzh = r12.zza();
        }

        public static /* synthetic */ void zza(zzb r02, zzxc r12) {
            r02.zzf = r12.zza();
        }

        public static /* synthetic */ void zza(zzb r02, String r12) {
            r12.getClass();
            r02.zze = r12;
        }
    }

    static {
        zzxk r02 = new zzxk();
        zzc = r02;
        zzalf.zza(zzxk.class, r02);
    }

    private zzxk() {
        this.zzf = zzalf.zzp();
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxk zzb() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxo r33 = null;
        switch(zzxm.zza[r22 - 1]) {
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
        zzamv<zzxk> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxk.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxk.class);     // Catch: Throwable -> L14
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
        return new zzxk();
    }

    public static /* synthetic */ void zza(zzxk r22, zzb r32) {
        r32.getClass();
        zzalm<zzb> r02 = r22.zzf;
        if (r02.zzc() == true) goto L5;
        r22.zzf = zzalf.zza(r02);
    L5:
        r22.zzf.add(r32);
    }

    public static /* synthetic */ void zza(zzxk r02, int r12) {
        r02.zze = r12;
    }
}
