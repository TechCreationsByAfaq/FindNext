package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzrm implements zzpz<zzcc, zzcc> {
    private static final zzrm zza = null;
    private static final zzps<zzof, zzcc> zzb = null;

    static {
        zza = new zzrm();
        zzb = zzps.zza(new zzrp(), zzof.class, zzcc.class);
    }

    public zzrm() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
        zzpa.zza().zza(zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzcc> zza() {
        return zzcc.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzcc> zzb() {
        return zzcc.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzcc zza(zzob r10, zzok r11, zzqc<zzcc> r12) {
        zzpn r02 = new zzpn();
        int r13 = 0;
    L4:
        if (r13 >= r10.zza()) goto L18;
        zzoa r22 = r10.zza(r13);
        if (r22.zzc().equals(zzbk.zza) == false) goto L16;
        zzcc r32 = r12.zza(r22);
        zzbi r42 = r22.zzb();
        if ((r42 instanceof zzrk) == false) goto L11;
        zzaaj r43 = ((zzrk) r42).zze();
    L13:
        r02.zza(r43, new zzro(r32, r22.zza()));
        goto L16
    L11:
        if ((r42 instanceof zzof) == false) goto L15;
        r43 = ((zzof) r42).zzc();
        goto L13
    L15:
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + r42.getClass().getName() + " with parameters " + String.valueOf(r42.zza()));
    L16:
        r13 = r13 + 1;
        goto L4
    L18:
        if (r11.zza() == true) goto L20;
        zzol r14 = zzow.zzb().zza();
        zzoo r23 = r14.zza(r10, r11, "mac", "compute");
        zzoo r7 = r14.zza(r10, r11, "mac", "verify");
        zzoo r6 = r23;
    L22:
        return new zzrr(new zzro(r12.zza(r10.zzc()), r10.zzc().zza()), r02.zza(), r6, r7, null);
    L20:
        r6 = zzon.zza;
        r7 = r6;
        goto L22
    }
}
