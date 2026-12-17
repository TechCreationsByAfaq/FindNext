package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzjv implements zzbe {
    private final zzbe zza;
    private final zzxz zzb;
    private final byte[] zzc;

    private zzjv(zzbe r12, zzxz r22, byte[] r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public static zzbe zza(zzof r42) {
        zzqb r02 = r42.zza(zzbf.zza());
        zzbe r12 = (zzbe) zznq.zza().zza(r02.zzf(), zzbe.class).zzb(r02.zzd());
        zzxz r03 = r02.zzb();
        int r22 = zzjy.zza[r03.ordinal()];
        if (r22 != 1) goto L5;
        byte[] r43 = zzpe.zza.zzb();
    L16:
        return new zzjv(r12, r03, r43);
    L5:
        if (r22 != 2) goto L7;
    L13:
        r43 = zzpe.zza(r42.zzb().intValue()).zzb();
        goto L16
    L7:
        if (r22 == 3) goto L13;
        if (r22 != 4) goto L12;
        r43 = zzpe.zzb(r42.zzb().intValue()).zzb();
        goto L16
    L12:
        throw new GeneralSecurityException(f.q(r03.zza(), "unknown output prefix type "));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] r42, byte[] r52) {
        if (this.zzb != zzxz.zzd) goto L7;
        return this.zza.zza(r42, r52);
    L7:
        if (zzqn.zza(this.zzc, r42) == false) goto L11;
        return this.zza.zza(Arrays.copyOfRange(r42, 5, r42.length), r52);
    L11:
        throw new GeneralSecurityException("wrong prefix");
    }
}
