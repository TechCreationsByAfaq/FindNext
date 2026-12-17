package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzsm implements zzcc {
    private static final byte[] zza = null;
    private final zzcc zzb;
    private final zzxz zzc;
    private final byte[] zzd;

    static {
        zza = new byte[]{0};
    }

    private zzsm(zzcc r12, zzxz r22, byte[] r32) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
    }

    public static zzcc zza(zzof r42) {
        zzqb r02 = r42.zza(zzbf.zza());
        zzcc r12 = (zzcc) zznq.zza().zza(r02.zzf(), zzcc.class).zzb(r02.zzd());
        zzxz r03 = r02.zzb();
        int r22 = zzsp.zza[r03.ordinal()];
        if (r22 != 1) goto L5;
        byte[] r43 = zzpe.zza.zzb();
    L16:
        return new zzsm(r12, r03, r43);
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
        throw new GeneralSecurityException("unknown output prefix type");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final void zza(byte[] r42, byte[] r52) {
        if (r42.length < 10) goto L17;
        if (this.zzc.equals(zzxz.zzc) == false) goto L7;
        r52 = zzyz.zza(new byte[][]{r52, zza});
    L7:
        byte[] r02 = new byte[0];
        if (this.zzc.equals(zzxz.zzd) == true) goto L11;
        byte[] r12 = Arrays.copyOf(r42, 5);
        r42 = Arrays.copyOfRange(r42, 5, r42.length);
        r02 = r12;
    L11:
        if (Arrays.equals(this.zzd, r02) == false) goto L15;
        this.zzb.zza(r42, r52);
        return;
    L15:
        throw new GeneralSecurityException("wrong prefix");
    L17:
        throw new GeneralSecurityException("tag too short");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final byte[] zza(byte[] r6) {
        if (this.zzc.equals(zzxz.zzc) == false) goto L6;
        r6 = zzyz.zza(new byte[][]{r6, zza});
    L6:
        return zzyz.zza(new byte[][]{this.zzd, this.zzb.zza(r6)});
    }
}
