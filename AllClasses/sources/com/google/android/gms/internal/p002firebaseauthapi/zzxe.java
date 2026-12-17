package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

@Deprecated
/* loaded from: classes.dex */
public final class zzxe extends zzalf<zzxe, zza> implements zzamo {
    private static final zzxe zzc = null;
    private static volatile zzamv<zzxe> zzd;
    private String zze;
    private String zzf;
    private int zzg;
    private boolean zzh;
    private String zzi;

    public static final class zza extends zzalf.zzb<zzxe, zza> implements zzamo {
        public /* synthetic */ zza(zzxi r12) {
            this();
        }

        private zza() {
            super(zzxe.zza());
        }
    }

    static {
        zzxe r02 = new zzxe();
        zzc = r02;
        zzalf.zza(zzxe.class, r02);
    }

    private zzxe() {
        this.zze = "";
        this.zzf = "";
        this.zzi = "";
    }

    public static /* bridge */ /* synthetic */ zzxe zza() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzxi r33 = null;
        switch(zzxg.zza[r22 - 1]) {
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
        zzamv<zzxe> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzxe.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzxe.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L26:
        return new zza(r33);
    L28:
        return new zzxe();
    }
}
