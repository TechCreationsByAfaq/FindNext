package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzjm implements zzpz<zzbe, zzbe> {
    private static final zzjm zza = null;
    private static final zzps<zzof, zzbe> zzb = null;

    static {
        zza = new zzjm();
        zzb = zzps.zza(new zzjl(), zzof.class, zzbe.class);
    }

    public zzjm() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbe> zza() {
        return zzbe.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzbe> zzb() {
        return zzbe.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzbe zza(zzob r7, zzok r8, zzqc<zzbe> r9) {
        zzpn r02 = new zzpn();
        int r12 = 0;
    L4:
        if (r12 >= r7.zza()) goto L18;
        zzoa r22 = r7.zza(r12);
        if (r22.zzc().equals(zzbk.zza) == false) goto L16;
        zzbe r32 = r9.zza(r22);
        zzbi r42 = r22.zzb();
        if ((r42 instanceof zzjk) == false) goto L11;
        zzaaj r43 = ((zzjk) r42).zze();
    L13:
        r02.zza(r43, new zzjo(r32, r22.zza()));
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
        zzol r13 = zzow.zzb().zza();
        zzoo r23 = r13.zza(r7, r8, "daead", "encrypt");
        zzoo r82 = r13.zza(r7, r8, "daead", "decrypt");
    L22:
        return new zzjn(new zzjo(r9.zza(r7.zzc()), r7.zzc().zza()), r02.zza(), r23, r82);
    L20:
        r23 = zzon.zza;
        r82 = r23;
        goto L22
    }
}
