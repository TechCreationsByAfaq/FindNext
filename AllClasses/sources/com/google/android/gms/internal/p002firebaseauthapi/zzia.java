package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzia implements zzba {
    private final zzba zza;
    private final byte[] zzb;

    private zzia(zzba r22, byte[] r32) {
        this.zza = r22;
        if (r32.length != 0) goto L5;
    L9:
        this.zzb = r32;
        return;
    L5:
        if (r32.length == 5) goto L9;
        throw new IllegalArgumentException("identifier has an invalid length");
    }

    public static zzba zza(zzof r42) {
        zzqb r02 = r42.zza(zzbf.zza());
        zzba r12 = (zzba) zznq.zza().zza(r02.zzf(), zzba.class).zzb(r02.zzd());
        zzxz r03 = r02.zzb();
        int r22 = zzhz.zza[r03.ordinal()];
        if (r22 != 1) goto L5;
        byte[] r43 = zzpe.zza.zzb();
    L16:
        return new zzia(r12, r43);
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
        throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(r03)));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r32, byte[] r42) {
        byte[] r02 = this.zzb;
        if (r02.length != 0) goto L7;
        return this.zza.zzb(r32, r42);
    L7:
        return zzyz.zza(new byte[][]{r02, this.zza.zzb(r32, r42)});
    }

    public static zzba zza(zzba r12, zzaaj r22) {
        return new zzia(r12, r22.zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r42, byte[] r52) {
        byte[] r02 = this.zzb;
        if (r02.length != 0) goto L7;
        return this.zza.zza(r42, r52);
    L7:
        if (zzqn.zza(r02, r42) == false) goto L11;
        return this.zza.zza(Arrays.copyOfRange(r42, 5, r42.length), r52);
    L11:
        throw new GeneralSecurityException("wrong prefix");
    }
}
