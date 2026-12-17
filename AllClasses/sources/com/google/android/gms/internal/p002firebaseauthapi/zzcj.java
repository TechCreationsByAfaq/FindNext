package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzcj {
    public static zzcb zza(byte[] r22) {
        zzxb r23 = zzxb.zza(r22, zzaku.zza());     // Catch: IOException -> L9
        zzoz r02 = zzoz.zza();
        zzqe r24 = zzqe.zza(r23);
        if (r02.zzc(r24) == true) goto L8;
        return new zzoi(r24);
    L8:
        return r02.zza(r24);
    L9:
        e = move-exception;
        throw new GeneralSecurityException("Failed to parse proto", e);
    }

    public static byte[] zza(zzcb r22) {
        if ((r22 instanceof zzoi) == false) goto L7;
        return ((zzoi) r22).zzb().zza().zzk();
    L7:
        return ((zzqe) zzoz.zza().zza(r22, zzqe.class)).zza().zzk();
    }
}
