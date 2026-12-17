package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
public final class zzxq extends zzalf<zzxq, zza> implements zzamo {
    private static final zzxq zzc = null;
    private static volatile zzamv<zzxq> zzd;
    private String zze;

    public static final class zza extends zzalf.zzb<zzxq, zza> implements zzamo {
        public /* synthetic */ zza(zzxu r12) {
            this();
        }

        public final zza zza(String r22) {
            zzg();
            zzxq.zza((zzxq) this.zza, r22);
            return this;
        }

        private zza() {
            super(zzxq.zzb());
        }
    }

    static {
        zzxq r02 = new zzxq();
        zzc = r02;
        zzalf.zza(zzxq.class, r02);
    }

    private zzxq() {
        this.zze = "";
    }

    public static zza zza() {
        return (zza) zzc.zzm();
    }

    public static /* bridge */ /* synthetic */ zzxq zzb() {
        return zzc;
    }

    public static zzxq zzc() {
        return zzc;
    }

    public final String zzd() {
        return this.zze;
    }

    public static zzxq zza(zzajv r12, zzaku r22) {
        return (zzxq) zzalf.zza(zzc, r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r12, Object r22, Object r32) {
        zzxu r23 = null;
        switch(zzxs.zza[r12 - 1]) {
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
        zzamv<zzxq> r13 = zzd;
        if (r13 == null) goto L10;
    L20:
        return r13;
    L10:
        monitor-enter(zzxq.class);
        r13 = zzd;     // Catch: Throwable -> L14
        if (r13 != null) goto L16;
        r13 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r13;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxq.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
    L26:
        return new zza(r23);
    L28:
        return new zzxq();
    }

    public static /* synthetic */ void zza(zzxq r02, String r12) {
        r12.getClass();
        r02.zze = r12;
    }
}
