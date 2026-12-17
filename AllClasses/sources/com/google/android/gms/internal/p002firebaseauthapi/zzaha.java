package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzaha implements zzaez<zzaha> {
    private static final String zza = "zzaha";
    private String zzb;
    private String zzc;

    public zzaha() {
    }

    private final zzaha zzb(String r32) {
        JSONObject r02 = new JSONObject(r32);     // Catch: Throwable -> L4 JSONException -> L6
        this.zzb = e.a(r02.optString("idToken"));     // Catch: Throwable -> L4 JSONException -> L6
        this.zzc = e.a(r02.optString("refreshToken"));     // Catch: Throwable -> L4 JSONException -> L6
        return this;
    L4:
        e = move-exception;
        throw zzajk.zza(e, zza, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }
}
