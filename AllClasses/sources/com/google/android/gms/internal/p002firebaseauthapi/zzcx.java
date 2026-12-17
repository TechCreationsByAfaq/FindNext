package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzcx implements zzpz<zzba, zzba> {
    private static final zzcx zza = null;
    private static final zzps<zzof, zzba> zzb = null;

    static {
        zza = new zzcx();
        zzb = zzps.zza(new zzda(), zzof.class, zzba.class);
    }

    public zzcx() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzba> zza() {
        return zzba.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzba> zzb() {
        return zzba.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzba zza(zzob r10, zzok r11, zzqc<zzba> r12) {
        zzpn r02 = new zzpn();
        int r13 = 0;
    L4:
        if (r13 >= r10.zza()) goto L18;
        zzoa r22 = r10.zza(r13);
        if (r22.zzc().equals(zzbk.zza) == false) goto L16;
        zzbi r32 = r22.zzb();
        if ((r32 instanceof zzcw) == false) goto L11;
        zzaaj r33 = ((zzcw) r32).zzd();
    L13:
        r02.zza(r33, new zzcz(r12.zza(r22), r22.zza()));
        goto L16
    L11:
        if ((r32 instanceof zzof) == false) goto L15;
        r33 = ((zzof) r32).zzc();
        goto L13
    L15:
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + r32.getClass().getName() + " with parameters " + String.valueOf(r32.zza()));
    L16:
        r13 = r13 + 1;
        goto L4
    L18:
        if (r11.zza() == true) goto L20;
        zzol r14 = zzow.zzb().zza();
        zzoo r23 = r14.zza(r10, r11, "aead", "encrypt");
        zzoo r7 = r14.zza(r10, r11, "aead", "decrypt");
        zzoo r6 = r23;
    L22:
        return new zzdc(new zzcz(r12.zza(r10.zzc()), r10.zzc().zza()), r02.zza(), r6, r7, null);
    L20:
        r6 = zzon.zza;
        r7 = r6;
        goto L22
    }

    public static void zza(zzpy r12) {
        r12.zza(zza);
    }
}
