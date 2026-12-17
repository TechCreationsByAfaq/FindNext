package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzge;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzga {
    private static final zzps<zzgb, zzba> zza = null;
    private static final zzbh<zzba> zzb = null;
    private static final zzot<zzge> zzc = null;
    private static final zzor<zzge> zzd = null;

    static {
        zza = zzps.zza(new zzgd(), zzgb.class, zzba.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzba.class, zzwx.zzb.zzb, zzyo.zze());
        zzc = new zzgc();
        zzd = new zzgf();
    }

    public static /* synthetic */ zzba zza(zzgb r12) {
        if (zzik.zza() == false) goto L7;
        return zzik.zza(r12);
    L7:
        return zzaak.zza(r12);
    }

    public static zzgb zza(zzge r12, Integer r22) {
        return zzgb.zza(r12.zzb(), zzaal.zza(32), r22);
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    public static void zza(boolean r32) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzij.zza();
        zzpa.zza().zza(zza);
        zzox r33 = zzox.zza();
        HashMap r02 = new HashMap();
        r02.put("XCHACHA20_POLY1305", zzge.zza(zzge.zza.zza));
        r02.put("XCHACHA20_POLY1305_RAW", zzge.zza(zzge.zza.zzc));
        r33.zza(Collections.unmodifiableMap(r02));
        zzop.zza().zza(zzd, zzge.class);
        zzou.zza().zza(zzc, zzge.class);
        zznq.zza().zza(zzb, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
    }
}
