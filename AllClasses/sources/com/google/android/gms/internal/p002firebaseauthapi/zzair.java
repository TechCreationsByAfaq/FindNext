package com.google.android.gms.internal.p002firebaseauthapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzair implements zzaez<zzair> {
    private static final String zza = "zzair";

    public zzair() {
    }

    public String zza() {
        return null;
    }

    public zzair zzb(String r32) {
        JSONObject r02 = new JSONObject(r32);     // Catch: NullPointerException -> L6 JSONException -> L8
        if (r02.optJSONObject("phoneSessionInfo") == null) goto L11;
        return (zzaiv) ((zzair) new zzaiv().zza(r32));
    L11:
        if (r02.optJSONObject("totpSessionInfo") == null) goto L15;
        return (zzaix) ((zzair) new zzaix().zza(r32));
    L15:
        throw new IllegalArgumentException("Missing phoneSessionInfo or totpSessionInfo.");     // Catch: NullPointerException -> L6 JSONException -> L8
    L6:
        e = e;
    L17:
        throw zzajk.zza(e, zza, r32);
    L8:
        e = e;
        goto L17
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }
}
