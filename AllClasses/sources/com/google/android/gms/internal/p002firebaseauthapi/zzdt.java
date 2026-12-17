package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdx;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzdt {
    private static final zzps<zzds, zzba> zza = null;
    private static final zzbh<zzba> zzb = null;
    private static final zzot<zzdx> zzc = null;
    private static final zzor<zzdx> zzd = null;
    private static final zziv.zza zze = null;

    static {
        zza = zzps.zza(new zzdw(), zzds.class, zzba.class);
        zzb = zzod.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", zzba.class, zzwx.zzb.zzb, zzud.zze());
        zzc = new zzdv();
        zzd = new zzdy();
        zze = zziv.zza.zzb;
    }

    public static /* synthetic */ zzds zza(zzdx r22, Integer r32) {
        if (r22.zzc() == 24) goto L7;
        return zzds.zze().zza(r22).zza(r32).zza(zzaal.zza(r22.zzc())).zza();
    L7:
        throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
    }

    public static String zza() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    public static void zza(boolean r7) {
        zziv.zza r72 = zze;
        if (r72.zza() == false) goto L7;
        zzgt.zza();
        zzpa.zza().zza(zza);
        zzox r02 = zzox.zza();
        HashMap r12 = new HashMap();
        r12.put("AES128_GCM", zzfm.zza);
        zzdx.zzb r22 = zzdx.zze().zza(12).zzb(16).zzc(16);
        zzdx.zza r52 = zzdx.zza.zzc;
        r12.put("AES128_GCM_RAW", r22.zza(r52).zza());
        r12.put("AES256_GCM", zzfm.zzb);
        r12.put("AES256_GCM_RAW", zzdx.zze().zza(12).zzb(32).zzc(16).zza(r52).zza());
        r02.zza(Collections.unmodifiableMap(r12));
        zzou.zza().zza(zzc, zzdx.class);
        zzop.zza().zza(zzd, zzdx.class);
        zznq.zza().zza(zzb, r72, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
