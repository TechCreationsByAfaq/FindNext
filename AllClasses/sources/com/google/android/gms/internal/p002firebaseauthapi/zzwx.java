package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzwx extends zzalf<zzwx, zza> implements zzamo {
    private static final zzwx zzc = null;
    private static volatile zzamv<zzwx> zzd;
    private String zze;
    private zzajv zzf;
    private int zzg;

    public static final class zza extends zzalf.zzb<zzwx, zza> implements zzamo {
        public /* synthetic */ zza(zzxa r12) {
            this();
        }

        public final zza zza(zzb r22) {
            zzg();
            zzwx.zza((zzwx) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzwx.zzc());
        }

        public final zza zza(String r22) {
            zzg();
            zzwx.zza((zzwx) this.zza, r22);
            return this;
        }

        public final zza zza(zzajv r22) {
            zzg();
            zzwx.zza((zzwx) this.zza, r22);
            return this;
        }
    }

    public enum zzb extends Enum<zzb> implements zzalk {
        public static final zzb zza = null;
        public static final zzb zzb = null;
        public static final zzb zzc = null;
        public static final zzb zzd = null;
        public static final zzb zze = null;
        public static final zzb zzf = null;
        private static final /* synthetic */ zzb[] zzg = null;
        private final int zzh;

        static {
            zzb r02 = new zzb("UNKNOWN_KEYMATERIAL", 0, 0);
            zza = r02;
            zzb r12 = new zzb("SYMMETRIC", 1, 1);
            zzb = r12;
            zzb r32 = new zzb("ASYMMETRIC_PRIVATE", 2, 2);
            zzc = r32;
            zzb r52 = new zzb("ASYMMETRIC_PUBLIC", 3, 3);
            zzd = r52;
            zzb r7 = new zzb("REMOTE", 4, 4);
            zze = r7;
            zzb r9 = new zzb("UNRECOGNIZED", 5, -1);
            zzf = r9;
            zzg = new zzb[]{r02, r12, r32, r52, r7, r9};
        }

        zzb(String r12, int r22, int r32) {
            this.zzh = r32;
        }

        public static zzb[] values() {
            return (zzb[]) zzg.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            StringBuilder r02 = new StringBuilder("<");
            r02.append(zzb.class.getName());
            r02.append('@');
            r02.append(Integer.toHexString(System.identityHashCode(this)));
            if (this == zzf) goto L5;
            r02.append(" number=");
            r02.append(zza());
        L5:
            r02.append(" name=");
            r02.append(name());
            r02.append('>');
            return r02.toString();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalk
        public final int zza() {
            if (this == zzf) goto L7;
            return this.zzh;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public static zzb zza(int r12) {
            if (r12 == 0) goto L22;
            if (r12 == 1) goto L20;
            if (r12 == 2) goto L18;
            if (r12 == 3) goto L16;
            if (r12 == 4) goto L14;
            return null;
        L14:
            return zze;
        L16:
            return zzd;
        L18:
            return zzc;
        L20:
            return zzb;
        L22:
            return zza;
        }
    }

    static {
        zzwx r02 = new zzwx();
        zzc = r02;
        zzalf.zza(zzwx.class, r02);
    }

    private zzwx() {
        this.zze = "";
        this.zzf = zzajv.zza;
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzwx zzc() {
        return zzc;
    }

    public static zzwx zzd() {
        return zzc;
    }

    public final zzb zzb() {
        zzb r02 = zzb.zza(this.zzg);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return zzb.zzf;
    }

    public final zzajv zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxa r33 = null;
        switch(zzwz.zza[r22 - 1]) {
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
        zzamv<zzwx> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzwx.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzwx.class);     // Catch: Throwable -> L14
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
        return new zzwx();
    }

    public static /* synthetic */ void zza(zzwx r02, zzb r12) {
        r02.zzg = r12.zza();
    }

    public static /* synthetic */ void zza(zzwx r02, String r12) {
        r12.getClass();
        r02.zze = r12;
    }

    public static /* synthetic */ void zza(zzwx r02, zzajv r12) {
        r12.getClass();
        r02.zzf = r12;
    }
}
