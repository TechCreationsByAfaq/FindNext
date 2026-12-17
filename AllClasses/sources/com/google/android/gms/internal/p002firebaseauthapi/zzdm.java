package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdq;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzdm {
    private static final zzps<zzdl, zzba> zza = null;
    private static final zzbh<zzba> zzb = null;
    private static final zzor<zzdq> zzc = null;

    static {
        zza = zzps.zza(new zzdp(), zzdl.class, zzba.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", zzba.class, zzwx.zzb.zzb, zztu.zzf());
        zzc = new zzdo();
    }

    public static /* synthetic */ zzdl zza(zzdq r22, Integer r32) {
        if (r22.zzc() == 24) goto L7;
        return zzdl.zze().zza(r22).zza(r32).zza(zzaal.zza(r22.zzc())).zza();
    L7:
        throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    public static void zza(boolean r52) {
        if (zziv.zza.zza.zza() == false) goto L7;
        zzgl.zza();
        zzpa.zza().zza(zza);
        zzox r53 = zzox.zza();
        HashMap r02 = new HashMap();
        r02.put("AES128_EAX", zzfm.zzc);
        zzdq.zza r12 = zzdq.zze().zza(16).zzb(16).zzc(16);
        zzdq.zzb r32 = zzdq.zzb.zzc;
        r02.put("AES128_EAX_RAW", r12.zza(r32).zza());
        r02.put("AES256_EAX", zzfm.zzd);
        r02.put("AES256_EAX_RAW", zzdq.zze().zza(16).zzb(32).zzc(16).zza(r32).zza());
        r53.zza(Collections.unmodifiableMap(r02));
        zzop.zza().zza(zzc, zzdq.class);
        zznq.zza().zza(zzb, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
    }
}
