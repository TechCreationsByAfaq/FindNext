package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzbz {
    public static zzbm zza(zzbv r02, zzch r12) {
        if (r12 == null) goto L6;
        return zzbm.zza(r02.zzb());
    L6:
        throw new NullPointerException("SecretKeyAccess cannot be null");
    }

    public static void zza(zzbm r02, zzby r12, zzch r22) {
        if (r22 == null) goto L6;
        r12.zza(r02.zzd());
        return;
    L6:
        throw new NullPointerException("SecretKeyAccess cannot be null");
    }
}
