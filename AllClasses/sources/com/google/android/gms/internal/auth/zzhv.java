package com.google.android.gms.internal.auth;

import android.util.Base64;

/* loaded from: classes.dex */
public final class zzhv implements zzht {
    public static final zzdc zza = null;
    public static final zzdc zzb = null;
    public static final zzdc zzc = null;
    public static final zzdc zzd = null;
    public static final zzdc zze = null;
    public static final zzdc zzf = null;
    public static final zzdc zzg = null;
    public static final zzdc zzh = null;
    public static final zzdc zzi = null;
    public static final zzdc zzj = null;
    public static final zzdc zzk = null;
    public static final zzdc zzl = null;
    public static final zzdc zzm = null;
    public static final zzdc zzn = null;

    static {
        zzcz r02 = new zzcz(zzcr.zza("com.google.android.gms.auth_account")).zzb().zza();
        zza = r02.zzc("getTokenRefactor__account_data_service_sample_percentage", 0.0d);
        zzb = r02.zze("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        zzc = r02.zzd("getTokenRefactor__account_manager_timeout_seconds", 20);
        zzd = r02.zzd("getTokenRefactor__android_id_shift", 0);
        zze = r02.zze("getTokenRefactor__authenticator_logic_improved", false);
        zzf = r02.zzf("getTokenRefactor__blocked_packages", zzhr.zzk(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), zzhu.zza);     // Catch: Exception -> L6
        zzg = r02.zze("getTokenRefactor__chimera_get_token_evolved", true);
        zzh = r02.zzd("getTokenRefactor__clear_token_timeout_seconds", 20);
        zzi = r02.zzd("getTokenRefactor__default_task_timeout_seconds", 20);
        zzj = r02.zze("getTokenRefactor__gaul_accounts_api_evolved", false);
        zzk = r02.zze("getTokenRefactor__gaul_token_api_evolved", false);
        zzl = r02.zzd("getTokenRefactor__get_token_timeout_seconds", 120);
        zzm = r02.zze("getTokenRefactor__gms_account_authenticator_evolved", true);
        zzn = r02.zzc("getTokenRefactor__gms_account_authenticator_sample_percentage", 0.0d);
        return;
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public zzhv() {
    }

    @Override // com.google.android.gms.internal.auth.zzht
    public final zzhr zza() {
        return (zzhr) zzf.zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzht
    public final boolean zzb() {
        return ((Boolean) zzj.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.auth.zzht
    public final boolean zzc() {
        return ((Boolean) zzk.zzb()).booleanValue();
    }
}
