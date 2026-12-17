package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzln {
    private static final byte[] zza = null;

    static {
        zza = new byte[0];
    }

    public static /* bridge */ /* synthetic */ byte[] zza() {
        return zza;
    }

    public static zzlr zza(zzkb r22) {
        zzcb r23 = r22.zzb();
        if ((r23 instanceof zzdx) == false) goto L7;
        return new zzlp((zzdx) r23);
    L7:
        if ((r23 instanceof zzdi) == false) goto L11;
        return new zzlm((zzdi) r23);
    L11:
        if ((r23 instanceof zzjf) == false) goto L15;
        return new zzlo((zzjf) r23);
    L15:
        throw new GeneralSecurityException("Unsupported DEM parameters: ".concat(String.valueOf(r23)));
    }
}
