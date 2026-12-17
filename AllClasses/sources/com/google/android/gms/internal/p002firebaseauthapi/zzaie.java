package com.google.android.gms.internal.p002firebaseauthapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class zzaie implements zzafa {
    public zzaie() {
    }

    public static zzaih zzg() {
        return new zzagr();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", zzc());
        r02.put("token", zzf());
        r02.put("providerId", zzd());
        r02.put("tokenType", zzb().toString());
        r02.put("tenantId", zze());
        return r02.toString();
    }

    public abstract zzahg zzb();

    public abstract String zzc();

    public abstract String zzd();

    public abstract String zze();

    public abstract String zzf();
}
