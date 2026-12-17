package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzjf;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzjs {
    private static final zzaaj zza = null;
    private static final zzph<zzjf, zzqe> zzb = null;
    private static final zzpd<zzqe> zzc = null;
    private static final zznx<zzja, zzqb> zzd = null;
    private static final zznt<zzqb> zze = null;
    private static final Map<zzjf.zza, zzxz> zzf = null;
    private static final Map<zzxz, zzjf.zza> zzg = null;

    static {
        zzaaj r02 = zzqn.zzb("type.googleapis.com/google.crypto.tink.AesSivKey");
        zza = r02;
        zzb = zzph.zza(new zzjr(), zzjf.class, zzqe.class);
        zzc = zzpd.zza(new zzju(), r02, zzqe.class);
        zzd = zznx.zza(new zzjt(), zzja.class, zzqb.class);
        zze = zznt.zza(new zzjw(), r02, zzqb.class);
        HashMap r03 = new HashMap();
        zzjf.zza r12 = zzjf.zza.zzc;
        zzxz r22 = zzxz.zzd;
        r03.put(r12, r22);
        zzjf.zza r32 = zzjf.zza.zza;
        zzxz r42 = zzxz.zzb;
        r03.put(r32, r42);
        zzjf.zza r52 = zzjf.zza.zzb;
        zzxz r6 = zzxz.zze;
        r03.put(r52, r6);
        zzf = Collections.unmodifiableMap(r03);
        EnumMap r04 = new EnumMap(zzxz.class);
        r04.put(r22, r12);
        r04.put(r42, r32);
        r04.put(r6, r52);
        r04.put(zzxz.zzc, r52);
        zzg = Collections.unmodifiableMap(r04);
    }

    public static /* synthetic */ zzja zza(zzqb r02, zzch r12) {
        return zzb(r02, r12);
    }

    private static zzja zzb(zzqb r32, zzch r42) {
        if (r32.zzf().equals("type.googleapis.com/google.crypto.tink.AesSivKey") == false) goto L13;
        zzup r02 = zzup.zza(r32.zzd(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zza() != 0) goto L9;
        zzjf r12 = zzjf.zzc().zza(r02.zzd().zzb()).zza(zza(r32.zzb())).zza();     // Catch: zzall -> L10
        return zzja.zzc().zza(r12).zza(zzaal.zza(r02.zzd().zzd(), zzch.zza(r42))).zza(r32.zze()).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L11:
        throw new GeneralSecurityException("Parsing AesSivKey failed");
    L13:
        throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
    }

    public static /* synthetic */ zzjf zza(zzqe r02) {
        return zzb(r02);
    }

    private static zzjf.zza zza(zzxz r22) {
        Map<zzxz, zzjf.zza> r02 = zzg;
        if (r02.containsKey(r22) == false) goto L7;
        return r02.get(r22);
    L7:
        throw new GeneralSecurityException(f.q(r22.zza(), "Unable to parse OutputPrefixType: "));
    }

    public static /* synthetic */ zzqb zza(zzja r32, zzch r42) {
        return zzqb.zza("type.googleapis.com/google.crypto.tink.AesSivKey", ((zzup) ((zzalf) zzup.zzb().zza(zzajv.zza(r32.zzf().zza(zzch.zza(r42)))).zze())).zzj(), zzwx.zzb.zzb, zza(((zzjf) ((zzjj) r32.zza())).zzd()), r32.zzb());
    }

    private static zzjf zzb(zzqe r22) {
        if (r22.zza().zzf().equals("type.googleapis.com/google.crypto.tink.AesSivKey") == false) goto L14;
        zzus r02 = zzus.zza(r22.zza().zze(), zzaku.zza());     // Catch: zzall -> L10
        if (r02.zzb() != 0) goto L9;
        return zzjf.zzc().zza(r02.zza()).zza(zza(r22.zza().zzd())).zza();
    L9:
        throw new GeneralSecurityException("Only version 0 keys are accepted");     // Catch: zzall -> L10
    L10:
        e = move-exception;
        throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e);
    L14:
        throw new IllegalArgumentException(f.r("Wrong type URL in call to AesSivParameters.parseParameters: ", r22.zza().zzf()));
    }

    public static /* synthetic */ zzqe zza(zzjf r32) {
        return zzqe.zzb((zzxb) ((zzalf) zzxb.zza().zza("type.googleapis.com/google.crypto.tink.AesSivKey").zza(((zzus) ((zzalf) zzus.zzc().zza(r32.zzb()).zze())).zzj()).zza(zza(r32.zzd())).zze()));
    }

    private static zzxz zza(zzjf.zza r22) {
        Map<zzjf.zza, zzxz> r02 = zzf;
        if (r02.containsKey(r22) == false) goto L7;
        return r02.get(r22);
    L7:
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(r22)));
    }

    public static void zza() {
        zzoz r02 = zzoz.zza();
        r02.zza(zzb);
        r02.zza(zzc);
        r02.zza(zzd);
        r02.zza(zze);
    }
}
