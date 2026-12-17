package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzqz implements zzpz<zzqw, zzqw> {
    private static final zzqz zza = null;

    static {
        zza = new zzqz();
    }

    private zzqz() {
    }

    public static void zzc() {
        zzpa.zza().zza(zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzqw> zza() {
        return zzqw.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final Class<zzqw> zzb() {
        return zzqw.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpz
    public final /* synthetic */ zzqw zza(zzob r6, zzok r7, zzqc<zzqw> r8) {
        zzoa r72 = r6.zzc();
        if (r72 == null) goto L22;
        zzpn r02 = new zzpn();
        int r12 = 0;
    L6:
        if (r12 >= r6.zza()) goto L20;
        zzoa r22 = r6.zza(r12);
        if (r22.zzc().equals(zzbk.zza) == false) goto L18;
        zzqw r32 = r8.zza(r22);
        zzbi r23 = r22.zzb();
        if ((r23 instanceof zzrk) == false) goto L13;
        zzaaj r24 = ((zzrk) r23).zze();
    L15:
        r02.zza(r24, r32);
        goto L18
    L13:
        if ((r23 instanceof zzof) == false) goto L17;
        r24 = ((zzof) r23).zzc();
        goto L15
    L17:
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + r23.getClass().getName() + " with parameters " + String.valueOf(r23.zza()));
    L18:
        r12 = r12 + 1;
        goto L6
    L20:
        return new zzqy(r02.zza(), r8.zza(r72), null);
    L22:
        throw new GeneralSecurityException("no primary in primitive set");
    }
}
