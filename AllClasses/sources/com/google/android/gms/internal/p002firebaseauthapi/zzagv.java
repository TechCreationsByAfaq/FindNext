package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzagv implements zzaez<zzagv> {
    private static final String zza = "zzagv";
    private List<String> zzb;

    public zzagv() {
        zzaiw.zza();
    }

    private final zzagv zzb(String r6) {
        JSONObject r12 = new JSONObject(r6);     // Catch: NullPointerException -> L6 JSONException -> L8
        r12.optString("authUri", null);     // Catch: NullPointerException -> L6 JSONException -> L8
        r12.optBoolean("registered", false);     // Catch: NullPointerException -> L6 JSONException -> L8
        r12.optString("providerId", null);     // Catch: NullPointerException -> L6 JSONException -> L8
        r12.optBoolean("forExistingProvider", false);     // Catch: NullPointerException -> L6 JSONException -> L8
        if (r12.has("allProviders") == true) goto L10;
        zzaiw.zza();     // Catch: NullPointerException -> L6 JSONException -> L8
    L11:
        this.zzb = zzajk.zza(r12.optJSONArray("signinMethods"));     // Catch: NullPointerException -> L6 JSONException -> L8
        return this;
    L10:
        new zzaiw(1, zzajk.zza(r12.optJSONArray("allProviders")));     // Catch: NullPointerException -> L6 JSONException -> L8
    L6:
        e = e;
    L14:
        throw zzajk.zza(e, zza, r6);
    L8:
        e = e;
        goto L14
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final List<String> zza() {
        return this.zzb;
    }
}
