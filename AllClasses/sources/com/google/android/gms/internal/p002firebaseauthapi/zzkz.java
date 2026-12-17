package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzkz implements zzpz<zzbd, zzbd> {
    private static final zzkz zza = null;
    private static final zzps<zzof, zzbd> zzb = null;

    static {
        zza = new zzkz();
        zzb = zzps.zza(new zzky(), zzof.class, zzbd.class);
    }

    public zzkz() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbd> zza() {
        return zzbd.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbd> zzb() {
        return zzbd.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzbd zza(zzob r7, zzok r8, zzqc<zzbd> r9) {
        zzpn r02 = new zzpn();
        int r12 = 0;
    L4:
        if (r12 >= r7.zza()) goto L18;
        zzoa r22 = r7.zza(r12);
        if (r22.zzc().equals(zzbk.zza) == false) goto L16;
        zzbd r32 = r9.zza(r22);
        zzbi r42 = r22.zzb();
        if ((r42 instanceof zzlj) == false) goto L11;
        zzaaj r43 = ((zzlj) r42).zzh();
    L13:
        r02.zza(r43, new zzlb(r32, r22.zza()));
        goto L16
    L11:
        if ((r42 instanceof zzof) == false) goto L15;
        r43 = ((zzof) r42).zzc();
        goto L13
    L15:
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + r42.getClass().getName() + " with parameters " + String.valueOf(r42.zza()));
    L16:
        r12 = r12 + 1;
        goto L4
    L18:
        if (r8.zza() == true) goto L20;
        zzoo r72 = zzow.zzb().zza().zza(r7, r8, "hybrid_decrypt", "decrypt");
    L22:
        return new zzla(r02.zza(), r72);
    L20:
        r72 = zzon.zza;
        goto L22
    }

    public static void zza(zzpy r12) {
        r12.zza(zza);
    }
}
