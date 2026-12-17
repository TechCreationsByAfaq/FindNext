package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzmn implements zzbd {
    private final zzbd zza;
    private final byte[] zzb;

    private zzmn(zzbd r12, byte[] r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public static zzbd zza(zzof r42) {
        zzqb r02 = r42.zza(zzbf.zza());
        zzbd r12 = (zzbd) zznq.zza().zza(r02.zzf(), zzbd.class).zzb(r02.zzd());
        zzxz r03 = r02.zzb();
        int r22 = zzmm.zza[r03.ordinal()];
        if (r22 != 1) goto L5;
        byte[] r43 = zzpe.zza.zzb();
    L16:
        return new zzmn(r12, r43);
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] r32, byte[] r42) {
        byte[] r02 = this.zzb;
        if (r02.length != 0) goto L7;
        return this.zza.zza(r32, r42);
    L7:
        if (zzqn.zza(r02, r32) == false) goto L11;
        byte[] r33 = Arrays.copyOfRange(r32, this.zzb.length, r32.length);
        return this.zza.zza(r33, r42);
    L11:
        throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
    }
}
