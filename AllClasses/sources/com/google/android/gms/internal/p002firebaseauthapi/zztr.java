package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zztr extends zzalf<zztr, zza> implements zzamo {
    private static final zztr zzc = null;
    private static volatile zzamv<zztr> zzd;
    private int zze;

    public static final class zza extends zzalf.zzb<zztr, zza> implements zzamo {
        public /* synthetic */ zza(zztv r12) {
            this();
        }

        public final zza zza(int r22) {
            zzg();
            zztr.zza((zztr) this.zza, r22);
            return this;
        }

        private zza() {
            super(zztr.zzc());
        }
    }

    static {
        zztr r02 = new zztr();
        zzc = r02;
        zzalf.zza(zztr.class, r02);
    }

    private zztr() {
    }

    public static zza zzb() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zztr zzc() {
        return zzc;
    }

    public static zztr zzd() {
        return zzc;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zztv r23 = null;
        switch(zztt.zza[r12 - 1]) {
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
        zzamv<zztr> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zztr.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zztr.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
    L26:
        return new zza(r23);
    L28:
        return new zztr();
    }

    public static /* synthetic */ void zza(zztr r02, int r12) {
        r02.zze = r12;
    }
}
