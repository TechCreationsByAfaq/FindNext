package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzfv {
    private static final zzor<zzfz> zza = null;
    private static final zzps<zzfw, zzba> zzb = null;

    static {
        zza = new zzfy();
        zzb = zzps.zza(new zzfx(), zzfw.class, zzba.class);
    }

    public static /* synthetic */ zzfw zza(zzfz r12, Integer r22) {
        return zzfw.zza(r12, zzaal.zza(32), r22);
    }

    public static void zza(boolean r32) {
        zzie.zza();
        zzox r33 = zzox.zza();
        HashMap r02 = new HashMap();
        r02.put("XAES_256_GCM_192_BIT_NONCE", zzfm.zzg);
        r02.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", zzfm.zzh);
        r02.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", zzfm.zzi);
        r02.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", zzfm.zzj);
        r33.zza(Collections.unmodifiableMap(r02));
        zzpa.zza().zza(zzb);
        zzop.zza().zza(zza, zzfz.class);
    }
}
