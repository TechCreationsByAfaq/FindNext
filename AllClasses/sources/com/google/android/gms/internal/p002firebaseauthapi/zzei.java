package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzem;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzei {
    private static final zzps<zzej, zzba> zza = null;
    private static final zzor<zzem> zzb = null;
    private static final zzbh<zzba> zzc = null;

    static {
        zza = zzps.zza(new zzel(), zzej.class, zzba.class);
        zzb = new zzek();
        zzc = zzod.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzba.class, zzwx.zzb.zzb, zzuv.zze());
    }

    public static /* synthetic */ zzba zza(zzej r12) {
        if (zzhh.zzb() == false) goto L7;
        return zzhh.zza(r12);
    L7:
        return zzzc.zza(r12);
    }

    public static zzej zza(zzem r12, Integer r22) {
        return zzej.zza(r12.zzb(), zzaal.zza(32), r22);
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    public static void zza(boolean r32) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzhj.zza();
        zzpa.zza().zza(zza);
        zzop.zza().zza(zzb, zzem.class);
        zzox r33 = zzox.zza();
        HashMap r02 = new HashMap();
        r02.put("CHACHA20_POLY1305", zzem.zza(zzem.zza.zza));
        r02.put("CHACHA20_POLY1305_RAW", zzem.zza(zzem.zza.zzc));
        r33.zza(Collections.unmodifiableMap(r02));
        zznq.zza().zza(zzc, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
    }
}
