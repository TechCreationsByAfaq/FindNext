package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

@Deprecated
/* loaded from: classes.dex */
public final class zzyc extends zzalf<zzyc, zza> implements zzamo {
    private static final zzyc zzc = null;
    private static volatile zzamv<zzyc> zzd;
    private String zze;
    private zzalm<zzxe> zzf;

    public static final class zza extends zzalf.zzb<zzyc, zza> implements zzamo {
        public /* synthetic */ zza(zzyd r12) {
            this();
        }

        private zza() {
            super(zzyc.zza());
        }
    }

    static {
        zzyc r02 = new zzyc();
        zzc = r02;
        zzalf.zza(zzyc.class, r02);
    }

    private zzyc() {
        this.zze = "";
        this.zzf = zzalf.zzp();
    }

    public static /* bridge */ /* synthetic */ zzyc zza() {
        return zzc;
    }

    public static zzyc zzb() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalf
    public final Object zza(int r22, Object r32, Object r42) {
        zzyd r33 = null;
        switch(zzyb.zza[r22 - 1]) {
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
        zzamv<zzyc> r23 = zzd;
        if (r23 == null) goto L10;
    L20:
        return r23;
    L10:
        monitor-enter(zzyc.class);
        r23 = zzd;     // Catch: Throwable -> L14
        if (r23 != null) goto L16;
        r23 = new zzalf.zza(zzc);     // Catch: Throwable -> L14
        zzd = r23;     // Catch: Throwable -> L14
    L16:
        monitor-exit(zzyc.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L6:
        return (byte) 1;
    L22:
        return zzc;
    L24:
        return zzalf.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", zzxe.class});
    L26:
        return new zza(r33);
    L28:
        return new zzyc();
    }
}
