package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzaip implements zzaez<zzaip> {
    private static final String zza = "zzaip";
    private String zzb;
    private String zzc;
    private long zzd;

    public zzaip() {
    }

    private final zzaip zzb(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: Throwable -> L4 JSONException -> L6
        this.zzb = e.a(r02.optString("idToken", null));     // Catch: Throwable -> L4 JSONException -> L6
        e.a(r02.optString("displayName", null));     // Catch: Throwable -> L4 JSONException -> L6
        e.a(r02.optString("email", null));     // Catch: Throwable -> L4 JSONException -> L6
        this.zzc = e.a(r02.optString("refreshToken", null));     // Catch: Throwable -> L4 JSONException -> L6
        this.zzd = r02.optLong("expiresIn", 0);     // Catch: Throwable -> L4 JSONException -> L6
        return this;
    L4:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    public final long zza() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zzb() {
        return this.zzb;
    }
}
