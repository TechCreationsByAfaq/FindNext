package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzait implements zzaez<zzait> {
    private static final String zza = "zzait";
    private String zzb;

    public zzait() {
    }

    private final zzait zzb(String r32) {
        JSONObject r02 = new JSONObject(r32).optJSONObject("phoneResponseInfo");     // Catch: NullPointerException -> L6 Throwable -> L8
        if (r02 == null) goto L10;
        this.zzb = e.a(r02.optString("sessionInfo"));     // Catch: NullPointerException -> L6 Throwable -> L8
    L10:
        return this;
    L8:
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
}
