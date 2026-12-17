package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import f5.f;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzagt implements zzaez<zzagt> {
    private static final String zza = "com.google.android.gms.internal.firebase-auth-api.zzagt";
    private String zzb;

    public zzagt() {
    }

    private final zzagt zzb(String r7) {
        JSONObject r12 = new JSONObject(new JSONObject(r7).getString("error"));     // Catch: Throwable -> L4 JSONException -> L6
        r12.getInt("code");     // Catch: Throwable -> L4 JSONException -> L6
        this.zzb = r12.getString("message");     // Catch: Throwable -> L4 JSONException -> L6
        return this;
    L4:
        e = move-exception;
        Log.e(zza, "Failed to parse error for string [" + r7 + "] with exception: " + e.getMessage());
        throw new zzacn(f.s("Failed to parse error for string [", r7, "]"), e);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zza() {
        return this.zzb;
    }

    public final boolean zzb() {
        if (TextUtils.isEmpty(this.zzb) == true) goto L6;
        return true;
    L6:
        return false;
    }
}
