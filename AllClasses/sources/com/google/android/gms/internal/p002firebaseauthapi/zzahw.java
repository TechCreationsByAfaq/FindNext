package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahw {
    private Long zza;
    private Long zzb;

    public zzahw() {
    }

    public static zzahw zza(String r42) {
        zzahw r02 = new zzahw();     // Catch: JSONException -> L4
        JSONObject r12 = new JSONObject(r42);     // Catch: JSONException -> L4
        r12.optString("iss");     // Catch: JSONException -> L4
        r12.optString("aud");     // Catch: JSONException -> L4
        r12.optString("sub");     // Catch: JSONException -> L4
        r02.zza = Long.valueOf(r12.optLong("iat"));     // Catch: JSONException -> L4
        r02.zzb = Long.valueOf(r12.optLong("exp"));     // Catch: JSONException -> L4
        r12.optBoolean("is_anonymous");     // Catch: JSONException -> L4
        return r02;
    L4:
        e = move-exception;
        if (Log.isLoggable("JwtToken", 3) == false) goto L9;
        Log.d("JwtToken", "Failed to read JwtToken from JSONObject. ".concat(String.valueOf(e)));
    L9:
        throw new UnsupportedEncodingException("Failed to read JwtToken from JSONObject. ".concat(String.valueOf(e)));
    }

    public final Long zzb() {
        return this.zza;
    }

    public final Long zza() {
        return this.zzb;
    }
}
